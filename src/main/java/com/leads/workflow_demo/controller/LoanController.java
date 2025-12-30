package com.leads.workflow_demo.controller;


import com.leads.workflow_demo.model.LoanRequest;
import com.leads.workflow_demo.model.TaskDTO;
import com.leads.workflow_demo.service.LoanService;
import org.flowable.engine.RuntimeService;
import org.flowable.engine.TaskService;
import org.flowable.task.api.Task;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;
    private final RuntimeService runtimeService;
    private final TaskService taskService;

    public LoanController(LoanService loanService, RuntimeService runtimeService, TaskService taskService) {
        this.loanService = loanService;
        this.runtimeService = runtimeService;
        this.taskService = taskService;
    }

    @PostMapping
    public LoanRequest createLoan(@RequestBody LoanRequest loanRequest) {
        LoanRequest saved = loanService.createLoan(loanRequest);

        Map<String, Object> variables = new HashMap<>();
        variables.put("loanLimit", saved.getLoanLimit());
        variables.put("loanId", saved.getId());

        runtimeService.startProcessInstanceByKey("loanApprovalProcess", variables);
        return saved;
    }

    @GetMapping
    public List<LoanRequest> getAllLoans() {
        return loanService.getAllLoans();
    }

    @GetMapping("/tasks/{assignee}")
    public List<TaskDTO> getTasks(@PathVariable String assignee) {
        List<Task> rawTasks = taskService.createTaskQuery()
                .taskAssignee(assignee)
                .includeProcessVariables()
                .list();

        return rawTasks.stream()
                .map(TaskDTO::new)
                .collect(Collectors.toList());
    }



    @PostMapping("/tasks/{taskId}/complete")
    public String completeTask(@PathVariable String taskId, @RequestParam String outcome) {
        Map<String, Object> vars = new HashMap<>();

        vars.put("outcome", outcome);

        vars.put("status", outcome.toLowerCase());

        boolean approved = "forward".equalsIgnoreCase(outcome) || "approve".equalsIgnoreCase(outcome);
        vars.put("approved", approved);

        taskService.complete(taskId, vars);
        return "Task " + taskId + " completed with outcome: " + outcome;
    }
}

