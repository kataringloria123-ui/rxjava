import io.reactivex.rxjava3.core.Observable;

class Point{
    int x,y;

    Point(int a,int b){
        x=a;
        y=b;
    }

    public String toString(){
        return "("+x+","+y+")";
    }
}

public class ObserverJustDemo {

    public static void main(String[] args) {
        Observable<Point> points = Observable.just(new Point(1,2),new Point(2,3));
        points.subscribe(p -> {
            System.out.println(p);
        });
    }
}
