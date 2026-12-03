public class Race {
    String leaderName = "";
    int leaderDistance = 0;

    public void checkNewLeader(Car car) {
        int currentDistance = 24 * car.speed;
        if (currentDistance > leaderDistance) {
            leaderDistance = currentDistance;
            leaderName = car.name;
        }
    }
}
