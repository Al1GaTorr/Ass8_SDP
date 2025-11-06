package visitors;

import elements.*;

public interface CarVisitor {
    void visit(Engine engine);
    void visit(Wheel wheel);
    void visit(Body body);
}
