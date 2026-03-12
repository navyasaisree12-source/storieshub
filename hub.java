import java.util.*;

class User {
    String username;
    String password;

    User(String u, String p) {
        username = u;
        password = p;
    }
}

class Book {
    String title;
    String description;

    Book(String t, String d) {
        title = t;
        description = d;
    }
}

public class story {

    // -------- BUBBLE SORT --------
    public static void bubbleSort(ArrayList<Book> books) {

        int n = books.size();

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (books.get(j).title.compareTo(books.get(j + 1).title) > 0) {

                    Book temp = books.get(j);
                    books.set(j, books.get(j + 1));
                    books.set(j + 1, temp);

                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<User> users = new ArrayList<>();
        HashMap<String, ArrayList<Book>> recommendations = new HashMap<>();

        // -------- QUEUE FOR REQUESTS (CO3) --------
        Queue<String> requestQueue = new LinkedList<>();

        // -------- BOOK DATABASE --------

        ArrayList<Book> happyRomantic = new ArrayList<>();
        happyRomantic.add(new Book("Love in Moonlight",
                "Two strangers meet under a magical moon and fall in love."));
        happyRomantic.add(new Book("Forever Begins Today",
                "Best friends discover love while chasing their dreams."));
        happyRomantic.add(new Book("The Sweet Promise",
                "A heartwarming story of second chances in love."));
        recommendations.put("1-1", happyRomantic);

        ArrayList<Book> sadEmotional = new ArrayList<>();
        sadEmotional.add(new Book("Tears of Yesterday",
                "A moving story about memories and healing."));
        sadEmotional.add(new Book("Broken Letters",
                "A girl finds letters written by her past self."));
        sadEmotional.add(new Book("The Last Goodbye",
                "A powerful story about love, loss, and acceptance."));
        recommendations.put("2-2", sadEmotional);

        ArrayList<Book> mysteryThriller = new ArrayList<>();
        mysteryThriller.add(new Book("The Silent Killer",
                "A detective hunts a killer leaving cryptic clues."));
        mysteryThriller.add(new Book("Whispers in the Dark",
                "A quiet town hides a terrifying secret."));
        mysteryThriller.add(new Book("Shadow of Truth",
                "A journalist uncovers a conspiracy."));
        recommendations.put("3-3", mysteryThriller);

        ArrayList<Book> fantasyAdventure = new ArrayList<>();
        fantasyAdventure.add(new Book("Phoenix Rising",
                "A girl discovers she belongs to a powerful fire kingdom."));
        fantasyAdventure.add(new Book("Dragon's Kingdom",
                "A prince must unite kingdoms to stop a dark force."));
        fantasyAdventure.add(new Book("The Lost Magic Realm",
                "A young hero enters a hidden world of magic."));
        recommendations.put("4-4", fantasyAdventure);

        // -------- MAIN MENU --------

        while (true) {

            System.out.println("\n===== STORIES HUB =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            // -------- REGISTER --------

            if (choice == 1) {

                System.out.println("\n--- Registration ---");

                System.out.print("Create Username: ");
                String username = sc.nextLine();

                System.out.print("Create Password: ");
                String password = sc.nextLine();

                users.add(new User(username, password));

                System.out.println("Registration Successful!");

            }

            // -------- LOGIN --------

            else if (choice == 2) {

                System.out.println("\n--- Login ---");

                System.out.print("Enter Username: ");
                String uname = sc.nextLine();

                System.out.print("Enter Password: ");
                String pass = sc.nextLine();

                boolean login = false;

                // -------- LINEAR SEARCH --------
                for (User u : users) {

                    if (u.username.equals(uname) && u.password.equals(pass)) {
                        login = true;
                        break;
                    }
                }

                if (!login) {

                    System.out.println("Invalid Login!");
                    continue;
                }

                System.out.println("\nLogin Successful!");
                System.out.println("Welcome to StoriesHub");

                // -------- MOOD SELECTOR --------

                System.out.println("\nSelect Mood 1:");
                System.out.println("1 Happy");
                System.out.println("2 Sad");
                System.out.println("3 Mystery");
                System.out.println("4 Fantasy");

                int mood1 = sc.nextInt();

                System.out.println("\nSelect Mood 2:");
                System.out.println("1 Romantic");
                System.out.println("2 Emotional");
                System.out.println("3 Thriller");
                System.out.println("4 Adventure");

                int mood2 = sc.nextInt();
                sc.nextLine();

                String key = mood1 + "-" + mood2;

                // -------- ADD REQUEST TO QUEUE --------
                requestQueue.add("Mood Request: " + key);

                System.out.println("\n===== Recommended Books =====");

                ArrayList<Book> result = recommendations.get(key);

                if (result != null) {

                    // -------- BUBBLE SORT --------
                    bubbleSort(result);

                    for (Book b : result) {

                        System.out.println("\nTitle: " + b.title);
                        System.out.println("Description: " + b.description);
                        System.out.println("----------------------------");
                    }

                    // -------- SEARCH BOOK --------

                    System.out.println("\nSearch a book by title:");
                    String searchTitle = sc.nextLine();

                    boolean found = false;

                    for (Book b : result) {

                        if (b.title.equalsIgnoreCase(searchTitle)) {

                            System.out.println("\nBook Found!");
                            System.out.println("Title: " + b.title);
                            System.out.println("Description: " + b.description);

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Book not found.");
                    }

                    // -------- PROCESS QUEUE --------

                    System.out.println("\nProcessing Request Queue...");

                    while (!requestQueue.isEmpty()) {

                        System.out.println("Processed: " + requestQueue.poll());

                    }

                }

                else {

                    System.out.println("No exact match found.");
                    System.out.println("Try another mood combination.");

                }

            }

            // -------- EXIT --------

            else if (choice == 3) {

                System.out.println("Thank you for using StoriesHub!");
                break;

            }

            else {

                System.out.println("Invalid choice.");

            }

        }

        sc.close();
    }
}