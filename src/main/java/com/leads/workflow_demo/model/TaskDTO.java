package com.leads.workflow_demo.model;


import org.flowable.task.api.Task;

import java.util.Date;
import java.util.Map;

public class TaskDTO {
    private String id;
    private String name;
    private String assignee;
    private Date createTime;
    private Map<String, Object> processVariables;


    public TaskDTO() {}

    public TaskDTO(Task task) {
        this.id = task.getId();
        this.name = task.getName();
        this.assignee = task.getAssignee();
        this.createTime = task.getCreateTime();
        this.processVariables = task.getProcessVariables();
    }

    public Map<String, Object> getProcessVariables() {
        return processVariables;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public void setProcessVariables(Map<String, Object> processVariables) {
        this.processVariables = processVariables;
    }
}