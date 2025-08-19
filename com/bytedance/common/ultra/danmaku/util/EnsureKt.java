package com.bytedance.common.ultra.danmaku.util;

import com.bytedance.common.ultra.danmaku.util.IEnsureInstance;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class EnsureKt {
    public static volatile IEnsureInstance ensureInstance = IEnsureInstance.Stub.INSTANCE;

    public static final IEnsureInstance getEnsureInstance() {
        return ensureInstance;
    }

    public static final void setEnsureInstance(IEnsureInstance iEnsureInstance) {
        Intrinsics.checkNotNullParameter(iEnsureInstance, "<set-?>");
        ensureInstance = iEnsureInstance;
    }

    public static final void ensureNotReachHere(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        ensureInstance.ensureNotReachHere(e);
    }
}
