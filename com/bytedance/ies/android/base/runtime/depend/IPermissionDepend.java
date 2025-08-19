package com.bytedance.ies.android.base.runtime.depend;

import android.app.Activity;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.bytedance.android.ad.sdk.api.permission.IAdPermissionDepend", imports = {}))
/* loaded from: classes5.dex */
public interface IPermissionDepend {
    boolean requestPermission(Activity activity, IPermissionRequestCallback iPermissionRequestCallback, String... strArr);
}
