package com.ss.android.ugc.aweme.ipc;

import X.C887703Se;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ipc_net_opt")
/* loaded from: classes44.dex */
public final class NetInfoOptAB {
    public static NetInfoOptConfig configCache;
    public static final NetInfoOptAB INSTANCE = new NetInfoOptAB();

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true, value = "default")
    public static final NetInfoOptConfig f47default = new NetInfoOptConfig();

    public final NetInfoOptConfig getDefault() {
        return f47default;
    }

    public final NetInfoOptConfig getConfig() {
        NetInfoOptConfig netInfoOptConfig = configCache;
        if (netInfoOptConfig != null) {
            Intrinsics.checkNotNull(netInfoOptConfig, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ipc.NetInfoOptConfig");
            return netInfoOptConfig;
        }
        return f47default;
    }

    public final boolean invalidOnBackground() {
        return getConfig().getInvalidOnBackground();
    }

    public final int invalidOnNetChange() {
        return getConfig().getInvalidOnNetChange();
    }

    public final boolean open() {
        return getConfig().getOptNetworkInfo();
    }

    public final boolean optNetworkErrorFallback() {
        return getConfig().getOptNetworkErrorFallback();
    }

    public final int regularUpdate() {
        return getConfig().getRegularUpdate();
    }

    public final boolean supportSubProcess() {
        return getConfig().getSupportSubProcess();
    }

    public final void update() {
        NetInfoOptConfig netInfoOptConfig;
        try {
            IABParcelWrapperService.LIZ.getClass();
            IABParcelWrapperService iABParcelWrapperServiceLIZ = C887703Se.LIZ();
            NetInfoOptConfig netInfoOptConfig2 = f47default;
            netInfoOptConfig = (NetInfoOptConfig) iABParcelWrapperServiceLIZ.LIZ(NetInfoOptAB.class, NetInfoOptConfig.class, netInfoOptConfig2, false);
            if (netInfoOptConfig == null) {
                netInfoOptConfig = (NetInfoOptConfig) ABManager.getInstance().getValueSafely(true, "ipc_net_opt", 31744, NetInfoOptConfig.class, netInfoOptConfig2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ip.net66", "u", "java/lang/Throwable", ProfileManager.VERSION);
            netInfoOptConfig = f47default;
        }
        configCache = netInfoOptConfig;
    }
}
