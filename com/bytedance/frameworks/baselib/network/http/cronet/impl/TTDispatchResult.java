package com.bytedance.frameworks.baselib.network.http.cronet.impl;

import android.text.TextUtils;

/* loaded from: classes3.dex */
public class TTDispatchResult {
    public final String LIZ;

    public enum DispatchState {
        SUCCESS,
        INVALID_ORIGIN_URL,
        CRONET_NOT_INIT,
        TIMEOUT,
        INVALID_FINAL_URL,
        WRONG_FORMAT,
        OKHTTP_DISPATCH_FAILED,
        NOT_REACHED
    }

    public String getFinalUrl() {
        return this.LIZ;
    }

    public TTDispatchResult(String str) {
        this.LIZ = str;
    }

    public TTDispatchResult(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        TextUtils.isEmpty(str2);
        TextUtils.isEmpty(str3);
        TextUtils.isEmpty(str4);
    }
}
