package Bank;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Person implements Serializable {
    @Override
    public String toString() {
        return "Person{" +
                "Name='" + Name + '\'' +
                ", CNIC='" + CNIC + '\'' +
                ", number='" + number + '\'' +
                '}';
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getCNIC() {
        return CNIC;
    }

    public void setCNIC(String CNIC) {
        this.CNIC = CNIC;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }


    public Person(String name, String CNIC, String number) {
        Name = name;
        this.CNIC = CNIC;
        this.number = number;
    }

    public Person()  {
    }

    String Name;
    String CNIC;
    String number;
}

public class Driver {
    private static List<Person> persons = new ArrayList<Person>();
    private static Person  searchPerson(String ID)
    {
        for(Person p:persons)
        {
            if(p.getCNIC().compareTo(ID)==0)
                return p;
        }
        return null;
    }
    private static void loadPeople()
    {
        try {
            File file = new File("src/Bank/persons.txt");
            Scanner sc = new Scanner(file);

// read() method : reading and printing Characters
            // one by one
            while (sc.hasNextLine())
            {
                String l=sc.nextLine();
                String st[]=l.split(",");
                Person p=new Person(st[0],st[1],st[2]);
                persons.add(p);
                System.out.println(l);

            }}
        catch(Exception e)
        {
            e.printStackTrace();
        }

    }


    public static void main(String args[]) throws IOException, ClassNotFoundException {
        Bank bank = loadBank();
        //the department only exists in the university
        loadPeople();
        loadCustomers();
        loadAccounts();
        Scanner input = new Scanner(System.in);
        String choice="";
        while(choice.compareTo("F")!=0)
        {
            System.out.println("Enter the following \n C - adding clients \n A - adding account");
            System.out.println(" W - withdrawing money \n D - deposit money \n I - client Info \n B - Bank's Info ");
            System.out.println(" X - Account detail \n F - exit");
            switch(input.next())
            {
                case "C":
                {
                    System.out.println("Enter the CNIC number :");
                    String str =input.next();
                    for(Person per : persons){
                      /*  if (persons.contains(str)){
                            System.out.println("CNIC founded");
                        }
                        else {
                            System.out.println("CNIC not found");
                        }*/

                        if(str.equals(per.getCNIC())){
                            bank.addClient(per);
                            System.out.println("Successfully Created!");

                        }


                    }
                    break;
                }
                case "A":
                {
                    System.out.println("Enter the CNIC number to add an account");
                    String str = input.next();
                    for(Client cl : bank.ClList){
                        /*if (bank.ClList.contains(str)){
                            System.out.println("Client founded, who has this CNIC");
                        }
                        else{
                            System.out.println("Clien is not exist, with this CNIC!!!");
                        }*/

                        if (str.equals(cl.PersonDetails.getCNIC())){
                            System.out.println("Enter the Starting money :");
                            float stMon = input.nextFloat();
                            Account acc = bank.addAccount(stMon,cl);                //attributes of addAccount (amo,acholder#cnic)

                            System.out.println(acc.getNumber());
                        }
                    }
                    break;
                }
                case "W":
                {
                    System.out.println("#Enter CNIC: \n#Enter Account Number:");
                    String str =input.next();
                    int num = input.nextInt();
                    for (Client c : bank.ClList){
                        if (str.equals(c.PersonDetails.getCNIC())){
                            for(Account acc : bank.AcList){
                                if(acc.getNumber() == num) {
                                    System.out.println("Enter the Withdraw money :");
                                    float money = input.nextFloat();
                                    if (acc.getAmount() > money){
                                        float rembal = acc.withdraw(money);
                                        System.out.println("Money Withdraw successfully!!!");
                                        System.out.println("Your Remaining balance is :"+rembal);
                                    }
                                    else{
                                        System.out.println("You don't have sufficient balance!!!");
                                    }

                                }
                                else{
                                    System.out.println("You don't have this account number!!!");
                                    break;
                                }
                            }
                        }
                    }break;
                }
                case "D":
                {
                    System.out.println("#Enter CNIC: \n#Enter Account Number:");
                    String str = input.next();
                    int num = input.nextInt();
                    for(Client c : bank.ClList){
                        if(str.equals(c.PersonDetails.getCNIC())){
                            for(Account acc : bank.AcList){
                                if(acc.getNumber() == num){
                                    System.out.println("Enter the deposit money :");
                                    float money = input.nextFloat();
                                    float crrbal= acc.deposit(money);
                                    System.out.println("You deposited your money Successfully!!!");
                                    System.out.println("Your current balance is :"+crrbal);
                                }
                                else{
                                    System.out.println("You don't have this account number!!!");
                                    break;
                                }
                            }
                        }
                    }break;
                }
                case "I":
                {
                    System.out.println("Enter the CNIC to get details :");
                    String str = input.next();
                    int x=1;
                    for (Client c : bank.ClList){
                        if (str.equals(c.PersonDetails.getCNIC())){
                            System.out.println(c.PersonDetails);
                             x=0;
                        }
                    }
                        if(x==1)
                            System.out.println("you don't have any info to this CNIC!!!");
                            break;
                }

                case "B":
                {
                    System.out.println(bank);
                    break;
                }
                case "X":
                {
                    System.out.println("Enter the CNIC number: \nEnter the Account number:");
                    String str = input.next();
                    int num = input.nextInt();
                    for(Client c : bank.ClList){
                        if(str.equals(c.PersonDetails.getCNIC())){
                            for(Account acc : bank.AcList){
                                if(acc.getNumber()==num){
                                    System.out.println(acc);
                                }
                            }
                        }
                    }
                    break;
                }
                case "F":{
                    choice="F";
                }
                default:
                    System.out.println("Enter valid input");

            }
        }


    }

    private static void loadAccounts() throws IOException, ClassNotFoundException {
        try{FileInputStream fis = new FileInputStream("C:\\Users\\User\\IdeaProjects\\untitled\\src\\Bank\\accounts.txt");
        ObjectInputStream ois = new ObjectInputStream(fis);
        Bank.AcList= (List<Account>) ois.readObject();
        fis.close();
        ois.close();}
        catch (Exception e){
            e.printStackTrace();

        }

    }

    private static Bank loadBank() throws IOException, ClassNotFoundException {
            Bank ban = new Bank("BOC");
        return ban;
    }

    private static void loadCustomers() throws IOException, ClassNotFoundException {
        try{FileInputStream fis =  new FileInputStream("C:\\Users\\User\\IdeaProjects\\untitled\\src\\Bank\\clients.txt");
        ObjectInputStream ois = new ObjectInputStream(fis);
        Bank.ClList= (List<Client>) ois.readObject();
        fis.close();
        ois.close();}
catch (Exception e){
            e.printStackTrace();
}
    }
}