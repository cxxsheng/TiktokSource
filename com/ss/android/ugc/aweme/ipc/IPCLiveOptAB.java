package com.ss.android.ugc.aweme.ipc;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ipc_live_opt")
/* loaded from: classes14.dex */
public final class IPCLiveOptAB {
    public static IPCLiveOptConfig configCache;
    public static final IPCLiveOptAB INSTANCE = new IPCLiveOptAB();

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true, value = "default")
    public static final IPCLiveOptConfig f44default = new IPCLiveOptConfig();

    public final IPCLiveOptConfig getDefault() {
        return f44default;
    }

    public final IPCLiveOptConfig getConfig() {
        IPCLiveOptConfig iPCLiveOptConfig = configCache;
        if (iPCLiveOptConfig != null) {
            Intrinsics.checkNotNull(iPCLiveOptConfig, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ipc.IPCLiveOptConfig");
            return iPCLiveOptConfig;
        }
        return f44default;
    }

    public final boolean open() {
        return getConfig().getOpen();
    }

    public final boolean optGetActiveNetwork() {
        if (open() && getConfig().getOptGetActiveNetwork()) {
            return true;
        }
        return false;
    }

    public final boolean optGetRequestedOrientation() {
        if (open() && getConfig().getOptGetRequestedOrientation()) {
            return true;
        }
        return false;
    }

    public final boolean optGetRunningProcesses() {
        if (open() && getConfig().getOptGetRunningProcesses()) {
            return true;
        }
        return false;
    }

    public final boolean optGetScreenInfo() {
        if (open() && getConfig().getOptGetScreenInfo()) {
            return true;
        }
        return false;
    }

    public final void update() {
        IPCLiveOptConfig iPCLiveOptConfig;
        try {
            iPCLiveOptConfig = (IPCLiveOptConfig) ABManager.getInstance().getValueSafely(true, "ipc_live_opt", 31744, IPCLiveOptConfig.class, f44default);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ip.ipc7", "u", "java/lang/Throwable", ProfileManager.VERSION);
            iPCLiveOptConfig = f44default;
        }
        configCache = iPCLiveOptConfig;
    }
}
