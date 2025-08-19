package rx.internal.operators;

import X.C1H9I;
import X.C1HAB;
import X.C1HAC;
import X.C2356191H5a;
import X.InterfaceC1358280lLD;
import X.InterfaceC2214731BfQ;
import java.util.HashMap;
import java.util.Map;
import rx.Observable;
import rx.Subscriber;

/* loaded from: classes48.dex */
public final class OnSubscribeJoin<TLeft, TRight, TLeftDuration, TRightDuration, R> implements Observable.OnSubscribe<R> {
    public final Observable<TLeft> a;
    public final Observable<TRight> b;
    public final InterfaceC2214731BfQ<TLeft, Observable<TLeftDuration>> c;
    public final InterfaceC2214731BfQ<TRight, Observable<TRightDuration>> d;
    public final InterfaceC1358280lLD<TLeft, TRight, R> e;

    public final class ResultSink extends HashMap<Integer, TLeft> {
        public static final long serialVersionUID = 3491669543549085380L;
        public boolean leftDone;
        public int leftId;
        public boolean rightDone;
        public int rightId;
        public final Subscriber<? super R> subscriber;
        public final C2356191H5a group = new C2356191H5a();
        public final Map<Integer, TRight> rightMap = new HashMap();

        public HashMap<Integer, TLeft> leftMap() {
            return this;
        }

        public void run() {
            this.subscriber.add(this.group);
            C1HAC c1hac = new C1HAC(this);
            C1HAB c1hab = new C1HAB(this);
            this.group.LIZ(c1hac);
            this.group.LIZ(c1hab);
            OnSubscribeJoin.this.a.unsafeSubscribe(c1hac);
            OnSubscribeJoin.this.b.unsafeSubscribe(c1hab);
        }

        public ResultSink(Subscriber<? super R> subscriber) {
            this.subscriber = subscriber;
        }
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        new ResultSink(new C1H9I((Subscriber) obj, true)).run();
    }

    public OnSubscribeJoin(Observable<TLeft> observable, Observable<TRight> observable2, InterfaceC2214731BfQ<TLeft, Observable<TLeftDuration>> interfaceC2214731BfQ, InterfaceC2214731BfQ<TRight, Observable<TRightDuration>> interfaceC2214731BfQ2, InterfaceC1358280lLD<TLeft, TRight, R> interfaceC1358280lLD) {
        this.a = observable;
        this.b = observable2;
        this.c = interfaceC2214731BfQ;
        this.d = interfaceC2214731BfQ2;
        this.e = interfaceC1358280lLD;
    }
}
