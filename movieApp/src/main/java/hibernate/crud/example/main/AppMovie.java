package hibernate.crud.example.main;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import hibernate.crud.example.service.MovieService;
import hibernate.crud.example.service.MemberService;
import hibernate.crud.example.service.BookingService;
import hibernate.crud.example.util.HibernateUtil;

public class AppMovie {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SessionFactory factory = HibernateUtil.getFactory();

        MovieService ms = new MovieService();
        MemberService mems = new MemberService();
        BookingService bs = new BookingService();


        while (true) {

            System.out.println("\n      MAIN MENU      ");
            System.out.println("1. Movie Operations");
            System.out.println("2. Member Operations");
            System.out.println("3. Booking Operations");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int mainChoice = sc.nextInt();

            switch (mainChoice) {

            case 1:

                while (true) {

                    System.out.println("\n    MOVIE OPERATIONS    ");
                    System.out.println("1. Add Movie");
                    System.out.println("2. Show Movies");
                    System.out.println("3. Search Movie");
                    System.out.println("4. Update Price");
                    System.out.println("5. Delete Movie");
                    System.out.println("6. Back to Main Menu");
                    System.out.print("Enter choice: ");

                    int mChoice = sc.nextInt();

                    if (mChoice == 6) break;

                    switch (mChoice) {

                    case 1:
                        System.out.println("Enter Movie ID:");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter Movie Name:");
                        String name = sc.nextLine();

                        System.out.println("Enter Price:");
                        double price = sc.nextDouble();

                        System.out.println("Enter Seats:");
                        int seats = sc.nextInt();

                        Session session1 = factory.openSession();
                        Transaction tx1 = session1.beginTransaction();
                        ms.addMovie(session1, id, name, price, seats);
                        tx1.commit();
                        session1.close();
                        break;

                    case 2:
                        Session session2 = factory.openSession();
                        ms.showMovies(session2);
                        session2.close();
                        break;

                    case 3:
                        System.out.println("Enter Movie ID:");
                        Session session3 = factory.openSession();
                        ms.searchMovie(session3, sc.nextInt());
                        session3.close();
                        break;

                    case 4:
                        System.out.println("Enter ID:");
                        int mid = sc.nextInt();
                        System.out.println("Enter New Price:");
                        double newPrice = sc.nextDouble();

                        Session session4 = factory.openSession();
                        Transaction tx4 = session4.beginTransaction();
                        ms.updatePrice(session4, mid, newPrice);
                        tx4.commit();
                        session4.close();
                        break;

                    case 5:
                        System.out.println("Enter Movie ID:");
                        Session session5 = factory.openSession();
                        Transaction tx5 = session5.beginTransaction();
                        ms.deleteMovie(session5, sc.nextInt());
                        tx5.commit();
                        session5.close();
                        break;

                    default:
                        System.out.println("Invalid choice");
                    }
                }
                break;

            case 2:

                while (true) {

                    System.out.println("\n    MEMBER OPERATIONS    ");
                    System.out.println("1. Add Member");
                    System.out.println("2. Show Members");
                    System.out.println("3. Search Member");
                    System.out.println("4. Delete Member");
                    System.out.println("5. Back to Main Menu");
                    System.out.print("Enter choice: ");

                    int memChoice = sc.nextInt();

                    if (memChoice == 5) break;

                    switch (memChoice) {

                    case 1:
                        System.out.println("Enter Member ID:");
                        int memId = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter Member Name:");
                        String memName = sc.nextLine();

                        System.out.println("Enter Movie ID:");
                        int movieId = sc.nextInt();

                        System.out.println("Enter Tickets:");
                        int tickets = sc.nextInt();

                        Session session6 = factory.openSession();
                        Transaction tx6 = session6.beginTransaction();
                        mems.addMember(session6, memId, memName, movieId, tickets);
                        tx6.commit();
                        session6.close();
                        break;

                    case 2:
                        Session session7 = factory.openSession();
                        mems.showMembers(session7);
                        session7.close();
                        break;

                    case 3:
                        System.out.println("Enter Member ID:");
                        Session session8 = factory.openSession();
                        mems.searchMember(session8, sc.nextInt());
                        session8.close();
                        break;

                    case 4:
                        System.out.println("Enter Member ID:");
                        Session session9 = factory.openSession();
                        Transaction tx9 = session9.beginTransaction();
                        mems.deleteMember(session9, sc.nextInt());
                        tx9.commit();
                        session9.close();
                        break;

                    default:
                        System.out.println("Invalid choice");
                    }
                }
                break;

            case 3:

                while (true) {

                    System.out.println("\n    BOOKING OPERATIONS    ");
                    System.out.println("1. Book Ticket");
                    System.out.println("2. Cancel Ticket");
                    System.out.println("3. Total Amount");
                    System.out.println("4. Show Booking Details");
                    System.out.println("5. Back to Main Menu");
                    System.out.print("Enter choice: ");

                    int bChoice = sc.nextInt();

                    if (bChoice == 5) break;

                    switch (bChoice) {

                    case 1:
                        System.out.println("Enter Movie ID:");
                        int mvId = sc.nextInt();

                        System.out.println("Enter Member ID:");
                        int mId = sc.nextInt();

                        System.out.println("Enter Tickets:");
                        int t = sc.nextInt();

                        Session session10 = factory.openSession();
                        Transaction tx10 = session10.beginTransaction();
                        bs.bookTicket(session10, mvId, mId, t);
                        tx10.commit();
                        session10.close();
                        break;

                    case 2:
                        System.out.println("Enter Movie ID:");
                        mvId = sc.nextInt();

                        System.out.println("Enter Member ID:");
                        mId = sc.nextInt();

                        System.out.println("Enter Tickets:");
                        t = sc.nextInt();

                        Session session11 = factory.openSession();
                        Transaction tx11 = session11.beginTransaction();
                        bs.cancelTicket(session11, mvId, mId, t);
                        tx11.commit();
                        session11.close();
                        break;

                    case 3:
                        System.out.println("Enter Member ID:");
                        Session session12 = factory.openSession();
                        bs.totalAmount(session12, sc.nextInt());
                        session12.close();
                        break;

                    case 4:
                        System.out.println("Enter Member ID:");
                        Session session13 = factory.openSession();
                        bs.showBookingDetails(session13, sc.nextInt());
                        session13.close();
                        break;

                    default:
                        System.out.println("Invalid choice");
                    }
                }
                break;

            case 4:
                factory.close();
                System.out.println("Exiting...");
                System.exit(0);
            }
        }
    }
}