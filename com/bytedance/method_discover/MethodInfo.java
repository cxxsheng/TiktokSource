package com.bytedance.method_discover;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class MethodInfo {
    public final int dexIndex;
    public final String dexName;
    public final String signatureName;

    public final int getDexIndex() {
        return this.dexIndex;
    }

    public final String getDexName() {
        return this.dexName;
    }

    public final String getSignatureName() {
        return this.signatureName;
    }

    public MethodInfo(String signatureName, String dexName, int i) {
        Intrinsics.checkNotNullParameter(signatureName, "signatureName");
        Intrinsics.checkNotNullParameter(dexName, "dexName");
        this.signatureName = signatureName;
        this.dexName = dexName;
        this.dexIndex = i;
    }
}
