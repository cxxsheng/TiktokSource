package com.ss.android.ugc.aweme.im.sdk.share.pipeline;

import X.C1847130y3g;
import X.InterfaceC2397151Ily;
import Y.AFunctionS483S0100000_52;
import io.reactivex.Observable;
import kotlin.jvm.internal.ALambdaS525S0200000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class PipeLineBackendPipeLine4<INPUT, OUT, OUT2, OUT3, OUT4> implements InterfaceC2397151Ily<INPUT, OUT4> {
    public final InterfaceC2397151Ily<INPUT, OUT> LIZ;
    public final InterfaceC2397151Ily<OUT, OUT2> LIZIZ;
    public final InterfaceC2397151Ily<OUT2, OUT3> LIZJ;
    public final InterfaceC2397151Ily<OUT3, OUT4> LIZLLL;

    @Override // X.InterfaceC2397151Ily
    public final Observable<OUT4> LIZ(INPUT input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Observable<OUT4> observableFlatMap = this.LIZ.LIZ(input, shareContext).flatMap(new AFunctionS483S0100000_52(new ALambdaS525S0200000_53((PipeLineBackendPipeLine4) this, shareContext, (C1847130y3g) 10), 1)).flatMap(new AFunctionS483S0100000_52(new ALambdaS525S0200000_53((PipeLineBackendPipeLine4) this, shareContext, (C1847130y3g) 11), 1)).flatMap(new AFunctionS483S0100000_52(new ALambdaS525S0200000_53((PipeLineBackendPipeLine4) this, shareContext, (C1847130y3g) 12), 1));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    public PipeLineBackendPipeLine4(InterfaceC2397151Ily<INPUT, OUT> first, InterfaceC2397151Ily<OUT, OUT2> backend, InterfaceC2397151Ily<OUT2, OUT3> backend2, InterfaceC2397151Ily<OUT3, OUT4> backend3) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(backend2, "backend2");
        Intrinsics.checkNotNullParameter(backend3, "backend3");
        this.LIZ = first;
        this.LIZIZ = backend;
        this.LIZJ = backend2;
        this.LIZLLL = backend3;
    }
}
