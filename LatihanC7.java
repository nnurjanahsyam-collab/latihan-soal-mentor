import java.util.Scanner;

public class LatihanC6 {
    public static void main(String[] args){
        Scanner p = new Scanner(System.in);
        int saldo = p.nextInt();
        int jumlah = p.nextInt();
        

        for (int i = 1; i <= jumlah ; i++){
            int jenis = p.nextInt();
            int nomi = p.nextInt();
                if(jenis == 1){
                   saldo += nomi;
                   System.out.println("Saldo: " + saldo);
                }if (jenis == 2){
                    saldo -= nomi;
                    if(saldo < 0){
                        System.out.println("transaksi terakhir ditolak karena saldo tidak cukup");
                    }
                    System.out.println("Saldo: " + saldo);
                }
            
           
        }

    }
    
}
