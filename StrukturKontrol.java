 
package struktur.kontrol;
 
import java.util.Scanner;

public class StrukturKontrol {
 
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
         System.out.print("Masukan angka : ");
         int angka = input.nextInt();
         
         if(angka % 2 == 0){
             System.out.println("Anaka " + angka +" ini termasuk genap ");
         }else{
             System.out.println("Angka "+ angka +"ini termasuk ganjil");
         }
    }
    
}
