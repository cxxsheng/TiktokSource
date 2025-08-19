package com.ss.android.ugc.aweme.services;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCLoraServiceImplKt {
    public static final int toModelUserType(String str) {
        if (Intrinsics.areEqual(str, "female")) {
            return 0;
        }
        if (Intrinsics.areEqual(str, "male")) {
            return 1;
        }
        return -1;
    }
}
