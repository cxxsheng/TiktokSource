package com.bytedance.sdk.xbridge.cn.auth;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.XBridge;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XBridgeAuthRecoveryManager {
    public static final XBridgeAuthRecoveryManager INSTANCE = new XBridgeAuthRecoveryManager();
    public static Long LIZ;
    public static XBridgeRecoveryConfigProvider LIZIZ;

    public final void setConfigProvider(XBridgeRecoveryConfigProvider configProvider) {
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XBridgeAuthRecoveryManager.setConfigProvider: configProvider=");
        sb.append(configProvider.getClass().getName());
        XBridge.LIZ(StringBuilderCache.release(sb));
        LIZIZ = configProvider;
        if (LIZ == null) {
            LIZ = Long.valueOf(System.currentTimeMillis());
        }
    }
}
