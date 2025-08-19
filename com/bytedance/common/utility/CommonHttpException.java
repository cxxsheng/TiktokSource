package com.bytedance.common.utility;

/* loaded from: classes3.dex */
public class CommonHttpException extends Exception {
    public int mResponseCode;

    public int getResponseCode() {
        return this.mResponseCode;
    }

    public CommonHttpException(int i, String str) {
        super(str);
        this.mResponseCode = i;
    }
}
