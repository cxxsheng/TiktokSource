package com.bytedance.timon.calendar;

/* loaded from: classes19.dex */
public interface PermissionRequestHandler {
    void onPermissionDenied();

    void onPermissionGranted(String[] strArr);
}
