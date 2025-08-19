package com.bytedance.ies.android.base.runtime.depend;

import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.bytedance.android.ad.sdk.api.permission.IAdPermissionDepend", imports = {}))
/* loaded from: classes5.dex */
public interface IPermissionRequestCallback {
    void onPermissionsGrant(String[] strArr);
}
