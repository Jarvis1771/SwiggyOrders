import java.util.Scanner;
public class GmailLog {
            public static void main(String[] args) {
                String user=("tanny1771@gmail.com");
                String pass=("T@nny1771");
                try (Scanner s = new Scanner(System.in)) {
                        System.out.println("Welcome to Gmail");
                            System.out.println("Plz Enter Your Email Id, PassWord");
                            System.out.println("Enter Your Email Id");
                            String un=s.next();


                            if(user.equals(un)){
                                    System.out.println("Enter Your Password");
                                    String pwd=s.next();
                                    if(pass.equals(pwd)){
                                       System.out.println("Login Succefull");         
                                    }
                                    else{
                                        System.out.println("Invalid Password");
                                    }
                            }
                            else{
                                    System.out.println("Invalid Email Id");
                            }
            }
            }
}
