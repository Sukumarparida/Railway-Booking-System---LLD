public class Passenger {
        String name;
        int age;
        String gender;
        String BrethPrefernce;
        String AlloctedBerth;
        String TickedId;

    public Passenger(String name, int age, String gender, String brethPrefernce, String alloctedBerth, String tickedId) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        BrethPrefernce = brethPrefernce;
        AlloctedBerth = alloctedBerth;
        TickedId = tickedId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBrethPrefernce() {
        return BrethPrefernce;
    }

    public void setBrethPrefernce(String brethPrefernce) {
        BrethPrefernce = brethPrefernce;
    }

    public String getAlloctedBerth() {
        return AlloctedBerth;
    }

    public void setAlloctedBerth(String alloctedBerth) {
        AlloctedBerth = alloctedBerth;
    }

    public String getTickedId() {
        return TickedId;
    }

    public void setTickedId(String tickedId) {
        TickedId = tickedId;
    }

    @Override
    public String toString() {
        return "Passenger{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", BrethPrefernce='" + BrethPrefernce + '\'' +
                ", AlloctedBerth='" + AlloctedBerth + '\'' +
                ", TickedId='" + TickedId + '\'' +
                '}';
    }
}