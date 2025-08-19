package com.ss.android.ugc.aweme.adaptation.singlecreation.util;

/* loaded from: classes2.dex */
public final class SingleCreativeCallScope<T> {
    public final boolean LIZ;
    public final CallResult<T> LIZIZ = new CallResult<>();

    public final CallResult<T> getCallResult() {
        return this.LIZIZ;
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public SingleCreativeCallScope(boolean z) {
        this.LIZ = z;
    }
}
