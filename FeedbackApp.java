public class FeedbackApp {
    public static void main(String[] args) {

        // Creating feedback array
        Feedback[] feedbacks = {
            new Feedback(5, "Great service"),
            new Feedback(4, "Good experience"),
            new Feedback(3, "Okay"),
            new Feedback(5, "Excellent support")
        };

        Analyzer analyzer = new Analyzer();

        double avg = analyzer.calculateAverage(feedbacks);
        String category = analyzer.categorize(avg);

        System.out.println("Average Rating: " + avg);
        System.out.println("Customer Sentiment: " + category);
    }
}