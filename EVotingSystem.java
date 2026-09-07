import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Collections;
import java.util.Scanner;

public class EVotingSystem {

    // Voter details
    static class Voter {
        String voterId;
        String name;
        boolean hasVoted;

        Voter(String voterId, String name) {
            this.voterId = voterId;
            this.name = name;
            this.hasVoted = false;
        }
    }

    // Java Collection Framework
    static ArrayList<Voter> voters = new ArrayList<>();
    static ArrayList<String> candidates = new ArrayList<>();

    // Voter ID -> Voter details
    static HashMap<String, Voter> voterMap = new HashMap<>();

    // Candidate -> Vote count
    static HashMap<String, Integer> voteCount = new HashMap<>();

    // Unique voter IDs
    static HashSet<String> voterIds = new HashSet<>();

    static Scanner sc = new Scanner(System.in);

    // Register candidates
    static void registerCandidates() {

        candidates.add("Candidate A");
        candidates.add("Candidate B");
        candidates.add("Candidate C");

        // Collections utility method
        Collections.sort(candidates);

        // Initialize vote count
        for (String candidate : candidates) {
            voteCount.put(candidate, 0);
        }
    }

    // Register a new voter
    static void registerVoter() {

        System.out.println("\n--- VOTER REGISTRATION ---");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        String voterId;

        while (true) {

            System.out.print("Enter a 3-digit Voter ID: ");
            voterId = sc.nextLine();

            // Check whether voter ID contains exactly 3 digits
            if (!voterId.matches("[0-9]{3}")) {
                System.out.println(
                    "Invalid Voter ID. Please enter exactly 3 digits."
                );
                continue;
            }

            // Check duplicate voter ID
            if (voterIds.contains(voterId)) {
                System.out.println(
                    "This Voter ID is already registered."
                );
                continue;
            }

            break;
        }

        Voter voter = new Voter(voterId, name);

        // Store voter information
        voters.add(voter);
        voterMap.put(voterId, voter);
        voterIds.add(voterId);

        System.out.println("\nRegistration successful!");
        System.out.println("Your Voter ID is: " + voterId);
    }

    // Display registered voters
    static void displayVoters() {

        System.out.println("\n--- REGISTERED VOTERS ---");

        if (voters.isEmpty()) {
            System.out.println("No voters registered.");
            return;
        }

        Iterator<Voter> iterator = voters.iterator();

        while (iterator.hasNext()) {

            Voter voter = iterator.next();

            System.out.println(
                "Voter ID: " + voter.voterId +
                " | Name: " + voter.name
            );
        }
    }

    // Display candidates
    static void displayCandidates() {

        System.out.println("\n--- CANDIDATE LIST ---");

        int number = 1;

        for (String candidate : candidates) {
            System.out.println(number + ". " + candidate);
            number++;
        }
    }

    // Cast vote
    static void castVote() {

        if (voters.isEmpty()) {
            System.out.println(
                "\nNo voters are registered."
            );
            System.out.println(
                "Please register first."
            );
            return;
        }

        System.out.println("\n--- VOTER AUTHENTICATION ---");

        System.out.print("Enter your 3-digit Voter ID: ");
        String voterId = sc.nextLine();

        // Authenticate voter
        if (!voterMap.containsKey(voterId)) {
            System.out.println(
                "Invalid Voter ID."
            );
            System.out.println(
                "Please enter a registered 3-digit Voter ID."
            );
            return;
        }

        Voter voter = voterMap.get(voterId);

        // Duplicate vote check
        if (voter.hasVoted) {
            System.out.println(
                "You have already voted."
            );
            System.out.println(
                "Duplicate voting is not allowed."
            );
            return;
        }

        // Display candidate list
        displayCandidates();

        System.out.print("Enter candidate number: ");

        String input = sc.nextLine();

        int choice;

        try {
            choice = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println(
                "Invalid candidate choice."
            );
            return;
        }

        if (choice < 1 || choice > candidates.size()) {
            System.out.println(
                "Invalid candidate choice."
            );
            return;
        }

        String selectedCandidate =
            candidates.get(choice - 1);

        // Update vote count
        voteCount.put(
            selectedCandidate,
            voteCount.get(selectedCandidate) + 1
        );

        // Mark voter as voted
        voter.hasVoted = true;

        System.out.println(
            "\nVote cast successfully!"
        );
        System.out.println(
            "Your vote is recorded for: "
            + selectedCandidate
        );
    }

    // Display election results
    static void displayResults() {

        System.out.println("\n================================");
        System.out.println("       ELECTION RESULTS");
        System.out.println("================================");

        Iterator<String> iterator =
            voteCount.keySet().iterator();

        int totalVotes = 0;

        while (iterator.hasNext()) {

            String candidate = iterator.next();

            int votes = voteCount.get(candidate);

            System.out.println(
                candidate + " : " + votes + " vote(s)"
            );

            totalVotes = totalVotes + votes;
        }

        System.out.println("--------------------------------");
        System.out.println(
            "Total Votes : " + totalVotes
        );
        System.out.println("================================");
    }

    // Main method
    public static void main(String[] args) {

        registerCandidates();

        int choice;

        System.out.println(
            "========================================"
        );
        System.out.println(
            "           E-VOTING SYSTEM"
        );
        System.out.println(
            "   USING JAVA COLLECTION FRAMEWORK"
        );
        System.out.println(
            "========================================"
        );

        do {

            System.out.println("\n------------- MENU ----------------");
            System.out.println("1. Register Voter");
            System.out.println("2. Display Registered Voters");
            System.out.println("3. Display Candidate List");
            System.out.println("4. Cast Vote");
            System.out.println("5. Display Election Results");
            System.out.println("6. Exit");
            System.out.println("-----------------------------------");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                choice = 0;
            }

            switch (choice) {

                case 1:
                    registerVoter();
                    break;

                case 2:
                    displayVoters();
                    break;

                case 3:
                    displayCandidates();
                    break;

                case 4:
                    castVote();
                    break;

                case 5:
                    displayResults();
                    break;

                case 6:
                    System.out.println(
                        "\nThank you for using the E-Voting System."
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid choice. Please try again."
                    );
            }

        } while (choice != 6);

        sc.close();
    }
}