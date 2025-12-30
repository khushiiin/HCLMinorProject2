import java.util.*;
import java.io.*;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary){
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String toString(){
        return id + "," + name + "," + department + "," + salary;
    }
}

public class EmployeeManagementSystem {
    
    static ArrayList<Employee> list = new ArrayList<>();
    static final String FILE = "employees.txt";

    static void loadFromFile() {
        try(BufferedReader br = new BufferedReader(new FileReader(FILE))){
            String line;
            while((line = br.readLine()) != null){
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String dept = data[2];
                double sal = Double.parseDouble(data[3]);
                list.add(new Employee(id, name, dept, sal));
            }
        } catch(Exception e){ }
    }

    static void saveToFile() {
        try(PrintWriter pw = new PrintWriter(new FileWriter(FILE))){
            for(Employee e : list){
                pw.println(e);
            }
        } catch(Exception e){
            System.out.println("❌ Error writing file");
        }
    }

    static boolean uniqueID(int id){
        for(Employee e : list){
            if(e.id == id) return false;
        }
        return true;
    }

    static void addEmployee(Scanner sc){
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if(!uniqueID(id)){
            System.out.println("❌ ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        if(dept.trim().isEmpty()){
            System.out.println("❌ Department cannot be empty!");
            return;
        }

        System.out.print("Enter Salary: ");
        double sal = sc.nextDouble();
        if(sal <= 0){
            System.out.println("❌ Salary must be positive!");
            return;
        }

        list.add(new Employee(id, name, dept, sal));
        saveToFile();
        System.out.println("✔ Employee Added");
    }

    static void display(){
        if(list.isEmpty()){
            System.out.println("❌ No Employees Found");
        }
        for(Employee e : list){
            System.out.println(e.id + " | " + e.name + " | " + e.department + " | " + e.salary);
        }
    }

    static Employee search(int id){
        for(Employee e : list){
            if(e.id == id) return e;
        }
        return null;
    }

    static void update(Scanner sc){
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        Employee e = search(id);

        if(e == null){
            System.out.println("❌ Not Found");
            return;
        }

        System.out.print("Enter New Salary: ");
        double s = sc.nextDouble();
        if(s <= 0){
            System.out.println("❌ Invalid Salary");
            return;
        }

        e.salary = s;
        saveToFile();
        System.out.println("✔ Salary Updated");
    }

    static void delete(Scanner sc){
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        Employee e = search(id);

        if(e == null){
            System.out.println("❌ Not Found");
            return;
        }

        list.remove(e);
        saveToFile();
        System.out.println("✔ Employee Deleted");
    }

  
    static void sortEmployees(){
        list.sort(Comparator.comparingDouble(emp -> emp.salary));
        display();
    }

 
    static void showDepartments(){
        HashSet<String> dept = new HashSet<>();
        for(Employee e : list) dept.add(e.department);
        System.out.println("Departments: " + dept);
    }

   
    static boolean login(Scanner sc){
        System.out.print("Username: ");
        String u = sc.next();
        System.out.print("Password: ");
        String p = sc.next();
        return u.equals("admin") && p.equals("1234");
    }

   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        loadFromFile();

        System.out.println("===== LOGIN =====");
        if(!login(sc)){
            System.out.println("❌ Invalid Login");
            return;
        }

        int ch;
        do{
            System.out.println("\n=== EMPLOYEE MENU ===");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All");
            System.out.println("3. Search by ID");
            System.out.println("4. Update Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Display Sorted (by Salary)");
            System.out.println("7. Display Departments");
            System.out.println("8. Exit");
            System.out.print("Choose: ");
            ch = sc.nextInt();

            switch(ch){
                case 1: addEmployee(sc); break;
                case 2: display(); break;
                case 3:
                    System.out.print("Enter ID: ");
                    Employee e = search(sc.nextInt());
                    System.out.println(e == null ? "❌ Not Found" : "✔ " + e.name + " | " + e.department + " | " + e.salary);
                    break;
                case 4: update(sc); break;
                case 5: delete(sc); break;
                case 6: sortEmployees(); break;
                case 7: showDepartments(); break;
                case 8: System.out.println("💡 Thank You!"); break;
                default: System.out.println("❌ Invalid Choice");
            }
        } while(ch != 8);
    }
}
