package lists;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ListIntroduction {
    public static void main(String[] args) {
        getUserNames();
    }

    public static void getUserNames(){
        List<String> names = new ArrayList<>();
        //List -> Interface
        //ArrayList -> Implementation of a list interface

        Scanner scanner = new Scanner(System.in);

        while(true) {
            System.out.println("Type Y to enter new name or N to stop.");
            String command = scanner.nextLine();

            if(!command.equalsIgnoreCase("Y") && !command.equalsIgnoreCase("N")){
                System.out.println("Invalid input.");
            }else if(command.equalsIgnoreCase("Y")){
                System.out.println("Enter a name: ");
                String name = scanner.nextLine();
                names.add(name);

                System.out.println(names);
            }else {
                break;
            }
        }
    }
}
