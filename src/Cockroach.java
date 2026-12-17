public class Cockroach
{
    
    private String name;
    private int speed;
    private double stamina;
    private int position;
    public static int totalRacersCreated = 0;
    public static final int maxSpeed = 10;
    public static final double maxStamina = 1.0;

    public Cockroach()
    {
        this.name = "Wobbleknees"; // yo i like this better than the other name
        this.speed = 5;
        this.stamina = 0.75;
        this.position = 0;
        totalRacersCreated++;
    }

    public Cockroach(String name, int speed, double stamina)
    {
        setName(name);
        setSpeed(speed);
        setStamina(stamina);
        this.position = 0;
        totalRacersCreated++;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        if (name != null && name.trim().length() > 0)
        {
            this.name = name.trim();
        }
        else
        {
            this.name = "Unnamed Roach";
        }
    }

    public int getSpeed()
    {
        return speed;
    }

    public void setSpeed(int speed)
    {
        if (speed < 1)
        {
            this.speed = 1;
        }
        else if (speed > maxSpeed)
        {
            this.speed = maxSpeed;
        }
        else
        {
            this.speed = speed;
        }
    }

    public double getStamina()
    {
        return stamina;
    }

    public void setStamina(double stamina)
    {
        if (stamina < 0.1)
        {
            this.stamina = 0.1;
        }
        else if (stamina > maxStamina)
        {
            this.stamina = maxStamina;
        }
        else
        {
            this.stamina = stamina;
        }
    }

    public int getPosition()
    {
        return position;
    }

    public void setPosition(int position)
    {
        if (position < 0)
        {
            this.position = 0;
        }
        else
        {
            this.position = position;
        }
    }

    // this method computes movement per round using speed, stamina, and track state
    public int advanceStep(int roundNumber, int trackLength)
    {
        double roll = Math.random();
        int stepSize;

        if (stamina >= 0.75 && roll > 0.65)
        {
            stepSize = speed + 3;
            stamina = Math.max(0.1, stamina - 0.12);
        }
        else if (stamina < 0.35 || roll < 0.20)
        {
            stepSize = Math.max(1, speed - 2);
            stamina = Math.max(0.1, stamina - 0.05);
        }
        else
        {
            stepSize = speed;
            stamina = Math.max(0.1, stamina - 0.08);
        }

        if (roundNumber > 5 && position >= trackLength / 2)
        {
            stepSize += 1;
        }

        position += stepSize;
        return stepSize;
    }

    // Compares two Cockroach objects, prints a user tailored note, and returns the favored reference :)
    public Cockroach compareMatchup(Cockroach rival, String scoutFocus)
    {
        String cleanFocus = scoutFocus.trim().toUpperCase();
        double thisScore = (speed * 1.4) + (stamina * 10.0);
        double rivalScore = (rival.speed * 1.4) + (rival.stamina * 10.0);

        if (cleanFocus.equals("SPEED"))
        {
            thisScore = speed * 2.5 + stamina * 4.0;
            rivalScore = rival.speed * 2.5 + rival.stamina * 4.0;
            System.out.println("Scouting by SPEED focus.");
        }
        else if (cleanFocus.equals("STAMINA"))
        {
            thisScore = speed * 0.8 + stamina * 18.0;
            rivalScore = rival.speed * 0.8 + rival.stamina * 18.0;
            System.out.println("Scouting by STAMINA focus.");
        }
        else
        {
            System.out.println("Scouting by BALANCED matchup rating.");
        }

        if (thisScore >= rivalScore)
        {
            return this;
        }
        else
        {
            return rival;
        }
    }

    public String toString()
    {
        return name.toUpperCase() + " | Speed: " + speed + " | Stamina: "
                + String.format("%.2f", stamina) + " | Pos: " + position;
    }
}
