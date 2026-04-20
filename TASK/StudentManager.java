import java.util.*;
import java.io.*;
class Student{
    int id;
    String name;

    Student(int id,String name){
        this.id=id;
        this.name=name;
    }
}


public class StudentManager{
    public static void saveToFile(ArrayList<String> Students){
            try{
            FileWriter writer=new FileWriter("students.txt");
            for(student s:Students){
                writer.write(s.id+","+s.name+"\n");
            }
            writer.close();
        }
            catch(Exception e){
                System.out.println("Error saving file");
            }
        }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Student> Students=new ArrayList<>();
        try{
            File file=new File("students.txt");
            if(file.exists()){
                Scanner fileReader=new Scanner(file);
                while(fileReader.hasNextLine()){
                    String line=fileReader.nextLine();
                    String[] parts=line.split(",");

                    int id=Integer.parseInt(parts[0]);
                    String name=parts[1];

                    Students.add(new Student(id,name));
                }
                fileReader.close();
            }
        }catch(Exception e){
            System.out.println("Error Loading File");
        }

        
        while(true){
            System.out.println("------Student Manager------");
            System.out.println("1.Add Student");
            System.out.println("2.View Students");
            System.out.println("3.Delete Students");
            System.out.println("4.Search Students");
            System.out.println("5.Count Students");
            System.out.println("6.Exit");
            System.out.print("choose option:");
        

        int choice=sc.nextInt();
        sc.nextLine();

        if(choice==1){
            System.out.println("Enter Student ID:");
            int id=sc.nextInt();
            sc.nextLine();
            boolean exists=false;
            for(Student s:Students){
                if(s.id==id){
                    exists=true;
                    break;
                }
            }
            if(exists){
                System.out.println("already exists");
            }
            else{
                System.out.println("Enter Student Name:");
            String name=sc.nextLine();
            
            Students.add(new Student(id,name));
            saveToFile(Students);
            
            System.out.println("Student added!!!");

            }
        }
        else if(choice==2){
            System.out.println("Student List:");
            for(Student s:Students){
                System.out.println("ID"+ s.id+"Name:"+s.name);
            }

        }
        else if(choice==3){
            System.out.println("Enter Student ID To Remove:");
            int id=sc.nextInt();
            
            boolean removed=false;
            for(int i=0;i<Students.size();i++){
                if(Students.get.id(i)==id){
                    removed=true;
                    saveToFile(Students);
                    break;
                }
            }
            if(removed){
                System.out.println("Removed Successfully");
            }else{
                System.out.println("Not Removed");
            }

        }
        else if(choice==4){
            System.out.println("Enter Student ID to search");
            int id=sc.nextInt;
            boolean found=false;
            for(Student s:Students){
                if(s.id==id){
                    found=true;
                    break;
                }
            }
            if(!found){
                System.out.println("Not Found");
            }   
        }
        else if(choice==5){
            System.out.println("Total Counted Students");
            System.out.println("Total =: " + Students.size());
        }
        else if(choice==6){
            System.out.println("Exiting.....");
            break;

        }
        else{
            System.out.println("Invalid Input");

        } 
    }
}
}
