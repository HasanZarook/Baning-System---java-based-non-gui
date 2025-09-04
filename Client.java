package Bank;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Client implements Serializable {
    public int ID;
    public  Person PersonDetails;
    public  List<Account> AcList = new ArrayList<>();

    static int count=1;

    public Client(Person personDetails) {
        ID=count;
        count++;
        this.PersonDetails = personDetails;
    }

    public float totalAmount() {
        float totAm = 0;
        if (AcList != null) {
            for (Account a : AcList) {
                totAm += a.getAmount();
            }
        }
        return totAm;
    }



    public int getID() {
        return ID;
    }

    public void withdraw(float amount, int accNo){
        for (Account b :AcList)
           if (b.getNumber()==accNo){
               b.withdraw(amount);
           }
    }

    public float deposit (float amount,int accNo){
        float current_balance=0;
        for (Account s :AcList)
            if (s.getNumber()==accNo){
               s.deposit(amount);
               current_balance=s.getAmount();
            }
        return current_balance;
    }

    public void addAccount(Account a) {
        AcList.add(a);
    }





    @Override
    public String toString(){
        String h= PersonDetails.toString()+"\nID Number="+this.ID+"\ntotal amount of this person="+totalAmount();
        return h;
    }
}
