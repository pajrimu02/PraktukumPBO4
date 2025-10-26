 
package struktur.kontrol;
 
import java.util.Scanner;

public class KasirDiskon {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Apakah anda mempunyai member (ya/tidak): ");
        String member = input.nextLine();
        
        
        System.out.print("Total belanja : ");
        double tobel = input.nextInt();
        
        double diskon = 0;
        if(member.equalsIgnoreCase("ya")|| member.equalsIgnoreCase("y")){
            if(tobel >= 500000){
               diskon = 50000;
            }else if (tobel >= 100000){
                diskon = 15000;
            }
        }else {
            if(tobel > 100000){
                diskon = 10000;
            }
        }
        
       
        double tobay = (tobel - diskon);
        System.out.println("Diskon yang di dapat : " + diskon);
        System.out.println("Yang harus di bayar : "+ tobay);
        
        System.out.print("\nMasukan uang pembayaran : " );
        int bayar = input.nextInt();
        
        double kembalian = (bayar - tobay);
        System.out.println("Uang kembalian : "+ kembalian );
    }
}
