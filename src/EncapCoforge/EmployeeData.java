package EncapCoforge;

class EmpData {

    private int empId;
    private String name;
    private double balance;

    // Setter for name
    public void setName(String eName) {
        if (eName != null && !eName.isEmpty()) {
            name = eName;
        }
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for empId
    public void setEmpId(int id) {
        if (id > 0) {
            empId = id;
        }
    }

    // Getter for empId
    public int getEmpId() {
        return empId;
    }

    // Setter for balance
    public void setBalance(double amount) {
        if (amount >= 0) {
            balance = amount;
        }
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }
}

public class EmployeeData {

    public static void main(String[] args) {

        EmpData emp = new EmpData();

        emp.setEmpId(101);
        emp.setName("Ali");
        emp.setBalance(5000.75);

        System.out.println("Employee ID: " + emp.getEmpId());
        System.out.println("Employee Name: " + emp.getName());
        System.out.println("Employee Balance: " + emp.getBalance());
    }
}