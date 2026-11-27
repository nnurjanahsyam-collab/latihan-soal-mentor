
import java.util.Scanner;

public class LatihanC {
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        System.out.print("Jumlah hari: ");
        int hari = p.nextInt();
        int total = 0;
        int suhu =0;
        
        int tertinggi = 0;
        int terendah = 0;
        System.out.print("Suhu: ");

        for (int i = 1; i <= hari; i++) {
            suhu = p.nextInt();
            total += suhu;
            if(tertinggi < suhu){
                tertinggi = suhu;

            }
            if (i == 1){
             terendah = suhu;
           
            } 
             if(terendah > suhu){
                terendah = suhu;
            }   
        if(suhu > 30){
            System.out.println("Kategori suhu: " + suhu + " Panas, ");
        }else if(suhu <= 30 && suhu >= 20){
            System.out.println("Kategori suhu: " + suhu + " Normal, ");
        }else if(suhu < 20){
            System.out.println( "Kategori suhu: " + suhu + " Dingin, ");
        }

        }

        double rata = (double) total / hari;

        System.out.println("Tertinggi: " + tertinggi);
        System.out.println("Terendah: " + terendah);
        System.out.println("Rata - rata: " + rata);

       

       
    }
    
}
