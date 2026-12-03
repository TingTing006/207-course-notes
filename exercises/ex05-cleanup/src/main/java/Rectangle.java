/**
* Represents a rectangle with a width and height.
*/
public class Rectangle {
  private double width;
  private double height;

  /**
  * Creates a rectangle with the specified dimensions.
  *
  * @param w the initial width
  * @param h the initial height
  */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
  * Returns the area of this rectangle.
  *
  * @return the width multiplied by the height
  */
  public double area() {
    return width * height;
  }

  /**
  * Scales the width and height by the given factor.
  *
  * @param factor the multiplier for both dimensions
  */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
  * Determines whether this rectangle has a larger area than another rectangle.
  *
  * @param other the rectangle to compare with
  * @return true if this rectangle has a larger area, otherwise false
  */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}