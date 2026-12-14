public final class Car {
    private final String plate;
    private final String model;
    private final int year;
    private final int mileageKm;
    private final boolean available;

    public Car(String plate, String model, int year,
               int mileageKm, boolean available) {

        if (plate == null || plate.isBlank()) {
            throw new IllegalArgumentException(
                    "Государственный номер не может быть пустым"
            );
        }

        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException(
                    "Модель автомобиля не может быть пустой"
            );
        }

        if (year < 1990 || year > 2026) {
            throw new IllegalArgumentException(
                    "Год выпуска должен быть от 1990 до 2026"
            );
        }

        if (mileageKm < 0) {
            throw new IllegalArgumentException(
                    "Пробег не может быть отрицательным"
            );
        }

        this.plate = plate;
        this.model = model;
        this.year = year;
        this.mileageKm = mileageKm;
        this.available = available;
    }


    public String getPlate() {
        return plate;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public int getMileageKm() {
        return mileageKm;
    }

    public boolean isAvailable() {
        return available;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof Car)) return false;

        Car other = (Car) obj;

        return plate.equals(other.plate);
    }

    @Override
    public int hashCode() {
        return plate.hashCode();
    }

    @Override
    public String toString() {
        return "Car{" +
                "plate='" + plate + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", mileageKm=" + mileageKm +
                ", available=" + available +
                '}';
    }
}