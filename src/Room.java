import java.util.ArrayList;

public class Room {

    private String name;
    private ArrayList<Lamp> lamps;
    private ArrayList<Window> windows;

    Room(String name) {
        this.name = name;
        this.lamps = new ArrayList<>();
        this.windows = new ArrayList<>();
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
            total += lamp.getWatt();

        }
        return total;
    }

    int getTotalWindowArea(){

        int total = 0;
        for (Window window : windows) { total += window.getAreaCm2();
        }
        return total;

    }


    public void printRoom(){

            System.out.println(name + " (" + lamps.size() + " lamper, " + windows.size() + " vinduer)");

            System.out.print("  Lamper: ");
            for(int i=0; i<lamps.size(); i++){
                System.out.print(lamps.get(i));
                if(i<lamps.size()-1) System.out.print(", ");
            }
            System.out.println(" (total: " + getTotalWatt() + "W)");

            System.out.print("  Vinduer: ");
            for(int i=0; i<windows.size(); i++){
                System.out.print(windows.get(i));
                if(i<windows.size()-1) System.out.print(", ");
            }
            System.out.println("\n");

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