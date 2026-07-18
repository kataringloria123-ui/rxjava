import io.reactivex.rxjava3.core.Observable;

public class EcerciseJava {

    public static void main(String[] args) {
        String[] names = {"James","Jane","Bob","Mary"};
        Observable<String> namesObservable = Observable.fromArray(names);
        namesObservable.map(s -> {
            if(s.length() < 4)
                throw new Exception("Name to short");
            return s.toUpperCase();
        }).subscribe(
                next -> System.out.println(next),
                error -> System.out.println("Error" + error),
                () -> System.out.println("complete!")
        );
    }
}
