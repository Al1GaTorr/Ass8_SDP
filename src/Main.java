import elements.Car;
import visitors.*;

public class Main {
    public static void main(String[] args) {
        Car car = new Car();

        System.out.println("=== Maintenance ===");
        car.accept(new MaintenanceVisitor());

        System.out.println("\n=== Repair Cost ===");
        RepairCostVisitor costVisitor = new RepairCostVisitor();
        car.accept(costVisitor);
        System.out.println("Total cost: $" + costVisitor.getTotalCost());
    }
}
