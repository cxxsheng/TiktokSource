package com.bytedance.timon.permission.storage.constant;

import com.byted.mgl.merge.local.BuildConfig;

/* loaded from: classes5.dex */
public enum ResultCode {
    RESULT_OK(-1),
    Unknown(1),
    NoPermission(10000),
    DeniedPermission(10001),
    DeniedDialog(BuildConfig.VERSION_CODE),
    GrantDialog(10003),
    ArgumentError(10004),
    CreateSaveUriError(10005);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ResultCode(int i) {
        this.value = i;
    }
}
