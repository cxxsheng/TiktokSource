package com.ss.android.ugc.aweme.dsp.playerservice.api;

import X.C1233770i6O;
import X.C2188001AdP;
import X.C2194581Ao1;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

/* loaded from: classes42.dex */
public abstract class DspDataLoader {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(247));
    public final C1233770i6O LIZIZ = new C1233770i6O(0);
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;

    public abstract Observable<List<C2194581Ao1>> LIZIZ(C2188001AdP c2188001AdP);

    public abstract Observable<List<C2194581Ao1>> LIZJ(C2188001AdP c2188001AdP);

    public final PublishSubject<Collection<C2194581Ao1>> LIZ() {
        return (PublishSubject) this.LIZ.getValue();
    }
}
