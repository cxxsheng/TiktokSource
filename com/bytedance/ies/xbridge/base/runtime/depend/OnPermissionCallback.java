package com.bytedance.ies.xbridge.base.runtime.depend;

import java.util.Map;

/* loaded from: classes5.dex */
public interface OnPermissionCallback {
    void onResult(boolean z, Map<String, ? extends PermissionState> map);
}
