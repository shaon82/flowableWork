package com.leads.workflow_demo.workflowListener;

import com.leads.workflow_demo.model.LoanRequest;
import com.leads.workflow_demo.repository.LoanRequestRepository;
import org.flowable.engine.delegate.TaskListener;
import org.flowable.task.service.delegate.DelegateTask;
import org.springframework.stereotype.Component;

@Component
public class LoanWorkflowListener implements TaskListener {

    private final LoanRequestRepository repository;

    public LoanWorkflowListener(LoanRequestRepository repository) {
        this.repository = repository;
    }

    @Override
    public void notify(DelegateTask delegateTask) {
        Long loanId = (Long) delegateTask.getVariable("loanId");
        if (loanId == null) {
            return;
        }
        LoanRequest loan = repository.findById(loanId).orElseThrow(
                () -> new RuntimeException("LoanRequest not found for ID: " + loanId)
        );

        String taskName = delegateTask.getName();

        String outcome = (String) delegateTask.getVariable("outcome");

        if (outcome == null) {
            outcome = "forward";
        }

        delegateTask.setVariable("status", outcome.toLowerCase());


        String dbStatus = "";

        switch (outcome.toLowerCase()) {
            case "cancel":
                dbStatus = "CANCELLED";
                break;
            case "back":
                dbStatus = "SENT_BACK_FOR_REVISION";
                break;
            case "approve":
                dbStatus = "APPROVED_READY_FOR_DISBURSEMENT";
                break;
            case "forward":
            default:
                dbStatus = "APPROVED_BY_" + taskName.toUpperCase();
                break;
        }

        if (taskName.toLowerCase().equals("initiator")) {
            dbStatus = "FORWARDED_TO_RM";
        }

        loan.setStatus(dbStatus);
        System.out.println(dbStatus);

        repository.save(loan);
    }
}