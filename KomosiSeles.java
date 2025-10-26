 
package struktur.kontrol;
 
import java.util.Scanner;

public class KomosiSeles {
    public static void main (String[] args){
     Scanner input = new Scanner(System.in);
     System.out.print("Pendapatan selesman : ");
     double seles = input.nextInt();
     
     
     if (seles <= 2000000){
         int jasa = 100000;
         System.out.println("Anda mendapatkan jasa "+jasa+"rb dan mendapatan uang komisi 10% sebesar " + 0.1 * seles);
    }else if (seles > 2000000 && seles <= 5000000){
        int jasa = 200000;
         System.out.println("Anda mendapatkan jasa "+jasa+"rb dan mendapatan uang komisi 15% sebesar " + 0.15 * seles);        
    }else if (seles > 5000000){
        int jasa = 300000;
         System.out.println("Anda mendapatkan jasa "+jasa+"rb dan mendapatkan uang komisi 20% sebesar " + 0.20 * seles);
    }
    
    }
}
