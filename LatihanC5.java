import java.util.Scanner;

public class LatihanC4 {
    public static void main(String[] args){
        Scanner p = new Scanner(System.in);
        int n = p.nextInt();
        int a = 0;


        
        for (int i = 1; i <= n; i++){
            a = i * i;
            if(a % 2 == 0){
                System.out.print(i + " - " + a + " -genap; ");
            }else {
                System.out.print(i + " - " + a + " -ganjil; ");

            }
        }

    }
    
}
