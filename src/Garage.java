import java.util.*;
import java.util.stream.Collectors;

public class Garage {
    private final Map<String, Car> cars = new HashMap<>();

    public void add(Car car) {
        if (car == null) {
            throw new IllegalArgumentException(
                    "Автомобиль не может быть null"
            );
        }

        String plate = car.getPlate();

        if (cars.containsKey(plate)) {
            throw new IllegalArgumentException(
                    "Автомобиль с номером " + plate + " уже существует"
            );
        }

        cars.put(plate, car);
    }

    public Optional<Car> findByPlate(String plate) {
        return Optional.ofNullable(cars.get(plate));
    }

    public boolean remove(String plate) {
        return cars.remove(plate) != null;
    }

    public List<Car> getAll() {
        return new ArrayList<>(cars.values());
    }

    public List<String> availablePlatesNewerThan(int year) {
        return cars.values().stream()
                .filter(Car::isAvailable)
                .filter(car -> car.getYear() > year)
                .sorted(Comparator.comparingInt(Car::getMileageKm))
                .map(Car::getPlate)
                .collect(Collectors.toList());
    }

    public Map<String, List<Car>> groupByModel() {
        return cars.values().stream()
                .collect(Collectors.groupingBy(Car::getModel));
    }
}