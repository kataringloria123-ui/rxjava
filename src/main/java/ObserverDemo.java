import java.util.*;
import io.reactivex.rxjava3.core.Observable;

public class ObserverDemo {
    public static void main(String[] args) {
        //Basic Arrays
        Integer[] numbers = {1, 2, 3};
        Observable<Integer> numbersObservable = Observable.fromArray(numbers);
        numbersObservable.subscribe(System.out::println);

        //Iterable containers/sequences
        List<String> flowers = Arrays.asList("Fireweed","Western Red Lily","Blue Flag Iris",
                "White Trillium","Purple Saxifrage","Mayflower","Mountain Avens","Purple Pi",
                "Purple Violet","Prairie Crocus","Wild Rosa");
        Observable<String> flowersObservable = Observable.fromIterable(flowers);
        flowersObservable.subscribe(System.out::println);
    }
}
