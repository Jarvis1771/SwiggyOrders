import java.util.Scanner;
public class InstaLogin {
            public static void main(String[] args) {
                String user=("Tanny_1771");
                String pass=("T@nny1771");
                try (Scanner s = new Scanner(System.in)) {
                        System.out.println("Welcome to Instagram World");
                            System.out.println("Plz Enter Your Id, PassWord");
                            System.out.println("Enter Your Username");
                            String un=s.next();
                            System.out.println("Enter Your Password");
                            String pwd=s.next();

                            if(user.equals(un)){
                                    if(pass.equals(pwd)){
                                       System.out.println("Login Succefull");         
                                    }
                                    else{
                                        System.out.println("Invalid Password");
                                    }
                            }
                            else{
                                    System.out.println("Invalid Username");
                            }
            }
            }
}
