package com.ss.android.ugc.aweme.dito.performance;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class AbsComponentLifecyclePlugin extends AbsPerformancePlugin {
    @Override // com.ss.android.ugc.aweme.dito.performance.AbsPerformancePlugin, X.InterfaceC1911420zjN
    public final String getName() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }
}
