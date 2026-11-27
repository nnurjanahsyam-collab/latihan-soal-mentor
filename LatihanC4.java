
import java.util.Scanner;

public class LatihanC3 {
    public static void main(String[] args) {
        Scanner p = new Scanner(System.in);
        System.out.print("Jumlah orang: ");
        int or = p.nextInt();
        int usia = 0;

        System.out.print("Usia: ");
        for (int i = 1; i <= or; i++){
            usia = p.nextInt();
            if (usia > 0){
                if (usia <= 12){
                    System.out.print("Orang " + i + ": Anak-anak; ");

                }else if(usia <= 17){
                    System.out.print("Orang " + i + ": Remaja; ");
                }else if(usia <= 59){
                    System.out.print("Orang " + i + ": Dewasa; ");
                }else{
                    System.out.print("Orang " + i + ": Lansia; ");
                }

            }else{
                System.out.print("Umur tidak valid");
            }

        }




    }
    
}
