package com.bytedance.android.xferrari.network;

import java.io.IOException;

/* loaded from: classes31.dex */
public class XQNetworkException extends IOException {
    public int internalErrorCode;
    public String message;
    public int statusCode;

    public int getInternalErrorCode() {
        return this.internalErrorCode;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public XQNetworkException(int i, int i2, String str) {
        this.statusCode = i;
        this.internalErrorCode = i2;
        this.message = str;
    }

    public XQNetworkException(int i, String str, String str2, Throwable th) {
        super(str2, th);
        this.statusCode = i;
        this.message = str;
    }
}
