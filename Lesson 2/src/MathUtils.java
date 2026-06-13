public class MathUtils {
    static final double PI = 3.14159;
    static int counter = 0;

    public static double circleArea(double radius) {
        counter++;
        return PI * radius * radius;
    }
    //static - принадлежат классу, а не объекту, могут быть вызваны без создания экземпляра класса
    //static методы можно вызывать только в static методах
}
