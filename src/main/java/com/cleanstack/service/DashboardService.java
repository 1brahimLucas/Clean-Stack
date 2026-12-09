package com.cleanstack.service;

import com.cleanstack.dto.DashboardResponse;
import com.cleanstack.dto.DashboardResponse.CountItem;
import com.cleanstack.dto.DashboardResponse.TimelinePoint;
import com.cleanstack.model.Debt;
import com.cleanstack.repository.DebtRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private static final String DONE = "Concluída";

    private final DebtRepository repository;

    public DashboardService(DebtRepository repository) {
        this.repository = repository;
    }

    public DashboardResponse build() {
        List<Debt> debts = repository.findAll();
        long open = debts.stream().filter(d -> !DONE.equals(d.getStatus())).count();

        return new DashboardResponse(
            debts.size(),
            open,
            countBy(debts, Debt::getStatus),
            countBy(debts, Debt::getType),
            countBy(debts, Debt::getSystem),
            buildTimeline(debts)
        );
    }

    private List<CountItem> countBy(List<Debt> debts, Function<Debt, String> field) {
        return debts.stream()
            .collect(Collectors.groupingBy(field, Collectors.counting()))
            .entrySet().stream()
            .map(e -> new CountItem(e.getKey(), e.getValue()))
            .sorted(Comparator.comparingLong(CountItem::count).reversed())
            .toList();
    }

    private List<TimelinePoint> buildTimeline(List<Debt> debts) {
        Map<LocalDate, Long> created = debts.stream()
            .collect(Collectors.groupingBy(d -> toDate(d.getCreatedAt()), Collectors.counting()));

        Map<LocalDate, Long> completed = debts.stream()
            .filter(d -> DONE.equals(d.getStatus()))
            .collect(Collectors.groupingBy(d -> toDate(d.getUpdatedAt()), Collectors.counting()));

        TreeSet<LocalDate> days = new TreeSet<>(created.keySet());
        days.addAll(completed.keySet());

        List<TimelinePoint> timeline = new ArrayList<>();
        long running = 0;
        for (LocalDate day : days) {
            long c = created.getOrDefault(day, 0L);
            long f = completed.getOrDefault(day, 0L);
            running += c - f;
            timeline.add(new TimelinePoint(day.toString(), c, f, running));
        }
        return timeline;
    }

    private LocalDate toDate(Instant instant) {
        return instant.atZone(ZoneOffset.UTC).toLocalDate();
    }
}