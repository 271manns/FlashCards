import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>

        
        // Set up file reading   
        String fileName = "numbers.txt";
        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("#|\\r\\n|\\n|\\r");  
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = info.next();
        String valueInfo = info.next();
        HashMap<String,String> map = new HashMap<>();
        String key;
        String value;
        while (info.hasNext())   // Reads the key/value pairs from the file and puts them into the map   
        {
            key = info.next();  
            value = info.next();
            map.put(key,value);
        }
        //part 1 completed in the part1 method
        Scanner sc = new Scanner(System.in);
        System.out.println("Would you like to practice your terms(type 1) or take a quiz(type 2)");
        boolean isValid = false;
        while(!isValid)
        {
            String input = sc.nextLine();
            if(input.equals("1"))
            {
                part1(map, fileName,sc);
                isValid=true;
            }
            else if(input.equals("2"))
            {
                ArrayList<String> vals = new ArrayList(map.keySet());
                int correct = 0;
                int count = 0;
                while(count<5)
                {
                    int ran = (int)(Math.random() * vals.size());
                    System.out.println("What is " + vals.get(ran));
                    String response = sc.nextLine().trim();
                    if(response.equalsIgnoreCase((map.get(vals.get(ran)))))
                    {
                        System.out.println("Correct!");
                        correct++;
                    }
                    else
                    {
                        System.out.println("Incorrect.");
                        
                    }
                    count++;

                }
                System.out.println("Quiz Over. Total Correct: " + correct);
                isValid=true;
            }
            else
            {
                    System.out.println("enter 1 or two");
            }
        }
    }
    public static void part1(Map<String, String> map, String fileName, Scanner scan) throws IOException
    {
        while(true)
        {
            System.out.println("Enter a Flashcard!");
            String input = scan.nextLine();
            if(map.containsKey(input))
            {
                System.out.println(map.get(input));
            }
            else
            {
                System.out.println("No Information Available. Would you like to add this flashcard?");
                boolean isValid = false;
                while(!isValid)
                {
                    String response = scan.nextLine();
                    if(response.equalsIgnoreCase("yes"))
                    {
                        System.out.println("What would you like "+ input + " to say?");
                        String answer = scan.nextLine();
                        map.put(input, answer);
                        //learned how to add instead of replace text file from google
                        try(PrintWriter out = new PrintWriter(new FileWriter(fileName, true))) 
                        {
                            out.println(input + "#" + answer);
                        }
                        
                        isValid = true;
                    }
                    else if(response.equalsIgnoreCase("no"))
                    {
                        isValid = true;
                    }
                    else
                    {
                        System.out.println("not valid input. Enter yes or no.");
                    }
                    
                }
            }
        }
    }
} 
