package com.bytedance.ecg_engine.buz;

import X.C1G5S;
import X.C1G5U;
import X.C2330731G5c;
import X.InterfaceC20309814Sf;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class BuzTracerProvider {
    public final Lazy LIZ;
    public final String LIZIZ;

    public final InterfaceC20309814Sf LIZ() {
        TraceProvidersAndScope traceProvidersAndScope = (TraceProvidersAndScope) this.LIZ.getValue();
        C2330731G5c c2330731G5cLIZ = ((C1G5U) traceProvidersAndScope.LIZ.getValue()).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(traceProvidersAndScope.LIZIZ);
        sb.append("/");
        C1G5S c1g5s = (C1G5S) c2330731G5cLIZ.LIZ(StringBuilderCache.release(sb));
        c1g5s.LIZJ = "v1.0";
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(traceProvidersAndScope.LIZIZ);
        sb2.append("/");
        c1g5s.LIZLLL = StringBuilderCache.release(sb2);
        InterfaceC20309814Sf tracer = c1g5s.LIZ();
        Intrinsics.checkNotNullExpressionValue(tracer, "tracer");
        return tracer;
    }

    public BuzTracerProvider(String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        this.LIZIZ = serviceName;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 91));
    }
}
