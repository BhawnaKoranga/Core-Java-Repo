import java.util.Scanner;

class Birds {
    Scanner scr;
    String bnm;
    String bcat;

 
    Birds() {
        bnm = "Parrot";
        bcat = "Migratory";
    }

    void get() {
        scr = new Scanner(System.in);
        System.out.println("Enter bird name:");
        bnm = scr.nextLine();
        System.out.println("Enter bird type (Migratory/Non-Migratory):");
        bcat = scr.nextLine();
    }

    void show() {
        System.out.println("Bird Name: " + bnm);
        System.out.println("Bird Category: " + bcat);
    }

    public static void main(String[] args) 
{
        Birds bd = new Birds(); 
        bd.show();             
        bd.get();              
        bd.show();              
    }
}
