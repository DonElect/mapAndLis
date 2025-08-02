package maps;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MapIntroduction {
    public static void main(String[] args) {
        mapTest();
    }

   public static void mapTest() {
       Map<String, Integer> ageMap = new HashMap<>();
       Scanner scanner = new Scanner(System.in);

       while(true){
           System.out.println("Type Y to enter new name or N to stop:");
           String command = scanner.nextLine();

           if(!command.equalsIgnoreCase("Y") && !command.equalsIgnoreCase("N")){
               System.out.println("Invalid input.");
           }else if(command.equalsIgnoreCase("Y")){
               System.out.println("Enter a name: ");
               String name = scanner.nextLine();

               System.out.println("Enter a age: ");
               int age = scanner.nextInt();

               ageMap.put(name, age);

               System.out.println(ageMap);
           }else {
               break;
           }
       }

       //Calculate average of total age = total age/total number of age
        for (Map.Entry<String, Integer> entry : ageMap.entrySet()) {
            if (entry.getKey().toLowerCase().contains("m")){
                System.out.println(entry.getKey() + " : "+ entry.getValue());
            }
        }

        for(String key : ageMap.keySet()){
            System.out.println(key + " : "+ ageMap.get(key));
        }
   }
}
