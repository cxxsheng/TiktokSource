package com.bytedance.bdp.serviceapi.defaults.permission;

import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;

/* loaded from: classes30.dex */
public interface OnPermissionResultListener {
    void onPermissionNeverAsk(String[] strArr, int[] iArr, String[] strArr2);

    void onPermissionResult(String str, BdpPermissionResult.ResultType resultType);
}
