import java.util.Scanner;
class CustomerCare
{
            public static void main(String[] args) 
            {
              System.out.println("Welcome to Airtel");
              System.out.println("Press 1 for English");
              System.out.println("Press 2 for Hindi");
              System.out.println("Press 3 for Marathi");
              System.out.println("Press 4 for Kannada");
              try (Scanner s = new Scanner(System.in)) {
                int choice=s.nextInt();

                  switch (choice) {
                      case 1 ->                         {

                             System.out.println("How can I Help You...?");
                             System.out.println("Press 1 to Check Recharge");
                             System.out.println("Press 2 For New Offers");
                             System.out.println("Press 3 For Wifi Offers");
                            int choice1=s.nextInt();
                             switch (choice1) {
                                 case 1 ->                                  {
                                  System.out.println("Your Recharge will end on 21st Dec 2026");
                                 }
                                 case 2 ->                                  {
                                  System.out.println("399 for 1 mounths");
                                  System.out.println("499 for 3 mounths");
                                  System.out.println("399 for 6 mounths");
                                 }
                                 case 3 ->                                  {
                                  System.out.println("Which Wifi Do u Need..?");
                                  System.out.println("Press 1 For Air Fiber");
                                  System.out.println("Press 2 For Airtel Optical Fiber");
                                 }
                                 default -> System.out.println("Enter Valid Number"); 
                             }
                            }
                            case 2 ->                                     {
                                         System.out.println("Mai Aaapki Kaisi Madat Karu?");
                                         System.out.println("Recharge Check Karne Keliye 1 Dabaiye ");
                                         System.out.println("Naye offers keliye 2 Dabaiye ");
                                         System.out.println("Wifi Offers keliye 3 Dabaiye");
                                        int choice1=s.nextInt();
                                         switch (choice1) {
                                             case 1 ->                                              {
                                              System.out.println("Apke recharge ki samapti 21 dec 2026 ko Hogi");
                                             }
                                             case 2 ->                                              {
                                              System.out.println("399 Mai 1 mounths");
                                              System.out.println("499 Mai 3 mounths");
                                              System.out.println("399 Mai 6 mounths");
                                             }
                                             case 3 -> {
                                              System.out.println("Konsa Wifi Chaiye..?");
                                              System.out.println("1 Dabaiye Air Fiber Keliye");
                                              System.out.println("2 Dabaiye Airtel Optical Fiber Keliye");
                                             }
                                             default -> System.out.println("Kripya Sahi Input Chuniye");
                                                 
                                         }
                                        }
                                        case 3 ->                                                 {
                                                     System.out.println("Mi tumchi Kashi Sayat Karu..?");
                                                     System.out.println("Recharge Check Karnya sathi 1 Daaba ");
                                                     System.out.println("Navi offers sathi 2 Daaba ");
                                                     System.out.println("Wifi Offers sathi 3 Daaba");
                                                    int choice1=s.nextInt();
                                                     switch (choice1) {
                                                         case 1 ->                                                          {
                                                          System.out.println("Tuma recharge chi samapti 21 dec 2026 la Holi");
                                                         }
                                                         case 2 ->                                                          {
                                                          System.out.println("399 Madhe 1 mounths");
                                                          System.out.println("499 Madhe 3 mounths");
                                                          System.out.println("399 Madhe 6 mounths");
                                                         }
                                                         case 3 -> {
                                                          System.out.println("Konta Wifi Phijel..?");
                                                          System.out.println("1 Daba Air Fiber sathi");
                                                          System.out.println("2 Daba Airtel Optical Fiber sathi");
                                                         }
                                                         default -> System.out.println("Kripya Sahi Input Chuniye");
                                                             
                                                     }
                                                    }
                                                                
                      default -> System.out.println("Enter Valid Number");
                          
                  }
            }
            
            }
            }
