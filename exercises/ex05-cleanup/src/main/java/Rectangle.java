/**
 * A rectangle with a width and a height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Create a rectangle with the given width and height.
   *
   * @param width  the width of the rectangle
   * @param height the height of the rectange
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return the width multiplied by height
   */
  public double area() {
    return width * height;
  }

  /**
   * scales the rectangle by multiplying its height and width by factor.
   *
   * @param factor the amount to scale
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether this rectangle has a larger area.
   *
   * @param other the rectangle to compare with
   * @return true iff this rectangle's area is greater
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
