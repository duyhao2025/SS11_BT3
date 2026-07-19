package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Employee[] employees = {
                new FullTimeEmployee(1, "Nguyễn Văn A", 15000000),
                new PartTimeEmployee(2, "Trần Thị B", 80, 70000),
                new FullTimeEmployee(3, "Lê Văn C", 12000000),
                new PartTimeEmployee(4, "Phạm Thị D", 60, 60000)
        };

        for (Employee emp : employees) {

            emp.showInfo();
            System.out.println("Lương: " + emp.calculateSalary());

            if (emp instanceof BonusEligible) {
                BonusEligible bonus = (BonusEligible) emp;
                System.out.println("Thưởng: " + bonus.calculateBonus());
            } else {
                System.out.println("Không có thưởng");
            }

            System.out.println("---------------------------");
        }
    }
}
