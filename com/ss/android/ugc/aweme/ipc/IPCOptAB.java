package com.ss.android.ugc.aweme.ipc;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ipc_opt")
/* loaded from: classes.dex */
public final class IPCOptAB {
    public static IPCOptConfig configCache;
    public static final IPCOptAB INSTANCE = new IPCOptAB();

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true, value = "default")
    public static final IPCOptConfig f45default = new IPCOptConfig();

    public final IPCOptConfig getDefault() {
        return f45default;
    }

    public final IPCOptConfig getConfig() {
        IPCOptConfig iPCOptConfig = configCache;
        if (iPCOptConfig != null) {
            Intrinsics.checkNotNull(iPCOptConfig, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ipc.IPCOptConfig");
            return iPCOptConfig;
        }
        return f45default;
    }

    public final boolean open() {
        return getConfig().getOpen();
    }

    public final boolean cacheDir() {
        if (open() && getConfig().getCacheDir()) {
            return true;
        }
        return false;
    }

    public final boolean cacheIMSI() {
        if (open() && getConfig().getCacheIMSI()) {
            return true;
        }
        return false;
    }

    public final boolean cacheScreenInfo() {
        if (open() && getConfig().getCacheScreenInfo()) {
            return true;
        }
        return false;
    }

    public final boolean cacheToolsScreenInfo() {
        if (open() && getConfig().getCacheToolsScreenInfo()) {
            return true;
        }
        return false;
    }

    public final void update() {
        IPCOptConfig iPCOptConfig;
        try {
            iPCOptConfig = (IPCOptConfig) ABManager.getInstance().getValueSafely(true, "ipc_opt", 31744, IPCOptConfig.class, f45default);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ip.ipc6", "u", "java/lang/Throwable", ProfileManager.VERSION);
            iPCOptConfig = f45default;
        }
        configCache = iPCOptConfig;
    }
}
