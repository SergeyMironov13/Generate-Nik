import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    private static final AtomicInteger countLength3 = new AtomicInteger(0);
    private static final AtomicInteger countLength4 = new AtomicInteger(0);
    private static final AtomicInteger countLength5 = new AtomicInteger(0);

    private static String[] texts;

    public static void main(String[] args) throws InterruptedException {
        Random random = new Random();
        texts = new String[100_000];
        for (int i = 0; i < texts.length; i++) {
            texts[i] = generateText("abc", 3 + random.nextInt(3));
        }

        Thread palindromeThread = new Thread(() -> {
            for (String word : texts) {
                if (isPalindrome(word)) {
                    incrementCounter(word.length());
                }
            }
        });
        palindromeThread.start();

        Thread sameLetterThread = new Thread(() -> {
            for (String word : texts) {
                if (isSameLetter(word)) {
                    incrementCounter(word.length());
                }
            }
        });
        sameLetterThread.start();

        Thread ascendingThread = new Thread(() -> {
            for (String word : texts) {
                if (isAscendingOrder(word)) {
                    incrementCounter(word.length());
                }
            }
        });
        ascendingThread.start();

        palindromeThread.join();
        sameLetterThread.join();
        ascendingThread.join();

        System.out.println("Красивых слов с длиной 3: " + countLength3.get() + " шт");
        System.out.println("Красивых слов с длиной 4: " + countLength4.get() + " шт");
        System.out.println("Красивых слов с длиной 5: " + countLength5.get() + " шт");
    }

    public static String generateText(String letters, int length) {
        Random random = new Random();
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append(letters.charAt(random.nextInt(letters.length())));
        }
        return text.toString();
    }

    private static boolean isPalindrome(String word) {
        int left = 0;
        int right = word.length() - 1;

        while (left < right) {
            if (word.charAt(left) != word.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private static boolean isSameLetter(String word) {
        if (word == null || word.isEmpty()) return false;

        char firstChar = word.charAt(0);
        for (int i = 1; i < word.length(); i++) {
            if (word.charAt(i) != firstChar) {
                return false;
            }
        }
        return true;
    }

    private static boolean isAscendingOrder(String word) {
        if (word == null || word.isEmpty()) return true;

        char currentChar = word.charAt(0);
        for (int i = 1; i < word.length(); i++) {
            char nextChar = word.charAt(i);
            if (nextChar < currentChar || nextChar > currentChar + 1) {
                return false;
            }
            currentChar = nextChar;
        }
        return true;
    }

    private static void incrementCounter(int length) {
        switch (length) {
            case 3:
                countLength3.incrementAndGet();
                break;
            case 4:
                countLength4.incrementAndGet();
                break;
            case 5:
                countLength5.incrementAndGet();
                break;
            default:
        }
    }
}
