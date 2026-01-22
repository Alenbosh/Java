public class Room {
    int length;
    int breadth;

    Room() {
        length = 10;
        breadth = 20;
    }

    int RoomArea() {
        return length * breadth;
    }

    public static void main(String[] args) {
        Room r = new Room();
        System.out.println("The area of room is:" + r.RoomArea());
    }
}
