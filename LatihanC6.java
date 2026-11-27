import java.util.Scanner;

public class LatihanC5 {
    public static void main(String[] args){
        Scanner p = new Scanner(System.in);
        int n = p.nextInt();
        int a = 0;

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                a = n * n;
                if(i == 1 || i == n || j == 1 || j == n){
                    System.out.print("#");

                }else {
                    System.out.print(".");
                }

               

            }
            System.out.println();
        }
        

    }
    
}
