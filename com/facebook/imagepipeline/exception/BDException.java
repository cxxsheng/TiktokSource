package com.facebook.imagepipeline.exception;

import X.InterfaceC1886990z5y;

/* loaded from: classes32.dex */
public class BDException extends IllegalStateException implements InterfaceC1886990z5y {
    public final int mErrorCode;
    public final String mErrorMessage;

    public int getErrorCode() {
        return this.mErrorCode;
    }

    @Override // X.InterfaceC1886990z5y
    public String getErrorMessage() {
        return this.mErrorMessage;
    }

    public BDException(int i, String str) {
        super(str);
        this.mErrorCode = i;
        this.mErrorMessage = str;
    }

    public BDException(int i, String str, Throwable th) {
        super(str, th);
        this.mErrorCode = i;
        this.mErrorMessage = str;
    }
}
