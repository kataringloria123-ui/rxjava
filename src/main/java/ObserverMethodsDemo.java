import io.reactivex.rxjava3.core.Observable;

public class ObserverMethodsDemo {

    public static void main(String[] args) {
        Observable<String> hello = Observable.just("Hello, World!");
        hello.map(s -> {
            throw new Exception();
            //return s.toUpperCase();
        }).subscribe(
                next -> System.out.println(next),
                error -> System.out.println("Error" + error),
                () -> System.out.println("complete")
        );
    }
}
