package com.bytedance.helios.statichook.api;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* loaded from: classes21.dex */
public final class TimonTraceTracker {
    public static final TimonTraceTracker INSTANCE = new TimonTraceTracker();
    public static volatile ITraceTracker impl;

    @JvmStatic
    public static final List<Integer> getInvokeList() {
        List<Integer> invokeList;
        ITraceTracker iTraceTracker = impl;
        if (iTraceTracker != null && (invokeList = iTraceTracker.getInvokeList()) != null) {
            return invokeList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @JvmStatic
    public static final void setImpl(ITraceTracker iTraceTracker) {
        impl = iTraceTracker;
    }

    @JvmStatic
    public static final void pop(int i) {
        ITraceTracker iTraceTracker = impl;
        if (iTraceTracker != null) {
            iTraceTracker.pop(i);
        }
    }

    @JvmStatic
    public static final void push(int i) {
        ITraceTracker iTraceTracker = impl;
        if (iTraceTracker != null) {
            iTraceTracker.push(i);
        }
    }
}
