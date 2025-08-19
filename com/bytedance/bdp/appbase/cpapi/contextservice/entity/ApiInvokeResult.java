package com.bytedance.bdp.appbase.cpapi.contextservice.entity;

/* loaded from: classes4.dex */
public final class ApiInvokeResult {
    public final boolean LIZ;
    public final ApiCallbackData LIZIZ;
    public static final Companion Companion = new Companion();
    public static final ApiInvokeResult NOT_HANDLE = new ApiInvokeResult(false, null);
    public static final ApiInvokeResult ASYNC_HANDLE = new ApiInvokeResult(true, null);

    public static final class Companion {
    }

    public final ApiCallbackData getSyncApiCallbackData() {
        return this.LIZIZ;
    }

    public final boolean isHandle() {
        return this.LIZ;
    }

    public ApiInvokeResult(boolean z, ApiCallbackData apiCallbackData) {
        this.LIZ = z;
        this.LIZIZ = apiCallbackData;
    }
}
