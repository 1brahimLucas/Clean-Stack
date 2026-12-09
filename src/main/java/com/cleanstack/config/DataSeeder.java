package com.cleanstack.config;

import com.cleanstack.model.Assignee;
import com.cleanstack.model.Debt;
import com.cleanstack.repository.DebtRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final DebtRepository repository;

    public DataSeeder(DebtRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }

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
        repository.save(d1);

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
        repository.save(d2);
    }
}