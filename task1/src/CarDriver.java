public class CarDriver {
    public static void main(String[] args) {
        Car2 normalCar = new Car2("Sedan");
        SportsCar sportsCar = new SportsCar("Ferrari");

        normalCar.fillTank();
        sportsCar.fillTank();

        System.out.println("== Normal Car ==");
        normalCar.accelerate();
        System.out.println(normalCar.getTypeName() + " speed: " + normalCar.getSpeed()
                + ", fuel: " + normalCar.getGasolineLevel());

        System.out.println("== Sports Car ==");
        sportsCar.accelerate();
        System.out.println(sportsCar.getTypeName() + " speed: " + sportsCar.getSpeed()
                + ", fuel: " + sportsCar.getGasolineLevel());
    }
}
