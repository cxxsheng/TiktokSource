package com.lynx.tasm.resourceprovider;

/* loaded from: classes26.dex */
public final class LynxResourceResponse<T> {
    public T data;
    public Throwable error;
    public ResponseState state;

    public enum ResponseState {
        FAILED,
        SUCCESS
    }

    public T getData() {
        return this.data;
    }

    public Throwable getError() {
        return this.error;
    }

    public ResponseState getState() {
        return this.state;
    }

    public static LynxResourceResponse onFailed(Throwable th) {
        LynxResourceResponse lynxResourceResponse = new LynxResourceResponse();
        lynxResourceResponse.state = ResponseState.FAILED;
        lynxResourceResponse.error = th;
        return lynxResourceResponse;
    }

    public static <T> LynxResourceResponse<T> onSuccess(T t2) {
        LynxResourceResponse<T> lynxResourceResponse = new LynxResourceResponse<>();
        lynxResourceResponse.state = ResponseState.SUCCESS;
        lynxResourceResponse.data = t2;
        return lynxResourceResponse;
    }
}
