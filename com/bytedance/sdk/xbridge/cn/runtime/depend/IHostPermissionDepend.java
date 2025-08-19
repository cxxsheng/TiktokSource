package com.bytedance.sdk.xbridge.cn.runtime.depend;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;

/* loaded from: classes5.dex */
public interface IHostPermissionDepend {
    boolean isPermissionAllGranted(Context context, String... strArr);

    void requestPermission(Activity activity, IBDXBridgeContext iBDXBridgeContext, String str, String[] strArr, OnPermissionCallback onPermissionCallback);
}
