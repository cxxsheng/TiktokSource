package com.bytedance.android.scope;

import com.bytedance.android.scope.PerformanceEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PerformanceEventKt {
    public static final <T> T get(PerformanceEvent performanceEvent, PerformanceEvent.Key<T> key) {
        Intrinsics.checkNotNullParameter(performanceEvent, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) performanceEvent.getEventParams().get(key);
    }
}
