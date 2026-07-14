import java.util.Scanner;
class Exp1 
{
            
            public static void main(String[] args) 
            {
                try (Scanner s = new Scanner(System.in)) {
                  System.out.println("Enter the Charater ");
                  char ch = s.next().charAt(0);
                  if(ch>='A'&&ch<='Z'|| ch>='a'&&ch<='z')
                  {
                  switch (ch)
                  {
                          case 'a','e','i','o','u','A','E','I','O','U' ->                         {
                                      System.out.println(ch + " is a Vowel");
                          }
                          default -> {
                                      System.out.println(ch + " is a consonant");
                          }
                   }
                   }
                  else if (ch>='0'&&ch<='9')
                  {
                    System.out.println(ch + "it is a number");
                  }
                  else{
                       System.out.println(ch + "it is a s char");
                  }
                }
            

            }

            
}
