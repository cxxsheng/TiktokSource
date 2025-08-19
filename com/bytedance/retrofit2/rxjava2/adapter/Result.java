package com.bytedance.retrofit2.rxjava2.adapter;

import com.bytedance.retrofit2.SsResponse;

/* loaded from: classes27.dex */
public final class Result<T> {
    public final Throwable error;
    public final SsResponse<T> response;

    public Throwable error() {
        return this.error;
    }

    public SsResponse<T> response() {
        return this.response;
    }

    public boolean isError() {
        if (this.error != null) {
            return true;
        }
        return false;
    }

    public static <T> Result<T> error(Throwable th) {
        if (th != null) {
            return new Result<>(null, th);
        }
        throw new NullPointerException("error == null");
    }

    public static <T> Result<T> response(SsResponse<T> ssResponse) {
        if (ssResponse != null) {
            return new Result<>(ssResponse, null);
        }
        throw new NullPointerException("response == null");
    }

    public Result(SsResponse<T> ssResponse, Throwable th) {
        this.response = ssResponse;
        this.error = th;
    }
}
