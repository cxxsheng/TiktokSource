package com.bytedance.ug.sdk.luckycat.api.depend;

import com.byted.mgl.merge.local.BuildConfig;

/* loaded from: classes40.dex */
public enum SDKResultCode {
    Unknown(-1),
    Success(1),
    NoPermission(10000),
    ArgumentError(10001),
    NoAccount(BuildConfig.VERSION_CODE),
    NotFound(10003),
    StoreError(10004),
    NoRequestPermissionInvoker(10005);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    SDKResultCode(int i) {
        this.value = i;
    }
}
