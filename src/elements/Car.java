package elements;

import visitors.CarVisitor;

public class Car implements CarElement {
    private final CarElement[] elements;

    public Car() {
        elements = new CarElement[]{
                new Engine(),
                new Body(),
                new Wheel("front left"),
                new Wheel("front right"),
                new Wheel("rear left"),
                new Wheel("rear right")
        };
    }

    @Override
    public void accept(CarVisitor visitor) {
        for (CarElement e : elements)
            e.accept(visitor);
    }
}

