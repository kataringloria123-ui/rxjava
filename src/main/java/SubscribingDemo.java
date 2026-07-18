import io.reactivex.rxjava3.core.Observable;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class SubscribingDemo {

    public static void main(String[] args) {
        List<String> list = Arrays.asList("Fireweed","Western Red Lily","Blue Flag Iris",
                "White Trillium","Purple Saxifrage","Mayflower","Mountain Avens","Purple Pi",
                "Purple Violet","Prairie Crocus","Wild Rosa");
        Observable<String> flowers = Observable.fromIterable(list);

        flowers.subscribe(s -> {
            System.out.println(s.toLowerCase());
        });

        flowers.subscribe(s -> {
            System.out.println(s.toUpperCase());
        });
    }
}
