import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;


class Notification {
    int id;
    String type;
    String message;
    Instant timestamp;

    Notification(int i, String s, String m, Instant t) {
        id = i;
        type = s;
        message = m;
        timestamp = t;
    }
}
public class PriorityInbox {


    HashMap<String, Integer> map = new HashMap<>();

    PriorityInbox (){
        map.put("Placement",3);
    map.put("Result",2);
    map.put("Event",1);
    }
    int rec = 24;

    int computeScore(Notification n, Instant now) {
        int typeWeight = map.getOrDefault(n.type, 0);
        int ageSeconds = (int)ChronoUnit.SECONDS.between(n.timestamp, now);
        int recency = Math.max(0,
                1 - ageSeconds / (rec * 3600));
        return typeWeight * 10 + recency * 7;
    }

    HashMap<Notification, Integer> notscore = new HashMap<>();
    List<Notification> list = new ArrayList<>();

    void addAll(Notification n) {
        int score = computeScore(n, n.timestamp);
        notscore.put(n, score);
        list.add(n);
    }

    void printTop10() {
        Collections.sort(list, (a, b) -> notscore.get(b) - notscore.get(a));
        System.out.println("Top 10 notifications");
        for (int i = 0; i < 10 && i<list.size(); i++) {
            int id = list.get(i).id;
            String type = list.get(i).type;
            String message = list.get(i).message;
            Instant timestamp = list.get(i).timestamp;
            System.out.println("Id: " + id + " Type :" + type + " Message: " + message + " TimeStamp: " + timestamp);
        }
    }

    public static void main(String[] args) {
        Instant now = Instant.now();

        Notification n1 = new Notification(1, "Placement", "Nvidia Corporation hiring",
                now.minus(1, ChronoUnit.HOURS));
        Notification n2 = new Notification(2, "Event", "Traditional Day",
                now.minus(3, ChronoUnit.HOURS));
        Notification n3 = new Notification(3, "Event", "CultFest", now.minus(30, ChronoUnit.MINUTES));
        Notification n4 = new Notification(4, "Placement", "Alphabet Inc. Class C hiring",
                now.minus(2, ChronoUnit.HOURS));
        Notification n5 = new Notification(5, "Result", "end-sem", now.minus(10, ChronoUnit.HOURS));
        Notification n6 = new Notification(6, "Event", "Tech-Fest", now.minus(4, ChronoUnit.HOURS));
        Notification n7 = new Notification(7, "Placement", "Berkshire Hathaway Inc. hiring",
                now.minus(12, ChronoUnit.MINUTES));
        Notification n8 = new Notification(8, "Placement", "Accenture aptitude test scheduled",
                now.minus(20, ChronoUnit.HOURS));
        Notification n9 = new Notification(9, "Result", "Project phase-1 evaluation scores out",
                now.minus(6, ChronoUnit.HOURS));
        Notification n10 = new Notification(10, "Event", "Athenes", now.minus(14, ChronoUnit.MINUTES));
        Notification n11 = new Notification(12, "Result", "Project-review", now);
        Notification n12 = new Notification(11, "placement", "Zerocode campus drive — apply now",
                now.minus(5, ChronoUnit.HOURS));
        PriorityInbox pi = new PriorityInbox();
        pi.addAll(n1);
        pi.addAll(n2);
        pi.addAll(n3);
        pi.addAll(n4);
        pi.addAll(n5);
        pi.addAll(n6);
        pi.addAll(n7);
        pi.addAll(n8);
        pi.addAll(n9);
        pi.addAll(n10);
        pi.addAll(n11);
        pi.addAll(n12);
        pi.printTop10();
        
    }

}