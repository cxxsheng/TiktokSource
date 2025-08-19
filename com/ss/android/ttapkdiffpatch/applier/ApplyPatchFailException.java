package com.ss.android.ttapkdiffpatch.applier;

/* loaded from: classes41.dex */
public class ApplyPatchFailException extends Exception {
    public final int mErrorCode;

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public ApplyPatchFailException(int i, String str) {
        super(str);
        this.mErrorCode = i;
    }

    public ApplyPatchFailException(int i, Throwable th) {
        super(th);
        this.mErrorCode = i;
    }
}
