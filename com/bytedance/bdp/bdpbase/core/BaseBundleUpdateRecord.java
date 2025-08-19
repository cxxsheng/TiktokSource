package com.bytedance.bdp.bdpbase.core;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BaseBundleUpdateRecord {
    public static volatile long LIZ;
    public static final BaseBundleUpdateRecord INSTANCE = new BaseBundleUpdateRecord();
    public static volatile String LIZIZ = "";

    public final long getSendBundleUpdateTime() {
        return LIZ;
    }

    public final String getSendBundleUpdateVersion() {
        return LIZIZ;
    }

    public final void setSendBundleUpdateTime(long j) {
        LIZ = j;
    }

    public final void setSendBundleUpdateVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        LIZIZ = str;
    }
}
