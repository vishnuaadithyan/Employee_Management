import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;


class Employee{
    private int id;
    private String name;
    private String department;
    private double salary;
    private String email;
    private static int count = 1; 

    Employee(String name,String department,double salary,String email){
        this.id = count++;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.email = email;
    }

    Employee(int id,String name,String department,double salary,String email){
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.email = email;

        if(id >= count){
            count = id +1;
        }
    }

    @Override
    public String toString(){
        return "Employee ID :" + id +
            "\nName :" + name +
            "\nDepartment :" + department +
            "\nSalary : " + salary +
            "\nEmail :" + email;
    }
    public int getID(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getDepartment(){
        return department;
    }
    public double getSalary(){
        return salary;
    }
    public String getEmail(){
        return email;
    }

    /*public void setID(int id){
        this.id = id;
    }*/
    public void setName(String name){
        this.name = name;
    }
    public void setDepartment(String department){
        this.department = department;
    }
    public void setSalary(double salary){
        this.salary = salary;
    }
    public void setEmail(String email){
        this.email = email;
    }
}

class Operation{

    static void saveEmp(ArrayList<Employee> emply){
        try{
            FileWriter fl = new FileWriter("Emp.txt");
            for(Employee n : emply){
                fl.write(n.getID()+","+
                n.getName()+","+
                n.getDepartment()+","+
                n.getSalary()+","+
                n.getEmail()+"\n" 
            );
            fl.close();
            }
        }
        catch(Exception e){
            System.out.println("File Error");
            e.printStackTrace();
        }
        
    }

    static void readEmp(ArrayList<Employee> emply){
        try{
            BufferedReader br = new BufferedReader(new FileReader("Emp.txt"));
            String line;
            while((line = br.readLine()) !=null){
                String[] part = line.split(","); 
                int id = Integer.parseInt(part[0]);
                String name = part[1];
                String dpt = part[2];
                double sal = Double.parseDouble(part[3]);
                String email = part[4];
                Employee em = new Employee(id,name, dpt, sal, email);
                emply.add(em);
                System.out.println(em);
            }
            br.close();
        }catch(Exception e){
            System.out.println("File Error");
            e.printStackTrace();
        }
    }


    static void addEmployee(ArrayList<Employee> emply,Scanner sc){
        System.out.println("Enter the Employee Name");
        String name = sc.nextLine();
        System.out.println("Enter the Department");
        String department = sc.nextLine();
        System.out.println("Enter the salary");
        double salary = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter the Email");
        String email = sc.nextLine();

        Employee e = new Employee(name, department, salary, email);
        emply.add(e);
    }

    static void updateEmply(ArrayList<Employee> emply, Scanner sc){
        boolean found = false;
        System.out.println("Enter the Employee ID");
        int id = sc.nextInt();
        sc.nextLine();
        for(Employee n : emply){
            if(n.getID()==id){
                found = true;
                System.out.println("Enter the Name");
                String newName = sc.nextLine();
                n.setName(newName);
                System.out.println("Enter the Department");
                String newDepart = sc.nextLine();
                n.setDepartment(newDepart);
                System.out.println("Enter the Salary");
                int newSal = sc.nextInt();
                sc.nextLine();
                n.setSalary(newSal);
                System.out.println("Enter the Email");
                String newEmail = sc.nextLine();
                n.setEmail(newEmail);
            }
        }
        if(!found){
            System.out.println("Invalid ID");
        }
    }

    static void displayEmployee(ArrayList<Employee> emply){
        for(Employee n : emply){
            System.out.println(n);
        }
    }

    static void serachEmp(ArrayList<Employee> emply,Scanner sc){
        boolean found = false;
        System.out.println("Enter the Emplyee ID");
        int id = sc.nextInt();
        for(Employee n: emply){

            if(n.getID() == id){
                found = true;
                System.out.println("ID Match");
                System.out.println(n);
                break;
            }
        }
        if(!found){
            System.out.println("ID MISMATCH");
        }
    } 

    static void deleteEmp(ArrayList<Employee> emply, Scanner sc){
        boolean found = false;
        System.out.println("Enter the ID");
        int id = sc.nextInt();
        for(int i=0; i < emply.size();i++){
            if(emply.get(i).getID()==id){
                emply.remove(i);
                found = true;
                System.out.println("Employee Deleted");
                break;
            }
        }
        if(!found){
            System.out.println("Emplyoee ID is not Found");
        }
    }
}

public class Emp{
    public static void main(String []args){

        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> emply = new ArrayList<Employee>();
        Operation.readEmp(emply);
        boolean runnning = true;

        

        while(runnning){
            
        System.out.println("===================Employee==================");
        System.out.println("1 Add Emply");
        System.out.println("2 Display Emply");
        System.out.println("3 Search Emply");
        System.out.println("4 Delete Emply");
        System.out.println("5 Update Emp");
        System.out.println("6 Exit");
        System.out.println("=============================================");
        int choice = sc.nextInt();
        sc.nextLine(); 
        
            switch(choice){
                case 1:
                    Operation.addEmployee(emply, sc);
                    Operation.saveEmp(emply);
                    break;
                case 2:
                    Operation.displayEmployee(emply);
                    break;
                case 3:
                    Operation.serachEmp(emply, sc);
                    break;
                case 4:
                    Operation.deleteEmp(emply, sc);
                    Operation.saveEmp(emply);
                    break;
                case 5:
                    Operation.updateEmply(emply, sc);
                    Operation.saveEmp(emply);
                    break;
                case 6:
                    runnning = false;
                    break;
                default:
                    System.out.println("Invalid Option");
            }
        }
        Operation.readEmp(emply);
        
    }
}