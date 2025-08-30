public class SportsCar extends Car2 {

    public SportsCar(String typeName) {
        super(typeName);
    }

    @Override
    public void accelerate() {
        if (getGasolineLevel() > 0) {
            setSpeed(getSpeed() + 20);   // faster acceleration
            consumeGasoline(2);          // higher fuel consumption
        } else {
            setSpeed(0);
        }
    }

    @Override
    public void decelerate(int amount) {
        if (getGasolineLevel() > 0 && amount > 0) {
            setSpeed(Math.max(0, getSpeed() - (amount * 2))); // stronger brakes
            consumeGasoline(1);                               // still consumes fuel
        } else {
            setSpeed(0);
        }
    }
}
