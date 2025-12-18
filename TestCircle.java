public class TestCircle {
    public static void main(String[] args) {
        AccessModifier c1 = new AccessModifier();
        System.out.println("Radius: " + c1.getRadius());
        System.out.println("Area: " + c1.getArea());

        AccessModifier c2 = new AccessModifier(2.5);
        System.out.println("Radius: " + c2.getRadius());
        System.out.println("Area: " + c2.getArea());
    }
}
