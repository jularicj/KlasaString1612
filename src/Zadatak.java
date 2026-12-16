import java.util.Scanner;

public class Zadatak {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Unesi niz znakova: ");
        String unos = sc.nextLine();

        int slova = 0;
        int brojevi = 0;
        int ostali_znakovi = 0;

        for(int i = 0; i <unos.length(); i++ ){
            char znak= unos.charAt(i);

            if(Character.isLetter(znak)) {
                slova++;

            }else if (Character.isDigit(znak)){
                brojevi ++;

            }else{
                ostali_znakovi++;
            }
        }
        System.out.println("Slova: "+ slova);
        System.out.println("Brojevi: "+ brojevi);
        System.out.println("Ostali znakovi: "+ ostali_znakovi);
        sc.close();
    }
}
