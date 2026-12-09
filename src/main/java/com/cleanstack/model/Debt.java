package com.cleanstack.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Debt {

    private String id;
    private String title;
    private String description;
    private String system;
    private String component;
    private String type;
    private Assignee assignee;
    private String status;
    private String foundIn;
    private List<String> references = new ArrayList<>();
    private Integer impact;
    private Integer risk;
    private Integer effort;
    private Integer score;
    private Instant createdAt;
    private Instant updatedAt;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getSystem() { return system; }
    public void setSystem(String system) { this.system = system; }

    public String getComponent() { return component; }
    public void setComponent(String component) { this.component = component; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Assignee getAssignee() { return assignee; }
    public void setAssignee(Assignee assignee) { this.assignee = assignee; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getFoundIn() { return foundIn; }
    public void setFoundIn(String foundIn) { this.foundIn = foundIn; }

    public List<String> getReferences() { return references; }
    public void setReferences(List<String> references) {
        this.references = (references != null) ? references : new ArrayList<>();
    }

    public Integer getImpact() { return impact; }
    public void setImpact(Integer impact) { this.impact = impact; }

    public Integer getRisk() { return risk; }
    public void setRisk(Integer risk) { this.risk = risk; }

    public Integer getEffort() { return effort; }
    public void setEffort(Integer effort) { this.effort = effort; }

    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}