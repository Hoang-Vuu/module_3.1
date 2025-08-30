public class Car2 {
    private double speed;
    private double gasolineLevel;
    private String typeName;

    private boolean cruiseOn;
    private double targetSpeed;
    private static final double MIN_CRUISE_SPEED = 30;
    private static final double MAX_CRUISE_SPEED = 120;

    public Car2(String typeName) {
        speed = 0;
        gasolineLevel = 0;
        cruiseOn = false;
        targetSpeed = 0;
        this.typeName = typeName;
    }

    public void accelerate() {
        if (gasolineLevel > 0)
            speed += 10;
        else
            speed = 0;
    }

    public void decelerate(int amount) {
        if (gasolineLevel > 0) {
            if (amount > 0)
                speed = Math.max(0, speed - amount);
        } else {
            speed = 0;
        }
    }
    protected void setSpeed(double newSpeed) {
        this.speed = Math.max(0, newSpeed);
    }

    protected void consumeGasoline(double amount) {
        gasolineLevel = Math.max(0, gasolineLevel - amount);
    }


    public double getSpeed() {
        return speed;
    }

    public String getTypeName() {
        return typeName;
    }

    public void fillTank() {
        gasolineLevel = 100;
    }

    public double getGasolineLevel() {
        return gasolineLevel;
    }


    public boolean setCruiseSpeed(double target) {
        if (target < MIN_CRUISE_SPEED || target > MAX_CRUISE_SPEED) {
            return false; // out of range
        }
        targetSpeed = target;
        return true;
    }

    public boolean turnCruiseOn() {
        if (gasolineLevel <= 0 || targetSpeed < MIN_CRUISE_SPEED || targetSpeed > MAX_CRUISE_SPEED) {
            cruiseOn = false;
            return false; // not possible
        }
        cruiseOn = true;
        if (speed < targetSpeed) {
            while (speed < targetSpeed && gasolineLevel > 0) {
                accelerate();
                gasolineLevel -= 1; // consume some fuel
            }
        } else if (speed > targetSpeed) {
            while (speed > targetSpeed && gasolineLevel > 0) {
                decelerate(5);
                gasolineLevel -= 0.5;
            }
        }
        if (speed != targetSpeed) { // couldn’t reach target
            cruiseOn = false;
            return false;
        }
        return true;
    }

    public void turnCruiseOff() {
        cruiseOn = false;
    }

    public boolean isCruiseOn() {
        return cruiseOn;
    }

    public double getCruiseSpeed() {
        return targetSpeed;
    }
}
