public class Bus extends Car2 {
    private int passengerCount;
    private int capacity;

    public Bus(String typeName, int capacity) {
        super(typeName);
        this.capacity = capacity;
        this.passengerCount = 0;
    }

    // Passenger enters the bus
    public boolean passengerEnter() {
        if (passengerCount < capacity) {
            passengerCount++;
            System.out.println("One passenger entered. Current passengers: " + passengerCount);
            return true;
        } else {
            System.out.println("Bus is full! Capacity: " + capacity);
            return false;
        }
    }

    // Passenger exits the bus
    public boolean passengerExit() {
        if (passengerCount > 0) {
            passengerCount--;
            System.out.println("One passenger exited. Current passengers: " + passengerCount);
            return true;
        } else {
            System.out.println("No passengers to exit.");
            return false;
        }
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public void accelerate() {
        if (getGasolineLevel() > 0) {
            setSpeed(getSpeed() + 5); // buses accelerate slower
            consumeGasoline(1 + (passengerCount * 0.05)); // more passengers => more fuel used
        } else {
            setSpeed(0);
        }
    }

    @Override
    public void decelerate(int amount) {
        if (getGasolineLevel() > 0) {
            if (amount > 0) {
                setSpeed(Math.max(0, getSpeed() - amount));
                consumeGasoline(0.5); // small fuel use for braking system
            }
        } else {
            setSpeed(0);
        }
    }
}
