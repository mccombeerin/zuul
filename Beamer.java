/**
 * Class of Beamer items. When beamer is charged it memorizes current room, and when 
 * beamer is fired will transport player to memorized room.
 *
 * @author Erin Mccombe
 * @version March 20, 2026
 */
public class Beamer extends Item
{
    // field to hold room
    private Room chargedRoom;

    /**
     * Constructor for a beamer item. Initializes charged room as null.
     */
    public Beamer()
    {
        super("room memorizing beamer", 10, "beamer");
        chargedRoom = null;
    }

    /**
     * Memorizes the current room to be held in the beamer.
     * 
     * @param rooom The room to be charge in the beamer
     */
    public void charge(Room room)
    {
        chargedRoom = room;
    }
    
    /**
     * Returns if the beamer is charged or not.
     * 
     * @return true if beamer is charged, false otherwise
     */
    public boolean isCharged()
    {
        if(chargedRoom == null)
        {
            return false;
        }
        
        return true;
    }
    
    /**
     * Fires the beamer to move rooms and resets the beamer to null.
     * 
     * @return the room that was memorized in the beamer
     */
    public Room fire()
    {
        Room toFire = chargedRoom;
        chargedRoom = null;
        return toFire;
    }
}