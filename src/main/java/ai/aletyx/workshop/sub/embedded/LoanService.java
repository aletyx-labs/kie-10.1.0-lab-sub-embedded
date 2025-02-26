package ai.aletyx.workshop.sub.embedded;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class LoanService {

    public LoanApplicant geApplicant(Integer loanId){
        return new LoanApplicant("Alex", 100000, 10000 );
    }

}
