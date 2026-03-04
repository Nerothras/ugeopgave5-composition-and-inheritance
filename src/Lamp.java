public class Lamp {

    private int watt;

    private boolean isOn;


    Lamp(int watt, boolean isOn) {

        this.watt = watt;
        this.isOn = isOn;
    }

    int getWatt(){
        return this.watt;
    }



    void turnOn() {
    isOn = true;


    }


    void turnOff(){

    isOn = false;
    }

    @Override
    public String toString() {
        return "Lamp watt: " + watt + ", On: " + isOn;


    }




}