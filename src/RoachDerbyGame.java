public static final int trackLength = 30;
public static final double startingBankroll = 500.0;
// dude it legit changed my format when I pushed and got rid of the riouxstyle so I had to do it manually
// #intelliJ sucks - live, laugh, love, Android Studio
void main() 
{
    Scanner input = new Scanner(System.in);
    double bankroll = startingBankroll;
    int totalRacesPlayed = 0;

    Cockroach[] field =
            {
                    new Cockroach(" Mohamed Sawas ", 7, 0.70),
                    new Cockroach(" James Elliott Vest II ", 5, 0.95),
                    new Cockroach(" Natalia Cintron-Torres ", 8, 0.55), // she's my favorite roach btw
                    new Cockroach()
            };

    IO.println("=== WELCOME TO ROACH DERBY ===");
    IO.println("Starting Bankroll: $" + String.format("%.2f", bankroll));

    boolean playing = true;
    while (playing && bankroll > 0.0) 
    {
        for (int i = 0; i < field.length; i++) 
        {
            field[i].setPosition(0);
        }

        IO.println("\n--- RACER LINEUP ---");
        for (int i = 0; i < field.length; i++) 
        {
            String tag = field[i].getName().substring(0, Math.min(3, field[i].getName().length()));
            IO.println((i + 1) + ". " + field[i].toString() + " [Code: " + tag.toUpperCase() + "]");
        }

        IO.print("\nCompare two racers? Enter indices (e.g., 1 2) or press Enter to skip: ");
        String compareLine = input.nextLine().trim();
        if (compareLine.length() >= 3) 
        {
            int idxA = Character.getNumericValue(compareLine.charAt(0)) - 1;
            int idxB = Character.getNumericValue(compareLine.charAt(2)) - 1;
            IO.print("Scout focus (SPEED, STAMINA, or BALANCED): ");
            String focus = input.nextLine();

            if (idxA >= 0 && idxA < field.length && idxB >= 0 && idxB < field.length) 
            {
                Cockroach favored = field[idxA].compareMatchup(field[idxB], focus);
                IO.println("Favored pick: " + favored.getName());
            }
        }

        IO.print("Enter racer name to bet on: ");
        String chosenName = input.nextLine().trim();

        IO.print("Enter wager amount (Available: $" + String.format("%.2f", bankroll) + "): ");
        double wager = Double.parseDouble(input.nextLine().trim());
        if (wager <= 0.0 || wager > bankroll) 
        {
            wager = Math.min(bankroll, 25.0);
            IO.println("Adjusted wager to $" + String.format("%.2f", wager));
        }

        double chosenOdds = 2.0;
        if (chosenName.equalsIgnoreCase("Midnight Dash")) 
        {
            chosenOdds = 2.5;
        } 
        else if (chosenName.equalsIgnoreCase("Longshot Lou")) 
        {
            chosenOdds = 3.0;
        }

        bankroll -= wager;
        BetSlip slip = new BetSlip(chosenName, wager, chosenOdds);
        IO.println("Placed: " + slip.toString());

        int round = 0;
        Cockroach winner = null;
        boolean photoFinish = false;

        while (winner == null) 
        {
            round++;
            for (int i = 0; i < field.length; i++) 
            {
                field[i].advanceStep(round, trackLength);

                // Level 1 & Level 2 complexity: if with compound boolean condition inside loop
                if (field[i].getPosition() >= trackLength && winner == null) 
                {
                    winner = field[i];
                } 
                else if (field[i].getPosition() >= trackLength - 2 && field[i].getStamina() > 0.40) 
                {
                    photoFinish = true;
                }
            }
        }

        totalRacesPlayed++;
        IO.println("\nRace finished in " + round + " rounds! Winner: " + winner.getName());

        double payout = slip.evaluatePayout(winner.getName(), photoFinish);
        if (payout > 0.0) 
        {
            bankroll += payout;
            IO.println("You WON $" + String.format("%.2f", payout) + "!");
        } 
        else 
        {
            IO.println("You lost the $" + String.format("%.2f", wager) + " wager.");
        }

        IO.println("Current Bankroll: $" + String.format("%.2f", bankroll));

        IO.print("Race again? (yes/no): ");
        String again = input.nextLine().trim();
        if (!again.equalsIgnoreCase("yes")) 
        {
            playing = false;
        }
    }

    // Printouts to the console n stuff
    IO.println("\n=== SESSION SUMMARY ===");
    IO.println("Final Bankroll: $" + String.format("%.2f", bankroll));
    IO.println("Races Played: " + totalRacesPlayed);
    IO.println("Total Racers Created: " + Cockroach.totalRacersCreated);
    IO.println("Total Wagered All-Time: $" + String.format("%.2f", BetSlip.totalWageredAllTime));

    input.close();
}
