public class UseDivision {
    public static void main(String[] args) {

        InternationalDivision international1 =
                new InternationalDivision(
                        "Mexico Division", 1001, "Mexico", "Spanish");

        InternationalDivision international2 =
                new InternationalDivision(
                        "Canada Division", 1002, "Canada", "English");

        DomesticDivision domestic1 =
                new DomesticDivision(
                        "Texas Division", 2001, "Texas");

        DomesticDivision domestic2 =
                new DomesticDivision(
                        "California Division", 2002, "California");

        international1.display();
        international2.display();
        domestic1.display();
        domestic2.display();
    }
}