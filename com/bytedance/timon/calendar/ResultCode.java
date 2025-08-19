package com.bytedance.timon.calendar;

import com.byted.mgl.merge.local.BuildConfig;

/* loaded from: classes39.dex */
public enum ResultCode {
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

    ResultCode(int i) {
        this.value = i;
    }
}
