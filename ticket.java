public class MovieTicketBooking {
    public static void main(String[] args) {
        // Step 1: Declare and initialize variables
        String userName = "   Amy Johnson   ";  // extra spaces for trim demo
        String movieTitle = "Inception";
        int numTickets = 3;
        double pricePerTicket = 12.5;

        // Step 2: Calculate total cost
        double totalCost = numTickets * pricePerTicket;

        // Step 3: String manipulations
        userName = userName.trim(); // removes spaces
        String movieUpper = movieTitle.toUpperCase(); // uppercase

        // Step 4: Display booking confirmation
        System.out.println("🎟️ Booking Confirmation 🎟️");
        System.out.println("Hello, " + userName + "!");
        System.out.println("Movie: " + movieUpper);
        System.out.println("Tickets Booked: " + numTickets);
        System.out.println("Price per Ticket: $" + pricePerTicket);
        System.out.println("Total Cost: $" + totalCost);
        System.out.println("Enjoy your movie! 🍿");
    }
}
