class BankSystem {
    void DepositMoney(int AmountDeposited) //single argument
    {
        System.out.println("Cash Deposit: " + AmountDeposited);
    }
    void DepositMoney(int AmountDeposited, String ModeOfPayment) //diff arguments
    {
        System.out.println("Deposit by " + ModeOfPayment + ": " + AmountDeposited);
    }
    void DepositMoney(String ModeOfPayment,int AmountDeposited) //diff sequence of arguemnt
    {
        System.out.println("Amount Deposited " + AmountDeposited+ " through "+ModeOfPayment);
    }
    void DepositMoney(boolean DespositedSuccessfully) //diff type of argument
    {
        if(DespositedSuccessfully)
        {
            System.out.println("Deposit Successful");
        }
        else
        {
            System.out.println("Deposit Failed");
        }
    }
}
public class overloading {
    public static void main(String[] args) 
    {
        BankSystem bank = new BankSystem();
        bank.DepositMoney(5000); // Calls first method
        bank.DepositMoney(10000, "UPI");// Calls 2rd method
        bank.DepositMoney("Credit Card", 15000); // Calls 3rd method
        bank.DepositMoney(true); // Calls 4th method
    }
}