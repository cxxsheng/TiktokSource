package com.ss.android.ugc.aweme.ipc;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ipc_net_opt_plus")
/* loaded from: classes.dex */
public final class NetInfoOptPlusAB {
    public static NetInfoOptPlusConfig configCache;
    public static final NetInfoOptPlusAB INSTANCE = new NetInfoOptPlusAB();

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true, value = "default")
    public static final NetInfoOptPlusConfig f48default = new NetInfoOptPlusConfig();

    public final NetInfoOptPlusConfig getDefault() {
        return f48default;
    }

    public final boolean enableLog() {
        return getConfig().getEnableLog();
    }

    public final boolean enhanceNoNetJudge() {
        return getConfig().getEnhanceNoNetJudge();
    }

    public final NetInfoOptPlusConfig getConfig() {
        NetInfoOptPlusConfig netInfoOptPlusConfig = configCache;
        if (netInfoOptPlusConfig != null) {
            Intrinsics.checkNotNull(netInfoOptPlusConfig, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ipc.NetInfoOptPlusConfig");
            return netInfoOptPlusConfig;
        }
        return f48default;
    }

    public final int invalidOnUserTouch() {
        return getConfig().getInvalidOnUserTouch();
    }

    public final void update() {
        NetInfoOptPlusConfig netInfoOptPlusConfig;
        try {
            netInfoOptPlusConfig = (NetInfoOptPlusConfig) ABManager.getInstance().getValueSafely(true, "ipc_net_opt_plus", 31744, NetInfoOptPlusConfig.class, f48default);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ip.net60", "u", "java/lang/Throwable", ProfileManager.VERSION);
            netInfoOptPlusConfig = f48default;
        }
        configCache = netInfoOptPlusConfig;
    }
}
