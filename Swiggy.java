import java.util.Random;
import java.util.Scanner;

public class Swiggy {
            public static void main(String[] args) {
                System.out.println("Wlecome to Swiggy, What will you like to order..");
                Scanner s = new Scanner(System.in);
                Random r = new Random(); 
                char ch;
                do{
                System.out.println("Press 1 for Breakfast Item.");
                System.out.println("Press 2 for Lunch Item.");
                System.out.println("Press 3 for Dinner Item.");
                System.out.println("Press 4 for Dessert Item.");
                System.out.println("Press 5 for Soft Drinks.");
                int rnd=r.nextInt(1000);
                {
                    int choice=s.nextInt();
                      switch(choice) {
                         case 1 -> {
                             System.out.println("What Will you like to have on Breakfast..?");
                             System.out.println("Press 1 for Poha.");
                             System.out.println("Press 2 for Misal Pav.");
                             System.out.println("Press 3 for Vada Pav.");
                             System.out.println("Press 4 for Idli Vada.");
                             System.out.println("Press 5 for Dosa or Masala Dosa.");
                             int choice1=s.nextInt();
                                 switch (choice1) {
                                    case 1 -> {
                                         System.out.println("You Have Successfully placed order for Poha, Enjoy your meal.");
                                         System.out.println("Your Order Number is " + rnd);
                                         }
                                    case 2 -> {
                                         System.out.println("You Have Successfully placed order for Misal Pav, Enjoy your meal.");
                                         System.out.println("Your Order Number is " + rnd);
                                         }
                                    case 3 -> {
                                         System.out.println("You Have Successfully placed order for Vada Pav, Enjoy your meal.");
                                         System.out.println("Your Order Number is " + rnd);
                                         }
                                    case 4 -> {
                                         System.out.println("What will Like to Have Idli or Vada..?");
                                         System.out.println("Press 1 for Idli.");
                                         System.out.println("Press 2 for Vada.");
                                         int choice2=s.nextInt();
                                             switch (choice2) {
                                                     case 1 -> {
                                                          System.out.println("You Have Successfully placed order for Idli, Enjoy your meal.");
                                                          System.out.println("Your Order Number is " + rnd);
                                                     }
                                                     case 2 -> {
                                                          System.out.println("You Have Successfully placed order for Vada, Enjoy your meal.");
                                                          System.out.println("Your Order Number is " + rnd);
                                                     }
                                                     default -> {
                                                           System.out.println("Pleas enter valid input.");
                                                     }
                                             }
                                         }
                                    case 5 -> {
                                         System.out.println("What will Like to Have Dosa or Msala Dosa..?");
                                         System.out.println("Press 1 for Dosa.");
                                         System.out.println("Press 2 for Masala Dosa.");
                                         int choice3=s.nextInt();
                                             switch (choice3) {
                                                     case 1 -> {
                                                          System.out.println("You Have Successfully placed order for Dosa, Enjoy your meal.");
                                                          System.out.println("Your Order Number is " + rnd);
                                                     }
                                                     case 2 -> {
                                                          System.out.println("You Have Successfully placed order for Masala Dosa, Enjoy your meal.");
                                                          System.out.println("Your Order Number is " + rnd);
                                                     }
                                                     default -> {
                                                           System.out.println("Pleas enter valid input.");
                                                     }
                                                 }
                                         }
                                  default -> System.out.println("Pleas enter valid input.");
                                  }

                            }

                            case 2 -> {
                             System.out.println("What Will you like to have for Lunch..?");
                             System.out.println("Press 1 for Veg.");
                             System.out.println("Press 2 for Non-Veg.");
                             System.out.println("Press 3 for Thali.");
                             System.out.println("Press 4 for Roti or Naan.");
                             System.out.println("Press 5 for Biryani.");
                             int choice4=s.nextInt();
                                 switch (choice4) {
                                         case 1 -> {
                                                     System.out.println("What will Like to Have in Veg..?");
                                                     System.out.println("Press 1 for Daal Khichadi.");
                                                     System.out.println("Press 2 for Daal Rice.");
                                                     System.out.println("Press 3 for Butter Paneer.");
                                                     System.out.println("Press 4 for Mix Veg.");
                                                     int choice5=s.nextInt();
                                                         switch (choice5) {
                                                                 case 1 -> {
                                                                      System.out.println("You Have Successfully placed order for Khichadi, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 2 -> {
                                                                      System.out.println("You Have Successfully placed order for Daal Rice, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 3 -> {
                                                                             System.out.println("You Have Successfully placed order for Butter Paneer, Enjoy your meal.");
                                                                             System.out.println("Your Order Number is " + rnd);
                                                                        }
                                                                 case 4 -> {
                                                                      System.out.println("You Have Successfully placed order for Mix Veg, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 default -> {
                                                                       System.out.println("Pleas enter valid input.");
                                                                 }
                                                             }
                                                     }
                                         case 2 -> {
                                                     System.out.println("What will Like to Have in Non Veg..?");
                                                     System.out.println("Press 1 for Daal Ghosh.");
                                                     System.out.println("Press 2 for Mutton Gravy.");
                                                     System.out.println("Press 3 for Butter Chichek.");
                                                     System.out.println("Press 4 for Fish Fry.");
                                                     int choice6=s.nextInt();
                                                         switch (choice6) {
                                                                 case 1 -> {
                                                                      System.out.println("You Have Successfully placed order for Daal Ghosh Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 2 -> {
                                                                      System.out.println("You Have Successfully placed order for Mutton Gravy, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 3 -> {
                                                                      System.out.println("You Have Successfully placed order for Butter Chichek, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 4 -> {
                                                                      System.out.println("You Have Successfully placed order for Fish Fry, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 default -> {
                                                                       System.out.println("Pleas enter valid input.");
                                                                 }
                                                             }
                                                     }
                                         case 3 -> {
                                                     System.out.println("What will Like to Have in Thali..?");
                                                     System.out.println("Press 1 for Veg Thali.");
                                                     System.out.println("Press 2 for Chicken Thali.");
                                                     System.out.println("Press 3 for Mutton Thali.");
                                                     System.out.println("Press 4 for Fish Thali.");
                                                     int choice7=s.nextInt();
                                                         switch (choice7) {
                                                                 case 1 -> {
                                                                      System.out.println("You Have Successfully placed order for Veg Thali, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 2 -> {
                                                                      System.out.println("You Have Successfully placed order for Chicken Thali, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 3 -> {
                                                                      System.out.println("You Have Successfully placed order for Mutton Thali, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 4 -> {
                                                                      System.out.println("You Have Successfully placed order for Fish Thali, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 default -> {
                                                                       System.out.println("Pleas enter valid input.");
                                                                 }
                                                             }
                                                     }
                                         case 4 -> {
                                                     System.out.println("What will Like to Have in Roti or Naan..?");
                                                     System.out.println("Press 1 for Tandoori Roti.");
                                                     System.out.println("Press 2 for Butter Roti.");
                                                     System.out.println("Press 3 for Butter Naan.");
                                                     System.out.println("Press 4 for Garlic Naan.");
                                                     int choice8=s.nextInt();
                                                         switch (choice8) {
                                                                 case 1 -> {
                                                                      System.out.println("You Have Successfully placed order for Tandoori Roti, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 2 -> {
                                                                      System.out.println("You Have Successfully placed order for Butter Roti, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 3 -> {
                                                                      System.out.println("You Have Successfully placed order for Butter Naan, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 4 -> {
                                                                      System.out.println("You Have Successfully placed order for Garlic Naan Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 default -> {
                                                                       System.out.println("Pleas enter valid input.");
                                                                 }
                                                             }
                                                     }
                                         case 5 -> {
                                                     System.out.println("What will Like to Have in Biryani..?");
                                                     System.out.println("Press 1 for Veg Biryani.");
                                                     System.out.println("Press 2 for Chicken Biryani");
                                                     System.out.println("Press 3 for Mutton Biryani");
                                                     System.out.println("Press 4 for Prawns Biryani.");
                                                     int choice9=s.nextInt();
                                                         switch (choice9) {
                                                                 case 1 -> {
                                                                      System.out.println("You Have Successfully placed order for Veg Biryani, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 2 -> {
                                                                      System.out.println("You Have Successfully placed order for Chicken Biryani, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 3 -> {
                                                                      System.out.println("You Have Successfully placed order for Mutton Biryani, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 4 -> {
                                                                      System.out.println("You Have Successfully placed order for Prawns Biryani, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 default -> {
                                                                       System.out.println("Pleas enter valid input.");
                                                                 }
                                                             }
                                                     }

                                  default -> System.out.println("Pleas enter valid input.");
                                  }

                            }
                            case 3 -> {
                             System.out.println("What Will you like to have for Dinner..?");
                             System.out.println("Press 1 for Veg.");
                             System.out.println("Press 2 for Non-Veg.");
                             System.out.println("Press 3 for Thali.");
                             System.out.println("Press 4 for Roti or Naan.");
                             System.out.println("Press 5 for Biryani.");
                             int choice10=s.nextInt();
                                 switch (choice10) {
                                         case 1 -> {
                                                     System.out.println("What will Like to Have in Veg..?");
                                                     System.out.println("Press 1 for Daal Khichadi.");
                                                     System.out.println("Press 2 for Daal Rice.");
                                                     System.out.println("Press 3 for Butter Paneer.");
                                                     System.out.println("Press 4 for Mix Veg.");
                                                     int choice11=s.nextInt();
                                                         switch (choice11) {
                                                                 case 1 -> {
                                                                      System.out.println("You Have Successfully placed order for Khichadi, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 2 -> {
                                                                      System.out.println("You Have Successfully placed order for Daal Rice, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 3 -> {
                                                                             System.out.println("You Have Successfully placed order for Butter Paneer, Enjoy your meal.");
                                                                             System.out.println("Your Order Number is " + rnd);
                                                                        }
                                                                 case 4 -> {
                                                                      System.out.println("You Have Successfully placed order for Mix Veg, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 default -> {
                                                                       System.out.println("Pleas enter valid input.");
                                                                 }
                                                             }
                                                     }
                                         case 2 -> {
                                                     System.out.println("What will Like to Have in Non Veg..?");
                                                     System.out.println("Press 1 for Daal Ghosh.");
                                                     System.out.println("Press 2 for Mutton Gravy.");
                                                     System.out.println("Press 3 for Butter Chichek.");
                                                     System.out.println("Press 4 for Fish Fry.");
                                                     int choice12=s.nextInt();
                                                         switch (choice12) {
                                                                 case 1 -> {
                                                                      System.out.println("You Have Successfully placed order for Daal Ghosh Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 2 -> {
                                                                      System.out.println("You Have Successfully placed order for Mutton Gravy, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 3 -> {
                                                                      System.out.println("You Have Successfully placed order for Butter Chichek, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 4 -> {
                                                                      System.out.println("You Have Successfully placed order for Fish Fry, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 default -> {
                                                                       System.out.println("Pleas enter valid input.");
                                                                 }
                                                             }
                                                     }
                                         case 3 -> {
                                                     System.out.println("What will Like to Have in Thali..?");
                                                     System.out.println("Press 1 for Veg Thali.");
                                                     System.out.println("Press 2 for Chicken Thali.");
                                                     System.out.println("Press 3 for Mutton Thali.");
                                                     System.out.println("Press 4 for Fish Thali.");
                                                     int choice13=s.nextInt();
                                                         switch (choice13) {
                                                                 case 1 -> {
                                                                      System.out.println("You Have Successfully placed order for Veg Thali, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 2 -> {
                                                                      System.out.println("You Have Successfully placed order for Chicken Thali, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 3 -> {
                                                                      System.out.println("You Have Successfully placed order for Mutton Thali, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 4 -> {
                                                                      System.out.println("You Have Successfully placed order for Fish Thali, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 default -> {
                                                                       System.out.println("Pleas enter valid input.");
                                                                 }
                                                             }
                                                     }
                                         case 4 -> {
                                                     System.out.println("What will Like to Have in Roti or Naan..?");
                                                     System.out.println("Press 1 for Tandoori Roti.");
                                                     System.out.println("Press 2 for Butter Roti.");
                                                     System.out.println("Press 3 for Butter Naan.");
                                                     System.out.println("Press 4 for Garlic Naan.");
                                                     int choice14=s.nextInt();
                                                         switch (choice14) {
                                                                 case 1 -> {
                                                                      System.out.println("You Have Successfully placed order for Tandoori Roti, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 2 -> {
                                                                      System.out.println("You Have Successfully placed order for Butter Roti, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 3 -> {
                                                                      System.out.println("You Have Successfully placed order for Butter Naan, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 4 -> {
                                                                      System.out.println("You Have Successfully placed order for Garlic Naan Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 default -> {
                                                                       System.out.println("Pleas enter valid input.");
                                                                 }
                                                             }
                                                     }
                                         case 5 -> {
                                                     System.out.println("What will Like to Have in Roti or Naan..?");
                                                     System.out.println("Press 1 for Veg Biryani.");
                                                     System.out.println("Press 2 for Chicken Biryani");
                                                     System.out.println("Press 3 for Mutton Biryani");
                                                     System.out.println("Press 4 for Prawns Biryani.");
                                                     int choice15=s.nextInt();
                                                         switch (choice15) {
                                                                 case 1 -> {
                                                                      System.out.println("You Have Successfully placed order for Veg Biryani, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 2 -> {
                                                                      System.out.println("You Have Successfully placed order for Chicken Biryani, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 3 -> {
                                                                      System.out.println("You Have Successfully placed order for Mutton Biryani, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 case 4 -> {
                                                                      System.out.println("You Have Successfully placed order for Prawns Biryani, Enjoy your meal.");
                                                                      System.out.println("Your Order Number is " + rnd);
                                                                 }
                                                                 default -> {
                                                                       System.out.println("Pleas enter valid input.");
                                                                 }
                                                             }
                                                     }

                                  default -> System.out.println("Pleas enter valid input.");
                                  }

                            }
                            case 4 -> {
                             System.out.println("What Will you like to have in Dessert..?");
                             System.out.println("Press 1 for Gulab Jamun.");
                             System.out.println("Press 2 for Jalebi.");
                             System.out.println("Press 3 for Rasgulla.");
                             System.out.println("Press 4 for kheer.");
                             System.out.println("Press 5 for Ice Cream.");
                             int choice16=s.nextInt();
                                 switch (choice16) {
                                    case 1 -> {
                                         System.out.println("You Have Successfully placed order for Gulab Jamub, Enjoy your Dessert.");
                                         System.out.println("Your Order Number is " + rnd);
                                         }
                                    case 2 -> {
                                         System.out.println("You Have Successfully placed order for Jalebi, Enjoy your Dessert.");
                                         System.out.println("Your Order Number is " + rnd);
                                         }
                                    case 3 -> {
                                         System.out.println("You Have Successfully placed order for Rasugulla, Enjoy your Dessert.");
                                         System.out.println("Your Order Number is " + rnd);
                                         }
                                    case 4 -> {
                                         System.out.println("You Have Successfully placed order for Kheer, Enjoy your Dessert.");
                                         System.out.println("Your Order Number is " + rnd);
                                         }
                                    case 5 -> {
                                         System.out.println("You Have Successfully placed order for Ice Cream, Enjoy your Dessert.");
                                         System.out.println("Your Order Number is " + rnd);
                                         }
                                  default -> System.out.println("Pleas enter valid input.");
                                  }

                            }
                            case 5 -> {
                             System.out.println("What Will you like to Drink in Soft Drinks..?");
                             System.out.println("Press 1 for Coco Cola.");
                             System.out.println("Press 2 for Sprite.");
                             System.out.println("Press 3 for Mirinda.");
                             System.out.println("Press 4 for Maaza.");
                             System.out.println("Press 5 for Mountain Dew.");
                             int choice17=s.nextInt();
                                 switch (choice17) {
                                    case 1 -> {
                                         System.out.println("You Have Successfully placed order for Coco Cola, Enjoy your Drink.");
                                         System.out.println("Your Order Number is " + rnd);
                                         }
                                    case 2 -> {
                                         System.out.println("You Have Successfully placed order for Sprite, Enjoy your Drink.");
                                         System.out.println("Your Order Number is " + rnd);
                                         }
                                    case 3 -> {
                                         System.out.println("You Have Successfully placed order for Mirinda, Enjoy your Drink.");
                                         System.out.println("Your Order Number is " + rnd);
                                         }
                                    case 4 -> {
                                         System.out.println("You Have Successfully placed order for Maaza, Enjoy your Drink.");
                                         System.out.println("Your Order Number is " + rnd);
                                         }
                                    case 5 -> {
                                         System.out.println("You Have Successfully placed order for Moutain Dew, Enjoy your Drink.");
                                         System.out.println("Your Order Number is " + rnd);
                                         }
                                  default -> System.out.println("Pleas enter valid input.");
                                  
                                  }

                            }
                             
          
                     default -> System.out.println("Pleas enter valid input.");
                     }
                     System.out.println("Do You want to order something Eles..??");
                     System.out.println("Press Y for Yes & any other Char for No..");
                     ch=s.next().charAt(0);
               }

               }
               while(ch=='Y'||ch=='y');
               System.out.println("Thank You For Using Swiggy..!!");
               s.close();
               
           }
}
