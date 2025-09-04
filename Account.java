package Bank;

import java.io.Serializable;

public class Account implements Serializable {
    private  int number;
    private  float amount;
    private  Client ACholder;

    private static int count=1 ;

    public Account( float amo, Client AChold) {

        number=count;
        this.amount = amo;
        this.ACholder = AChold;
        count ++;

    }

    public int getNumber() {
        return number;
    }

    public float getAmount() {
        return amount;
    }

   public float withdraw(float amount){
        if (this.amount >amount){
            this.amount = this.amount-amount ;
        }
        return this.amount;
    }

    public float deposit(float amount){

            this.amount = this.amount+amount;

        return this.amount;
    }

    @Override
    public String toString()
        {
            String x = "\n";
            x += "Account Number:" + this.number + "\nAccount Holder:" + this.ACholder.PersonDetails.getName() + "\nTotal Amount:" + this.amount;
            return x;}
}


