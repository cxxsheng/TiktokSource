package com.ss.android.ugc.aweme.im.sdk.share.pipeline;

import X.C1847130y3g;
import X.InterfaceC2397151Ily;
import Y.AFunctionS483S0100000_52;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import io.reactivex.Observable;
import kotlin.jvm.internal.ALambdaS525S0200000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class PipeLineBackendPipeLine2<INPUT, OUT, OUT2> implements InterfaceC2397151Ily<INPUT, OUT2> {
    public final InterfaceC2397151Ily<INPUT, OUT> LIZ;
    public final InterfaceC2397151Ily<OUT, OUT2> LIZIZ;

    public PipeLineBackendPipeLine2(InterfaceC2397151Ily first, MonitorPipeLine backend) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(backend, "backend");
        this.LIZ = first;
        this.LIZIZ = backend;
    }

    @Override // X.InterfaceC2397151Ily
    public final Observable<OUT2> LIZ(INPUT input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Observable<OUT2> observable = (Observable<OUT2>) this.LIZ.LIZ(input, shareContext).flatMap(new AFunctionS483S0100000_52(new ALambdaS525S0200000_53((PipeLineBackendPipeLine2) this, shareContext, (C1847130y3g) 7), 1));
        Intrinsics.checkNotNullExpressionValue(observable, "flatMap(...)");
        return observable;
    }
}
