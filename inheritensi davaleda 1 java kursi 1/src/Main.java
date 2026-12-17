public class Main {
    public static void main(String[] args) {
        Person person = new Person("გიორგი", "კაპანაძე", 28);
        Employee employee = new Employee("მარიამ", "ლომიძე", 25, "EMP-201");
        Manager manager = new Manager("ნინო", "ბერიძე", 34, "EMP-102", "MGR-09");

        System.out.println("ადამიანი " + person.getFirstName() + " " + person.getLastName() + ", ასაკი " + person.getAge());
        System.out.println("თანამშრომელი " + employee.getFirstName() + " " + employee.getLastName() + ", ID " + employee.getEmployeeId());
        System.out.println("მენეჯერი " + manager.getFirstName() + " " + manager.getLastName()
                + ", თანამშრომლის ID " + manager.getEmployeeId()
                + ", მენეჯერის ID " + manager.getManagerId());

        Circle circle = new Circle(5.0);
        Rectangle rectangle = new Rectangle(6.0, 8.0);
        Triangle triangle = new Triangle(3.0, 4.0, 5.0);

        System.out.println("წრე  ფართობი: " + circle.getArea() + ", პერიმეტრი " + circle.getPerimeter());
        System.out.println("მართკუთხედი ფართობი: " + rectangle.getArea()
                + ", პერიმეტრი: " + rectangle.getPerimeter()
                + ", დიაგონალი: " + rectangle.getDiagonal());
        System.out.println("სამკუთხედი  ფართობი " + triangle.getArea() + ", პერიმეტრი " + triangle.getPerimeter());

        Product[] inventory = {
                new Milk(4.50, "2026-12-24", 1.0),
                new Milk(8.20, "2026-12-25", 2.0),
                new Cake(18.00, "2026-12-21", 0.75),
                new Sandwich(7.50, "2026-12-18", 20.0)
        };

        Store store = new Store(inventory);
        System.out.println("მაღაზიაში პროდუქტების რაოდენობა: " + store.getProducts().length);
    }
}