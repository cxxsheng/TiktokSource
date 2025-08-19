package com.ss.android.ugc.aweme.socialrelation.read.query;

import X.AbstractC381960ErX;
import X.AbstractC382840Esx;
import X.C194804113f;
import X.C382600EsZ;
import X.C382900Et3;
import X.C383170EtU;
import X.InterfaceC383090EtM;
import X.InterfaceC383120EtP;
import X.InterfaceC383140EtR;
import Y.AConsumerS96S0100000_8;
import Y.AFunctionS442S0100000_8;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class NetworkQueryImpl<P extends AbstractC381960ErX, T> implements InterfaceC383140EtR<P, T> {
    public final InterfaceC383120EtP<P, T> LIZ;
    public final boolean LIZIZ;

    @Override // X.InterfaceC383140EtR
    public final InterfaceC383090EtM<C382600EsZ<T>> LIZ(P params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C194804113f c194804113f = new C194804113f(this.LIZ.getDataTag(), "read_network", params.LIZ);
        Observable<T> observableDoOnSubscribe = this.LIZ.LIZ(params).subscribeOn(Schedulers.io()).doOnSubscribe(new AConsumerS96S0100000_8(new ALambdaS481S0200000_8(this, (NetworkQueryImpl<int, T>) params, 103), 34));
        Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "doOnSubscribe(...)");
        C382900Et3 source = C382900Et3.LIZIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        Observable observableOnErrorReturn = observableDoOnSubscribe.map(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8((AbstractC382840Esx) source, 370), 11)).onErrorReturn(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8((AbstractC382840Esx) source, 371), 11));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
        Observable<T> observableDoOnNext = observableOnErrorReturn.doOnNext(new AConsumerS96S0100000_8(new ALambdaS231S0300000_8((NetworkQueryImpl) this, (NetworkQueryImpl<C194804113f, T>) params, c194804113f, (C194804113f) 38), 34));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return C383170EtU.LIZ(observableDoOnNext);
    }

    public NetworkQueryImpl(InterfaceC383120EtP<P, T> dataProvider, boolean z) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.LIZ = dataProvider;
        this.LIZIZ = z;
    }
}
