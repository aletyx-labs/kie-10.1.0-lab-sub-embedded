package ai.aletyx.workshop.sub.embedded;

import java.io.Serializable;

public class LoanApplicant implements Serializable {

    private String name;
    private Integer income;
    private Integer expenses;

    public LoanApplicant(){
    }
    
    public LoanApplicant(String name, Integer income, Integer expenses) {
        this.name = name;
        this.income = income;
        this.expenses = expenses;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Integer getIncome() {
        return income;
    }
    public void setIncome(Integer income) {
        this.income = income;
    }
    public Integer getExpenses() {
        return expenses;
    }
    public void setExpenses(Integer expenses) {
        this.expenses = expenses;
    }

    

}
