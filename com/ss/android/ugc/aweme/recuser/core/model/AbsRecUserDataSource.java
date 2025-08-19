package com.ss.android.ugc.aweme.recuser.core.model;

import X.C100C;
import X.C100E;
import X.C100K;
import X.C102D;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public abstract class AbsRecUserDataSource {
    public Disposable LIZ;
    public final List<C102D> LIZIZ = new ArrayList();
    public final List<C100C> LIZJ = new ArrayList();
    public C100E LIZLLL;

    public final boolean LIZJ() {
        Disposable disposable = this.LIZ;
        if (disposable == null || disposable.isDisposed()) {
            return false;
        }
        Disposable disposable2 = this.LIZ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        return true;
    }

    public final void LIZ(C100C processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        ((ArrayList) this.LIZJ).add(processor);
    }

    public final void LIZIZ(C102D processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        ((ArrayList) this.LIZIZ).add(processor);
    }

    public final Disposable LJ(Observable<List<C100K>> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Disposable disposableSubscribe = observable.subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 836), 134), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 837), 134));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public final Observable<List<C100K>> LIZLLL(Observable<RecommendList> observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Observable<List<C100K>> map = observable.map(new AFunctionS470S0100000_38(new ALambdaS922S0100000_38(this, 834), 27)).map(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(461), 27)).map(new AFunctionS470S0100000_38(new ALambdaS922S0100000_38(this, 835), 27));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
