import java.io.IO;

public class CS206Intro {
    public void eightIsGreat(int shion){
        if (shion == 8) {
            IO.println("Shion is great!");
        }else {
            IO.println("Shion says: "+shion);
        }
    }

    public String eightIsGreat2(int shion){
        if (shion == 8) {
            return "Shion is great!";
        }else {
            return "Shion says: " + shion;
        }
    }
    public CS206Intro(){
        var x = 10;
        var y = "Go seasiders!";
        var z = 3.14;
        var name = IO.readln("What is your name? ");
        IO.println("Nice to meet you, "+name+"!");
        for (int i =1; i<= x; i++) {
            eightIsGreat(i);
        }
    }
    public static void main(String[] args) {
        new CS206Intro();   
    }
}
