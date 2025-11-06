package visitors;
import elements.*;
public class RepairCostVisitor implements CarVisitor {
    private double totalCost = 0;

    @Override
    public void visit(Engine engine) {
        totalCost += 500;
    }

    @Override
    public void visit(Wheel wheel) {
        totalCost += 100;
    }

    @Override
    public void visit(Body body) {
        totalCost += 300;
    }

    public double getTotalCost() {
        return totalCost;
    }
}