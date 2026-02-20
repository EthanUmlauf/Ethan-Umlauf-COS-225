public class ParkingLot {

    ParkingSpot[] spots;

    public ParkingLot()
    {
        spots = new ParkingSpot[8];

        // handicap spots
        spots[0] = new ParkingSpot(true);
        spots[1] = new ParkingSpot(true);

        // regular spots
        for (int i = 2; i < spots.length; i++)
        {
            spots[i] = new ParkingSpot(false);
        }
    }

    public int park(Car car)
    {

        // try handicap spots first if car is handicap
        if (car.handicap == true)
        {
            for (int i = 0; i < spots.length; i++)
            {
                if (spots[i].handicap == true && spots[i].car == null)
                {
                    spots[i].car = car;
                    return i;
                }
            }
        }

        // park in any regular spot
        for (int i = 0; i < spots.length; i++)
        {
            if (spots[i].handicap == false && spots[i].car == null)
            {
                spots[i].car = car;
                return i;
            }
        }

        return -1;  // no spot found
    }

    public Car remove(int index)
    {
        Car removed = spots[index].car;
        spots[index].car = null;
        return removed;
    }

    public String toString()
    {
        int handicapOpen = 0;
        int regularOpen = 0;

        for (int i = 0; i < spots.length; i++)
        {
            if (spots[i].car == null)
            {
                if (spots[i].handicap == true)
                {
                    handicapOpen++;
                }
                else
                {
                    regularOpen++;
                }
            }
        }

        return handicapOpen + " " + regularOpen;
    }

}
