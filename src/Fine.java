public abstract class Fine {
    private String Name;
    private int Speed;
    private double Fine;

    public Fine(String name, int Speed) {
        this.Name = name;
        this.Speed = Speed;
        calculateFine();
    }


    public String getName() {
        return Name;
    }


    public int getSpeed() {
        return Speed;
    }


    public double getFine() {
        return Fine;
    }


    private void calculateFine() {
        if (Speed >= 120)
        {
            Fine = Speed * 10.20;
        }
        else
        {
            Fine = 0;
        }

    }}
