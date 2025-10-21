package ua.opnu.list;

interface GPS {
    double[] getCoordinates();
}

interface Cellular {
    void makeCall();
    void receiveCall();
}

public class Smartphone implements GPS, Cellular {
    private double latitude;
    private double longitude;

    public Smartphone(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    @Override
    public double[] getCoordinates() {
        return new double[]{latitude, longitude};
    }

    @Override
    public void makeCall() {
        System.out.println("Making a call...");
    }

    @Override
    public void receiveCall() {
        System.out.println("Receiving a call...");
    }

    public void printLocation() {
        System.out.println("Current location: (" + latitude + ", " + longitude + ")");
    }

    public static class Main {
        public static void main(String[] args) {
            Smartphone phone = new Smartphone(46.4825, 30.7233); // координати Одеси

            phone.printLocation();
            phone.makeCall();
            phone.receiveCall();

            double[] coords = phone.getCoordinates();
            System.out.println("Coordinates: Latitude = " + coords[0] + ", Longitude = " + coords[1]);
        }
    }
}

