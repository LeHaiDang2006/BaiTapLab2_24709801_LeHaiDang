/**
* @description: This class represents a Rectangle with length and width,
* and provides methods to calculate perimeter and area.
* @author: Le Hai Dang
* @version: 2.1
* @created: 27-Aug-2025 10:30:00 AM
*/
package iuh.fit.se;

public class Rectangle {
    private double dai;
    private double rong;

  public Rectangle() {
      this.dai = 1;
      this.rong = 1;

  }
   public Rectangle(double dai, double rong) {
      if (dai < 0 || rong < 0) {
      throw new IllegalArgumentException("Chieu dai vao chieu rong phai lon hon 0");
   }
      this.dai = dai;
      this.rong = rong;
}

   public double getDai() {
       return dai;
  }

   public double getRong() {
     return rong;
  }

   public void setDai(double newVal) {
      if (newVal < 0) {
         throw new IllegalArgumentException("Chieu dai phai lon hon 0");
    }
this.dai = newVal;
}

public void setRong(double newVal) {
if (newVal < 0) {
throw new IllegalArgumentException("Chieu rong phai lon hon 0");
}
this.rong = newVal;
}

public double getArea() {
return dai * rong;
}

public double getPerimeter() {
return 2 * (dai + rong);
}

@Override
public String toString() {
return "Rectangle [Chieu dai=" + dai + ", Chieu rong=" + rong
+ ", Chu vi=" + getPerimeter()
+ ", Dien tich=" + getArea() + "]";
}
}