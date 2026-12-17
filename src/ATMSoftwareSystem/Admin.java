package ATMSoftwareSystem;

public class Admin {
	static Account accs[]=new Account[100];
	static int index=0;
	private static final String ADMIN_PIN = "1234";
    
    public boolean login(String enteredPin) {
        return ADMIN_PIN.equals(enteredPin);
    }
    public void addAccount(Account acc) {
    	
    }
    
    public void viewAllAccounts() {
        
    }

    public void deleteAccount(String accountNumber) {
     
    }

}
