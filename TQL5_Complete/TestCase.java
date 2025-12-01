package TQL5_Complete;


public class TestCase {
    String id;
    String description;
    String requirement;
    String input;
    String expectedResult;
    String actualResult;
    boolean passed;

    public TestCase(String id, String description, String requirement) {
        this.id = id;
        this.description = description;
        this.requirement = requirement;
    }
}

