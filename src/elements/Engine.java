package elements;

import visitors.CarVisitor;

public class Engine implements CarElement{
    @Override
    public void accept(CarVisitor visitor) {
        visitor.visit(this);
    }
}
