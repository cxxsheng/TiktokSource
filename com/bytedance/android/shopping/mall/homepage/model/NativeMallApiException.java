package com.bytedance.android.shopping.mall.homepage.model;

/* loaded from: classes7.dex */
public final class NativeMallApiException extends Exception {
    public final int statusCode;

    public final int getStatusCode() {
        return this.statusCode;
    }

    public NativeMallApiException(int i, String str) {
        super(str);
        this.statusCode = i;
    }
}
