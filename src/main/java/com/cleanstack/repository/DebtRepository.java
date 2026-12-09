package com.cleanstack.repository;

import com.cleanstack.model.Assignee;
import com.cleanstack.model.Debt;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class DebtRepository {

    private final Map<String, Debt> store = new ConcurrentHashMap<>();

    public DebtRepository() {
        seed();
    }

    public Debt save(Debt debt) {
        Instant now = Instant.now();
        if (debt.getId() == null || debt.getId().isBlank()) {
            debt.setId("d_" + UUID.randomUUID().toString().substring(0, 8));
        }
        if (debt.getCreatedAt() == null) {
            debt.setCreatedAt(now);
        }
        debt.setUpdatedAt(now);
        store.put(debt.getId(), debt);
        return debt;
    }

    public Optional<Debt> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<Debt> findAll() {
        return new ArrayList<>(store.values());
    }

    public List<Debt> findWithFilters(String q, String status, String system, String assignee) {
        return store.values().stream()
            .filter(d -> isBlank(q) || contains(d.getTitle(), q) || contains(d.getDescription(), q))
            .filter(d -> isBlank(status) || status.equals(d.getStatus()))
            .filter(d -> isBlank(system) || system.equals(d.getSystem()))
            .filter(d -> isBlank(assignee)
                || (d.getAssignee() != null && assignee.equals(d.getAssignee().getName())))
            .sorted(Comparator.comparing(Debt::getScore).reversed()
                .thenComparing(Debt::getCreatedAt, Comparator.reverseOrder()))
            .toList();
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    private boolean contains(String text, String term) {
        return text != null && text.toLowerCase().contains(term.toLowerCase());
    }

    // Dados de exemplo (fictícios) para a API já subir com algo
    private void seed() {
        Debt d1 = new Debt();
        d1.setId("d_01");
        d1.setTitle("Senha do banco de dados fixa no código");
        d1.setDescription("A senha de conexão está escrita direto no arquivo de configuração. Mover para variáveis de ambiente.");
        d1.setSystem("API de Pagamentos");
        d1.setComponent("config/database");
        d1.setType("Segurança");
        d1.setAssignee(new Assignee("Ana Souza", "Backend"));
        d1.setStatus("A fazer");
        d1.setFoundIn("TODO no código");
        d1.setReferences(new ArrayList<>(List.of("https://github.com")));
        d1.setImpact(5);
        d1.setRisk(5);
        d1.setEffort(1);
        d1.setScore(100);
        d1.setCreatedAt(Instant.parse("2026-12-08T18:00:00Z"));
        d1.setUpdatedAt(Instant.parse("2026-12-08T18:00:00Z"));
        store.put(d1.getId(), d1);

        Debt d2 = new Debt();
        d2.setId("d_02");
        d2.setTitle("Biblioteca desatualizada");
        d2.setDescription("Dependência de cupons com versão antiga e sem testes.");
        d2.setSystem("Checkout");
        d2.setComponent("cupons");
        d2.setType("Testes");
        d2.setAssignee(new Assignee("Ana Souza", "Backend"));
        d2.setStatus("A fazer");
        d2.setFoundIn("Código");
        d2.setReferences(new ArrayList<>(List.of("https://github.com", "https://cleanstack.dev")));
        d2.setImpact(4);
        d2.setRisk(3);
        d2.setEffort(2);
        d2.setScore(72);
        d2.setCreatedAt(Instant.parse("2026-12-08T19:00:00Z"));
        d2.setUpdatedAt(Instant.parse("2026-12-08T19:00:00Z"));
        store.put(d2.getId(), d2);
    }
}