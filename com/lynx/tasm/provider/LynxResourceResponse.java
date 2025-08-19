package com.lynx.tasm.provider;

/* loaded from: classes26.dex */
public class LynxResourceResponse<T> {
    public int mCode;
    public T mData;
    public Throwable mError;

    public int getCode() {
        return this.mCode;
    }

    public T getData() {
        return this.mData;
    }

    public Throwable getError() {
        return this.mError;
    }

    public boolean success() {
        if (this.mData != null) {
            return true;
        }
        return false;
    }

    public LynxResourceResponse(T t2) {
        this.mData = t2;
    }

    public static <T> LynxResourceResponse<T> success(T t2) {
        LynxResourceResponse<T> lynxResourceResponse = new LynxResourceResponse<>(t2);
        lynxResourceResponse.mCode = 0;
        return lynxResourceResponse;
    }

    public LynxResourceResponse(int i, Throwable th) {
        this.mCode = i;
        this.mError = th;
    }

    public static LynxResourceResponse failed(int i, Throwable th) {
        return new LynxResourceResponse(i, th);
    }
}
