package studyassistant.utils;

import java.util.Random;

public class QuoteGenerator {
    private String[] quotes = {
        "Success is the sum of small efforts, repeated day in and day out.",
        "Don’t watch the clock; do what it does. Keep going.",
        "The secret of getting ahead is getting started.",
        "Believe you can and you’re halfway there.",
        "Push yourself, because no one else is going to do it for you."
    };
    private Random random = new Random();

    // Return a random motivational quote
    public String getQuote() {
        int index = random.nextInt(quotes.length);
        return quotes[index];
    }
}
