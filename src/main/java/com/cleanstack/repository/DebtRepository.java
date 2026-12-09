package com.cleanstack.repository;

import com.cleanstack.model.Debt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DebtRepository extends JpaRepository<Debt, String> {

    @Query("""
        SELECT d FROM Debt d
        WHERE (:q = '' OR LOWER(d.title) LIKE LOWER(CONCAT('%', :q, '%'))
                       OR LOWER(d.description) LIKE LOWER(CONCAT('%', :q, '%')))
          AND (:status = '' OR d.status = :status)
          AND (:system = '' OR d.system = :system)
          AND (:assignee = '' OR d.assignee.name = :assignee)
        ORDER BY d.score DESC, d.createdAt DESC
    """)
    List<Debt> search(
        @Param("q") String q,
        @Param("status") String status,
        @Param("system") String system,
        @Param("assignee") String assignee
    );

    // Mantém o mesmo nome que o service já usa; troca null por texto vazio
    default List<Debt> findWithFilters(String q, String status, String system, String assignee) {
        return search(blank(q), blank(status), blank(system), blank(assignee));
    }

    private static String blank(String value) {
        return value == null ? "" : value;
    }
}