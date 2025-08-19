package com.bytedance.android.xr.floating;

import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;

/* loaded from: classes31.dex */
public interface IXrFloatwindowService {
    IXrFloatWindow createXrFloatWindow(XrFloatingWindowParam xrFloatingWindowParam);

    boolean hasFloatWindowPermission();

    void requestFloatWindowPermission(PermissionRequestCallback permissionRequestCallback);
}
