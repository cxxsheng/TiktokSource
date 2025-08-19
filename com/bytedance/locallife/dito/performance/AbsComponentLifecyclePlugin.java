package com.bytedance.locallife.dito.performance;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class AbsComponentLifecyclePlugin extends AbsPerformancePlugin {
    @Override // com.bytedance.locallife.dito.performance.AbsPerformancePlugin, X.InterfaceC1911430zjO
    public final String getName() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "this::class.java.name");
        return name;
    }
}
