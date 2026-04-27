import java.util.Random;
import java.util.ArrayList;
/**
 * Transporter room class is a new room that will trasport players to a random location
 * when they exit.
 *
 * @author Erin Mccombe 
 * @version March 20 2026
 */
public class TransporterRoom extends Room
{
    private Random rand;
    /**
     * Constructor for objects of class TransporterRoom
     * 
     * @param description The string description of the transporter room
     */
    public TransporterRoom(String description)
    {
        super(description);
        rand = new Random();
    }

    /** 
     * Returns a random room, independent of the direction parameter. 
     * 
     * @param direction Ignored. 
     * @return A randomly selected room. 
     */ 
    public Room getExit(String direction) 
    { 
        return findRandomRoom(); 
    } 
 
    /** 
     * Choose a random room. 
     * 
     * @return The room we end up in upon leaving this one. 
     */ 
    private Room findRandomRoom() 
    { 
        {
            // get all rooms in game
            ArrayList<Room> rooms = Room.getAllRooms();
            if(rooms.size() == 0) {
                return null;
            }
            
            // pick a random room and repick if its null or the current room
            Room random = rooms.get(rand.nextInt(rooms.size()));
            while(random == this && rooms.size() > 1) {
                random = rooms.get(rand.nextInt(rooms.size()));
            }
            return random;
        }
    } 
}