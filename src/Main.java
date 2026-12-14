import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        Garage garage = new Garage();

        Car car1 = new Car(
                "000000", "Toyota A", 2018, 80000, true
        );

        Car car2 = new Car(
                "000001", "Kia A", 2019, 120000, false
        );

        Car car3 = new Car(
                "000002", "Lada A", 2020, 42000, true
        );

        Car car4 = new Car(
                "000004", "Hyundai A", 2011, 65000, true
        );

        Car car5 = new Car(
                "000005", "Kia A", 2022, 18000, false
        );

        Car car6 = new Car(
                "000006", "Skoda A", 2023, 23000, true
        );


        garage.add(car1);
        garage.add(car2);
        garage.add(car3);
        garage.add(car4);
        garage.add(car5);
        garage.add(car6);

        // Ошибка 1 некорректные данные конструктора
        try {
            Car invalidCar = new Car(
                    "", "Toyota null", 2020, 10000, true
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка конструктора: " + e.getMessage());
        }

        // Ошибка 2 добавление дубликата

        try {
            garage.add(car1);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка добавления: " + e.getMessage());
        }

        // Поиск

        System.out.println("\nПоиск автомобиля:");
        System.out.println(garage.findByPlate("000000"));
        System.out.println(garage.findByPlate("999999"));

        System.out.println("\nВсе автомобили:");
        List<Car> allCars = garage.getAll();

        allCars.forEach(System.out::println);

        allCars.clear();

        System.out.println(
                "Количество автомобилей после очистки копии: "
                        + garage.getAll().size()
        );


        System.out.println("\nСвободные автомобили новее 2020 года:");

        List<String> available = garage.availablePlatesNewerThan(2020);

        available.forEach(System.out::println);


        System.out.println("\nГруппировка автомобилей по модели:");

        Map<String, List<Car>> grouped = garage.groupByModel();

        grouped.forEach((model, cars) -> {
            System.out.println(model + ":");
            cars.forEach(System.out::println);
        });


        System.out.println("\nУдаление автомобиля 000000:");

        System.out.println(garage.remove("000000"));

        // повторка

        System.out.println(garage.remove("000000"));
    }
}