package com.bytedance.android.xr.xrsdk_api.base.user;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class XrUserActiveCallbackEmptyImpl implements IXrUserActiveCallback {
    @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserActiveCallback
    public final void LIZ(Throwable th) {
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.user.IXrUserActiveCallback
    public final void LIZIZ(Map<String, Long> lastActiveTimeMap) {
        Intrinsics.checkNotNullParameter(lastActiveTimeMap, "lastActiveTimeMap");
    }
}
