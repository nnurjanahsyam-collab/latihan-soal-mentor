import java.util.Scanner;

public class Latihanc2 {
    public static void main(String[] args){
        Scanner p = new Scanner(System.in);
        int n = p.nextInt();
         int faktor = 0;
       
       

        for (int i = 1; i <= n; i++){ 
            for (int j = 1; j <= i; j++){
                  if(i % j == 0){
                    faktor++;
                }
               
            }
              System.out.print(i + " : " + faktor + " faktor; ");
              faktor = 0;
            

        }

       



    }
    
}
