import java.util.ArrayList;
import java.util.List;

public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

	    // FIX: Initialize result list to avoid NullPointerException
	    List<LoanAccount> result = new ArrayList<>();

	   
	    for (LoanAccount account : accounts) {

	        // FIX: Skip null account objects inside list
	        if (account == null) {
	            continue;
	        }

	        // FIX: dueDate can be null for restructured accounts
	        if (account.getDueDate() != null &&
	                account.getDueDate().before(new Date())) {

	            if (account.getOutstandingBalance() > 0) {
	                result.add(account);
	            }
	        }
	    }

	    return result;
	}
	// LoanAccount fields:
	// Date dueDate — may be null for restructured accounts
	// double outstandingBalance
	// String accountId — always non-null

    // FIX1 : The original code initialized result as null, 
    // causing a NullPointerException when result.add(account) was executed.
    // Initializing it with new ArrayList<>() ensures overdue accounts can 
    // be safely added and an empty list is returned when no matches are found.

    // FIX2 : Some entries in the accounts list may be null, and accessing methods 
    // on a null object would cause a NullPointerException.
    // This check safely skips invalid records while continuing to process the remaining accounts

    // FIX3 : According to the requirements, restructured loan accounts may have a null dueDate.
    // The null check prevents calling .before() on a null value and ensures only accounts 
    // with a valid due date are evaluated for overdue status.