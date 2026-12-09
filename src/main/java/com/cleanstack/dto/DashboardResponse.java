package com.cleanstack.dto;

import java.util.List;

public record DashboardResponse(
    long total,
    long open,
    List<CountItem> byStatus,
    List<CountItem> byType,
    List<CountItem> bySystem,
    List<TimelinePoint> timeline
) {
    public record CountItem(String label, long count) {}

    public record TimelinePoint(String date, long created, long completed, long open) {}
}