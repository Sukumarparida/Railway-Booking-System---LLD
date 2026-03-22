import java.util.*;
public class TicketSystem {

    private final List<String> AvailableBerth = new ArrayList<>(Arrays.asList("L","M","U"));
    private final Queue<Passenger> RACQueue = new LinkedList<>();
    private  final Queue<Passenger> WaitingList = new LinkedList<>();

    private final List<Passenger> ConfirmedPassenger= new ArrayList<>();

    private int Ticketcounter = 1;

   public void BookTicket(String name , int age , String gender , String BerthPrefernce){
       String TicketId = "T" + Ticketcounter++;
       Passenger passenger;
       if(!AvailableBerth.isEmpty()){
           String AllocatedBerth = AllocatedBerth(age , gender , BerthPrefernce);
            passenger =new Passenger(name,age,gender,BerthPrefernce,AllocatedBerth,TicketId);
            ConfirmedPassenger.add(passenger);
            AvailableBerth.remove(AllocatedBerth);
            System.out.println("Ticket Booked" + passenger);
       } else if (RACQueue.size() < 1) {
           passenger =new Passenger(name,age,gender,BerthPrefernce, "RAC", TicketId);
           RACQueue.offer(passenger);
           System.out.println("Ticket in RAC" + passenger);

       } else if (WaitingList.size()<1) {
           passenger =new Passenger(name,age,gender,BerthPrefernce,"Waiting List",TicketId);
           WaitingList.offer(passenger);
           System.out.println("Ticked in waiting List" + passenger);

       }else{
           System.out.print("Ticket is Full");
       }
   }
   private String AllocatedBerth(int age , String gender , String prefernce){
       if(age > 60 || gender.equalsIgnoreCase("female") && prefernce.contains("L")){
           return "L";
       }
       if(AvailableBerth.contains(prefernce)){
           return prefernce;
       }
       return AvailableBerth.get(0);
   }
   public void cancleTicket(String TicketId){
       Optional<Passenger> passengerOpt = ConfirmedPassenger.stream()
               .filter(p -> p.TickedId.equals(TicketId))
               .findFirst();
       if(passengerOpt.isPresent()) {
           Passenger passenger = passengerOpt.get();
           ConfirmedPassenger.remove(passenger);
           AvailableBerth.add(passenger.AlloctedBerth);

           if (!RACQueue.isEmpty()) {
               Passenger RACpassenger = RACQueue.poll();
               String AlloctedBerth = AllocatedBerth(RACpassenger.age, RACpassenger.gender, RACpassenger.BrethPrefernce);
               RACpassenger.AlloctedBerth = AlloctedBerth;
               ConfirmedPassenger.add(RACpassenger);
               AvailableBerth.remove(AlloctedBerth);
               System.out.println("RAC ticket Moved to Confrim Ticket" + RACpassenger);
           }
           if (!WaitingList.isEmpty()) {
               Passenger WatingPassenger = WaitingList.poll();
               RACQueue.offer(WatingPassenger);
               WatingPassenger.AlloctedBerth = "RAC";
               System.out.println("Waiting Ticket MOved to RAC" + WatingPassenger);
           }
           System.out.print("ticket cancled Successfully" + TicketId);
       }else{
           System.out.print("No Ticket found" + TicketId);
       }
   }
   public void printBookedId(){
       if(ConfirmedPassenger.isEmpty()){
           System.out.println("NO Ticket Boooked Yet");
       }else{
           System.out.println("Confrimed Ticket");
           for(Passenger passenger : ConfirmedPassenger){
               System.out.println(passenger);
           }
       }
    }
    public void availableTickets(){
       System.out.println("available Breath" + AvailableBerth.size());
        System.out.println("Available RAC Tickets" + (1-RACQueue.size()));
        System.out.println("Available Waiting List Ticket" + (1-WaitingList.size()));
    }
    public void racTicketView(){
       if(RACQueue.isEmpty()){
           System.out.println("No Ticket in RAC");
       }else{
           System.out.println("RAC Ticket");
           for(Passenger passenger : RACQueue){
               System.out.println(passenger);
           }
       }
    }
    public void waitingListTicket(){
       if(WaitingList.isEmpty()){
           System.out.println("No Ticket in Waiting List");
       }else{
           System.out.println("Waiting List Tickets");
           for(Passenger passenger : WaitingList){
               System.out.println(passenger);
           }
       }
    }
}
