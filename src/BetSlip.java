public class BetSlip
{
    private String racerName;
    private double wagerAmount;
    private double odds;
    public static double totalWageredAllTime = 0.0;
    public static final double defaultOdds = 2.0;

    public BetSlip(String racerName, double wagerAmount, double odds)
    {
        this.racerName = racerName.trim();
        this.wagerAmount = Math.max(0.0, wagerAmount);
        this.odds = Math.max(1.1, odds);
        totalWageredAllTime += this.wagerAmount;
    }

    public BetSlip(String racerName, double wagerAmount)
    {
        this(racerName, wagerAmount, defaultOdds);
    }

    public String getRacerName()
    {
        return racerName;
    }

    public void setRacerName(String racerName)
    {
        if (racerName != null && racerName.trim().length() > 0)
        {
            this.racerName = racerName.trim();
        }
    }

    public double getWagerAmount()
    {
        return wagerAmount;
    }

    public void setWagerAmount(double wagerAmount)
    {
        if (wagerAmount >= 0.0)
        {
            this.wagerAmount = wagerAmount;
        }
    }

    public double getOdds()
    {
        return odds;
    }

    public void setOdds(double odds)
    {
        if (odds >= 1.1)
        {
            this.odds = odds;
        }
    }

    // Brain method: evaluates whether the bet won and calculates payout
    public double evaluatePayout(String winningRacerName, boolean isPhotoFinish)
    {
        if (winningRacerName != null && racerName.equalsIgnoreCase(winningRacerName.trim()))
        {
            double payout = wagerAmount * odds;
            if (isPhotoFinish && odds >= 2.5)
            {
                payout += wagerAmount * 0.25;
            }
            return payout;
        }
        else
        {
            return 0.0;
        }
    }

    public String toString()
    {
        return "BetSlip -> Racer: " + racerName + " | Wager: $"
                + String.format("%.2f", wagerAmount) + " | Odds: " + odds + "x";
    }
}
