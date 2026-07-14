import java.util.Scanner;
public class gaand {
            public static void main(String[] args) {
                System.out.println("Gaand Maru Kendra Mai Aapka Swagat Hai..!!!");
                System.out.println("Sahil Sultan Ki gand marne keliye 1 Dabaiye..");
                System.out.println("Sahil Patel Ki gand marne keliye 2 Dabaiye..");
                System.out.println("Nilesh Choudhary Ki gand marne keliye 3 Dabaiye..");
                System.out.println("Tanmay Jogdande Ki gand marne keliye 4 Dabaiye..");
                try (Scanner s = new Scanner(System.in)) {
                    int gand=s.nextInt();
                    switch (gand) {
                        case 1 -> {
                            System.out.println("Sahil Sultan Ki gand maari jaa chukichi hai..Paar Kaali Gand Hai Uski.!!!");
                        }
                        case 2 -> {
                            System.out.println("Sahil Patel Ki gand maari jay Itni kisike gand mai dam nhi..!!!");
                        }
                        case 3 -> {
                            System.out.println("Nilesh Choudhary Ki gand maari jay Itni kisike gand mai dam nhi..!!!");
                        }
                        case 4 -> {
                            System.out.println("Tanmay Jogdande Ki gand maari jay Itni kisike gand mai dam nhi..!!!");
                        }
                            

                        default -> {
                            System.out.println("Gand ke chode 1-4 ke Bicha Ka Dabane Bola Hai..Land..!");
                        }
                    }
                }
            }
            
}
