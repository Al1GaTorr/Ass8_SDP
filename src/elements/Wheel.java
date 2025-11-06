package elements;

import visitors.CarVisitor;

public class Wheel implements CarElement {
    private final String position;

    public Wheel(String position) {
        this.position = position;
    }

    public String getPosition() {
        return position;
    }

    @Override
    public void accept(CarVisitor visitor) {
        visitor.visit(this);
    }
}
