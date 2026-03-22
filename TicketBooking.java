import  java.util.*;
public class TicketBooking {
    public static void main(String[] args){
        TicketSystem ticketBooking = new TicketSystem();
        Scanner scanner = new Scanner(System.in);
    while(true) {
        System.out.println("Railway Booking System");
        System.out.println("1.Book Ticket");
        System.out.println("2.Cancle Ticket");
        System.out.println("3.View Confrimed Ticket");
        System.out.println("4.view Available Ticket");
        System.out.println("5.View RAC Ticket");
        System.out.println("6.View Waiting List Tickets");
        System.out.println("7.Exit");

        System.out.println("Enter your choice : ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        switch(choice){
            case 1:
                System.out.print("Enter Your name : ");
                String name =scanner.nextLine();

                System.out.print("Enter your Age : ");
                int age = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Enter Your Gender M/F : ");
                String gender = scanner.nextLine();

                System.out.print("Enter your Breth Prefernce (L/M/U) : ");
                String brethPreference = scanner.nextLine();

                ticketBooking.BookTicket(name , age , gender , brethPreference);
                break;

            case 2:
                System.out.print("Enter Ticket Id to cancle : ");
                String TicketId = scanner.nextLine();
                ticketBooking.cancleTicket(TicketId);
                break;

            case 3:
                ticketBooking.printBookedId();
                break;
            case 4:
                ticketBooking.availableTickets();
                break;
            case 5:
                ticketBooking.racTicketView();
                break;
            case 6:
                ticketBooking.waitingListTicket();
                break;
            case 7:
                System.out.println("Exiting");
                System.exit(0);

            default:
                System.out.println("Invalid choice Try Again");
        }

    }
    }


}
