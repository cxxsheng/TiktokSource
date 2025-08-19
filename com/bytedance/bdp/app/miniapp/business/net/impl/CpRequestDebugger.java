package com.bytedance.bdp.app.miniapp.business.net.impl;

import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.tt.miniapp.util.ChannelUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

/* loaded from: classes43.dex */
public final class CpRequestDebugger {
    public static final CpRequestDebugger INSTANCE = new CpRequestDebugger();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(183));
    public static final ArrayList<String> LIZIZ = new ArrayList<>();

    public final List<String> getCaptureCpRequests() {
        return LIZIZ;
    }

    public static SharedPreferences LIZ() {
        return (SharedPreferences) LIZ.getValue();
    }

    public final void clearCaptureCpRequest() {
        synchronized (this) {
            LIZIZ.clear();
        }
    }

    public static int LIZIZ() {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return -1;
        }
        return LIZ().getInt("is_inner", -1);
    }

    public final int getNetLib() {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return -1;
        }
        return LIZ().getInt("net_lib", -1);
    }

    public final boolean isGlobalAddBdpCommonParams() {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return false;
        }
        return LIZ().getBoolean("global_bdp_common_params", false);
    }

    public final boolean isGlobalAddHostCommonParams() {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return false;
        }
        return LIZ().getBoolean("global_host_common_params", false);
    }

    public final boolean isGlobalAddHostDomainCookie() {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return false;
        }
        return LIZ().getBoolean("global_host_domain_cookie", false);
    }

    public final boolean isGlobalAddHostLoginCookie() {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return false;
        }
        return LIZ().getBoolean("global_host_login_cookie", false);
    }

    public final boolean isGlobalCaptureRequest() {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return false;
        }
        return LIZ().getBoolean("global_capture_request", false);
    }

    public final boolean isGlobalIpcMainRequest() {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return false;
        }
        return LIZ().getBoolean("global_ipc_main_request", false);
    }

    public static void LIZJ(int i) {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return;
        }
        LIZ().edit().putInt("is_inner", i).apply();
    }

    public final void setGlobalAddBdpCommonParams(boolean z) {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return;
        }
        LIZ().edit().putBoolean("global_bdp_common_params", z).apply();
    }

    public final void setGlobalAddDomainCookie(boolean z) {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return;
        }
        LIZ().edit().putBoolean("global_host_domain_cookie", z).apply();
    }

    public final void setGlobalAddHostCommonParams(boolean z) {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return;
        }
        LIZ().edit().putBoolean("global_host_common_params", z).apply();
    }

    public final void setGlobalAddHostLoginCookie(boolean z) {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return;
        }
        LIZ().edit().putBoolean("global_host_login_cookie", z).apply();
    }

    public final void setGlobalCaptureRequest(boolean z) {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return;
        }
        LIZ().edit().putBoolean("global_capture_request", z).apply();
    }

    public final void setGlobalIpcMainRequest(boolean z) {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return;
        }
        LIZ().edit().putBoolean("global_ipc_main_request", z).apply();
    }

    public final void setNetLib(int i) {
        if (!DebugUtil.debug() && !ChannelUtil.isLocalTest()) {
            return;
        }
        LIZ().edit().putInt("net_lib", i).apply();
    }
}
