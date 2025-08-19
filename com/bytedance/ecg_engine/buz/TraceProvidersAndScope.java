package com.bytedance.ecg_engine.buz;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class TraceProvidersAndScope {
    public final Lazy LIZ;
    public final String LIZIZ;

    public TraceProvidersAndScope(String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        this.LIZIZ = serviceName;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 92));
    }
}
