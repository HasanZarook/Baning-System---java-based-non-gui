package Bank;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
public class Bank implements Serializable {
    private  String bank_name;

    public static List<Client> ClList = new ArrayList<>();
    public static List<Account> AcList = new ArrayList<>();

    public void setBank_name(String bank_name) {
        this.bank_name = bank_name;
    }

    public Bank(String bank_name) {
        this.bank_name = bank_name;
    }

    public Client addClient(Person p) throws IOException {
        Client Customer = new Client(p);
        ClList.add(Customer);
     try{   FileOutputStream fos = new FileOutputStream("C:\\Users\\User\\IdeaProjects\\untitled\\src\\Bank\\clients.txt");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(ClList);
        oos.close();
        fos.close();}
     catch (Exception e){
         e.printStackTrace();
     }
        return Customer;
    }

    public Account addAccount(float amount,Client c ) throws IOException {

        for (Client a : ClList){
            if(a.getID()==c.getID()){
                Account b = new Account(amount,c);
                AcList.add(b);
                c.addAccount(b);
                try{ FileOutputStream fos = new FileOutputStream("C:\\Users\\User\\IdeaProjects\\untitled\\src\\Bank\\accounts.txt");
                    ObjectOutputStream oos = new ObjectOutputStream(fos);
                    oos.writeObject(AcList);
                    oos.close();
                    fos.close();}
                catch (Exception e){
                    e.printStackTrace();
                }try{ FileOutputStream fos = new FileOutputStream("C:\\Users\\User\\IdeaProjects\\untitled\\src\\Bank\\clients.txt");
                    ObjectOutputStream oos = new ObjectOutputStream(fos);
                    oos.writeObject(ClList);
                    oos.close();
                    fos.close();}
                catch (Exception e){
                    e.printStackTrace();
                }
                return b;
            }

        }
        return null;
    }




  /*  public Account searchAccount(int id){
        for(Account q : AcList){
            if(q.getNumber()==id);


        }
        return ;
    } */

    public void removeClient(int id){
        for (Client w:ClList){
            if (w.getID()==id){
                ClList.remove(id);
                w=null;
            }

        }
        System.gc();
    }

    public float totalAmount(){
        float value=0;
        for(Account r:AcList){
            value= value+ r.getAmount();
        }
        return value;
    }

    public static Account  searchAccount(int ID)
    {

        for(Account acc:AcList)
        {
            if(acc.getNumber()== ID )
                return acc;
        }
        return null;
    }


    @Override
    public String toString(){
        for(Client y :ClList){
            System.out.println(y);
        }
        return "";
    }
}
