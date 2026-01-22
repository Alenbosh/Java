// WAP IN JAVA to find the volume of the room using inheritance.

// import java.util.Scanner;

class Room {
    int length;
    int breadth;

    Room(int r, int y) {
        length = r;
        breadth = y;
    }
}

class Bedroom extends Room {
    int height;

    Bedroom(int x, int y, int z) {
        super(x, y);
        height = z;
    }

    int volume() {
        return height * breadth * height;
    }
}

class RoomInheritance {
    public static void main(String[] args) {
        Bedroom r1 = new Bedroom(5, 8, 7);
        int volume = r1.volume();
        System.out.println("Volume of the room:" + volume);
    }
}
