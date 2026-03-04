import java.util.ArrayList;

public class Room {

    private String name;
    private ArrayList<Lamp> lamps;
    private ArrayList<Window> windows;

    Room(String name) {
        this.name = name;
    }

    public void addLamp(Lamp lamp){
        lamps.add(lamp);
    }

    public void addWindow(Window window){
        windows.add(window);
    }

    int getLampCount(){
        return lamps.size();






    }
    int getTotalWindowCount(){
        return windows.size();


    }

    int getTotalWatt(){
        int total = 0;
        for(Lamp lamp : lamps){
            (total += lamp.getWatt())

        }
        return total;
    }

    int getTotalWindowArea(){

        int total = 0;
        for (Window window : windows) { total += window.getAreaCm2();
        }
        return total;

    }


    void printRoom(){
        System.out.println(name + " (" + lamps.size() + " /n lamper, " + windows.size() + "/n vinduer)");


    }




}













//Felter: name (String), lamps (ArrayList<Lamp>), windows (ArrayList<Window>)
//Konstruktør: tager name
//Metoder:
//void addLamp(Lamp lamp)
//void addWindow(Window window)
//int getLampCount()
//int getTotalWatt() — sum af alle lampernes watt
//int getTotalWindowArea() — sum af alle vinduers areal
//void printRoom()