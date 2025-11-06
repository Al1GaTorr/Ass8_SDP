package visitors;

import elements.*;
public class MaintenanceVisitor implements CarVisitor {
    @Override
    public void visit(Engine engine) {
        System.out.println("Checking engine...");
    }

    @Override
    public void visit(Wheel wheel) {
        System.out.println("Inspecting " + wheel.getPosition() + " wheel.");
    }

    @Override
    public void visit(Body body) {
        System.out.println("Examining car body...");
    }
}

