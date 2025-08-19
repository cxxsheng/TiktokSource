package com.bytedance.pitaya.api;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PTYDebugInfoProvider {
    public static final PTYDebugInfoProvider INSTANCE = new PTYDebugInfoProvider();
    public static IPTYDebugInfo LIZ;

    public final void registerDebugInfo(IPTYDebugInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LIZ = info;
    }
}
