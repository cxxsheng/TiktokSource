package com.bytedance.ieslivestreamsdk.legacy;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LiveStreamPrinter {
    public static final LiveStreamPrinter INSTANCE = new LiveStreamPrinter();
    public static boolean enable = true;

    public final void println(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final boolean getEnable() {
        return enable;
    }

    public final void setEnable(boolean z) {
        enable = z;
    }
}
