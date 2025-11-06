package elements;

import visitors.CarVisitor;

public interface CarElement {
    void accept(CarVisitor visitor);
}
