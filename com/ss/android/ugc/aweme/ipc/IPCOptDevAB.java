package com.ss.android.ugc.aweme.ipc;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ipc_opt_dev")
/* loaded from: classes14.dex */
public final class IPCOptDevAB {
    public static final String OPT_CHECK_ACCESSIBILITY = "opt_check_accessibility";
    public static IPCOptDevConfig configCache;
    public static final IPCOptDevAB INSTANCE = new IPCOptDevAB();

    /* renamed from: default, reason: not valid java name */
    @Group(isDefault = true, value = "default")
    public static final IPCOptDevConfig f46default = new IPCOptDevConfig();

    public final IPCOptDevConfig getDefault() {
        return f46default;
    }

    public final boolean checkAccessibility() {
        return Keva.getRepo("ab_repo_cold_boot").getBoolean(OPT_CHECK_ACCESSIBILITY, false);
    }

    public final IPCOptDevConfig getConfig() {
        IPCOptDevConfig iPCOptDevConfig = configCache;
        if (iPCOptDevConfig != null) {
            Intrinsics.checkNotNull(iPCOptDevConfig, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ipc.IPCOptDevConfig");
            return iPCOptDevConfig;
        }
        return f46default;
    }

    public final boolean open() {
        return getConfig().getOpen();
    }

    private final void updateColdBootAB() {
        Keva.getRepo("ab_repo_cold_boot").storeBoolean(OPT_CHECK_ACCESSIBILITY, getConfig().getCheckAccessibility());
    }

    public final boolean cacheExternalStorageDir() {
        if (open() && getConfig().getExternalStorageDir()) {
            return true;
        }
        return false;
    }

    public final int displayFrameInvalidDuration() {
        if (open()) {
            return getConfig().getDisplayFrameInvalidDuration();
        }
        return -1;
    }

    public final boolean optReceiver() {
        if (open() && getConfig().getOptReceiver()) {
            return true;
        }
        return false;
    }

    public final boolean wifiScanAsync() {
        if (open() && getConfig().getWifiScanAsync()) {
            return true;
        }
        return false;
    }

    public final void update() {
        IPCOptDevConfig iPCOptDevConfig;
        try {
            iPCOptDevConfig = (IPCOptDevConfig) ABManager.getInstance().getValueSafely(true, "ipc_opt_dev", 31744, IPCOptDevConfig.class, f46default);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ip.ipc9", "u", "java/lang/Throwable", ProfileManager.VERSION);
            iPCOptDevConfig = f46default;
        }
        configCache = iPCOptDevConfig;
        updateColdBootAB();
    }
}
