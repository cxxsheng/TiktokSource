package com.bytedance.im.core.internal.queue;

/* loaded from: classes37.dex */
public class CoderException extends Exception {
    public final int mErrorCode;

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public CoderException(int i) {
        this.mErrorCode = i;
    }
}
