package com.ss.android.ugc.aweme.im.sdk.share.pipeline;

import X.C1847130y3g;
import X.InterfaceC2397151Ily;
import Y.AFunctionS483S0100000_52;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import io.reactivex.Observable;
import kotlin.jvm.internal.ALambdaS525S0200000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class PipeLineBackendPipeLine3<INPUT, OUT, OUT2, OUT3> implements InterfaceC2397151Ily<INPUT, OUT3> {
    public final InterfaceC2397151Ily<INPUT, OUT> LIZ;
    public final InterfaceC2397151Ily<OUT, OUT2> LIZIZ;
    public final InterfaceC2397151Ily<OUT2, OUT3> LIZJ;

    @Override // X.InterfaceC2397151Ily
    public final Observable<OUT3> LIZ(INPUT input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Observable<OUT3> observableFlatMap = this.LIZ.LIZ(input, shareContext).flatMap(new AFunctionS483S0100000_52(new ALambdaS525S0200000_53((PipeLineBackendPipeLine3) this, shareContext, (C1847130y3g) 8), 1)).flatMap(new AFunctionS483S0100000_52(new ALambdaS525S0200000_53((PipeLineBackendPipeLine3) this, shareContext, (C1847130y3g) 9), 1));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    public PipeLineBackendPipeLine3(InterfaceC2397151Ily first, InterfaceC2397151Ily backend, MonitorPipeLine backend2) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(backend2, "backend2");
        this.LIZ = first;
        this.LIZIZ = backend;
        this.LIZJ = backend2;
    }
}
