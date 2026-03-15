package Task3;

import java.util.Random;

public class main {
	public static class RoomAlreadyReserved extends Exception {
	    public RoomAlreadyReserved() {
	        super("Комната уже зарезервированна");
	    }
	}
	public abstract class Room
	{
		
		int number;
		int max_people;
		int night_price;
		boolean reserved;
		
		public Room(int number, int night_price) {
			Random random = new Random();
			this.number = number;
			this.max_people = 1 + random.nextInt(4);
		    this.night_price = night_price;
		    this.reserved = false;
		}
		public int number() 
		{
			return this.number;
		}
		public boolean reserved() 
		{
			return this.reserved;
		}
		public void setReserved(boolean reserved) 
		{
			this.reserved = reserved;
		}
		
	}
	
	public interface RoomService<T extends Room> {
	    
	    void clean(T room);
	    
	    void reserve(T room) throws RoomAlreadyReserved;
	    
	    void free(T room);
	}
	
	public class HotelRoomService implements RoomService<Room> {
	    
	    @Override
	    public void clean(Room room) {
	        System.out.println("Комната " + room.number() + " убрана");
	    }
	    
	    @Override
	    public void reserve(Room room) throws RoomAlreadyReserved{
	        if (!room.reserved()) {
	            room.setReserved(true);
	        } else {
	        	throw new RoomAlreadyReserved();
	        }
	    }
	    

	    
	    @Override
	    public void free(Room room) {
	        room.setReserved(false);
	    }
	}
	
	public static void main(String[] args) throws RoomAlreadyReserved
	{
        main.HotelRoomService service = new main().new HotelRoomService();
        main.EconomyRoom economyRoom = new main().new EconomyRoom(102, 500);
        main.StandartRoom standartRoom = new main().new StandartRoom(201, 1500);
        main.LuxRoom luxRoom = new main().new LuxRoom(301, 3000);
        main.UltraLuxRoom ultraLuxRoom = new main().new UltraLuxRoom(401, 5000);
        System.out.println("EconomyRoom: " + economyRoom.number());
        System.out.println("StandartRoom: " + standartRoom.number());
        System.out.println("LuxRoom: " + luxRoom.number());
        System.out.println("UltraLuxRoom: " + ultraLuxRoom.number());
        service.clean(ultraLuxRoom);
        System.out.println("До резервирования " + luxRoom.reserved());
        service.reserve(luxRoom);
        System.out.println("После резервирования " + luxRoom.reserved());
        service.free(luxRoom);
        System.out.println("После освобождения " + luxRoom.reserved());
        try {
        service.reserve(standartRoom);
        service.reserve(standartRoom);
        }catch (main.RoomAlreadyReserved e)
        {
        	System.out.println(e);
        }

	}
	
	public class EconomyRoom extends Room
	{
		public EconomyRoom(int number, int night_price) {
			super(number, night_price);
		}
	}
	public abstract class ProRoom extends Room
	{
		public ProRoom(int number, int night_price) {
			super(number, night_price);
		}
	}
	public class StandartRoom extends ProRoom
	{
		public StandartRoom(int number, int night_price) {
			super(number, night_price);
		}
	}
	public class LuxRoom extends ProRoom
	{
		public LuxRoom(int number, int night_price) {
			super(number, night_price);
		}
	}
	public class UltraLuxRoom extends LuxRoom
	{
		public UltraLuxRoom(int number, int night_price) {
			super(number, night_price);
		}
	}


}
