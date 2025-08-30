public class BusDriver {
    public static void main(String[] args) {
        Bus cityBus = new Bus("City Bus", 50);

        cityBus.fillTank();

        for (int i = 0; i < 3; i++) {
            cityBus.passengerEnter();
        }
        cityBus.accelerate();
        cityBus.accelerate();

        System.out.println("Bus speed: " + cityBus.getSpeed());
        System.out.println("Fuel left: " + cityBus.getGasolineLevel());

        cityBus.passengerExit();

        cityBus.decelerate(10);
        System.out.println("Bus speed after braking: " + cityBus.getSpeed());
        System.out.println("Fuel left: " + cityBus.getGasolineLevel());
    }
}
