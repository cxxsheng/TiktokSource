package com.bytedance.map.api.exception;

/* loaded from: classes47.dex */
public class BDMapException extends Exception {
    public final String mCode;
    public final String mMessage;

    public String getCode() {
        return this.mCode;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.mMessage;
    }

    public BDMapException(String str, String str2) {
        this.mCode = str;
        this.mMessage = str2;
    }
}
