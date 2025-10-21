package ua.opnu.list;

import java.util.Arrays;

public class Car implements Comparable {
    private int price;
    private int year;
    private int horsePower;

    public Car(int price, int year, int horsePower) {
        this.price = price;
        this.year = year;
        this.horsePower = horsePower;
    }

    public int getPrice() {
        return price;
    }

    public int getYear() {
        return year;
    }

    public int getHorsePower() {
        return horsePower;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setHorsePower(int horsePower) {
        this.horsePower = horsePower;
    }

    @Override
    public int compareTo(Object o) {
        Car other = (Car) o;

        if (this.price != other.price) {
            return other.price - this.price;
        }

        if (this.year != other.year) {
            return other.year - this.year;
        }

        return this.horsePower - other.horsePower;
    }


    @Override
    public String toString() {
        return "Car: price=" + price + ", year=" + year + ", horsePower=" + horsePower + ".";
    }
}

public class Main {
    public static void main(String[] args) {
        Car[] cars = {
                new Car(20000, 2020, 150),
                new Car(18000, 2021, 140),
                new Car(20000, 2020, 160),
                new Car(18000, 2021, 130)
        };

        Arrays.sort(cars);

        for (Car car : cars) {
            System.out.println(car);
        }
    }
}
