package com.bytedance.bdp.bdpbase.core;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpTopApiOptAB {
    public static final BdpTopApiOptAB INSTANCE = new BdpTopApiOptAB();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(224));

    @JvmStatic
    public static final boolean checkAppInstallOpt() {
        INSTANCE.getClass();
        return LIZ("check_app_install");
    }

    @JvmStatic
    public static final boolean getAppInfoSyncOpt() {
        INSTANCE.getClass();
        return LIZ("get_app_info_sync");
    }

    @JvmStatic
    public static final boolean getHostInfoSyncOpt() {
        INSTANCE.getClass();
        return LIZ("get_host_info_sync");
    }

    @JvmStatic
    public static final boolean getLaunchOptionsSyncOpt() {
        INSTANCE.getClass();
        return LIZ("get_launch_options_sync");
    }

    @JvmStatic
    public static final boolean getSettingOpt() {
        INSTANCE.getClass();
        return LIZ("get_settings");
    }

    @JvmStatic
    public static final boolean injectEnv() {
        INSTANCE.getClass();
        return LIZ("inject_env");
    }

    public static boolean LIZ(String str) {
        return ((JSONObject) LIZ.getValue()).optBoolean(str);
    }
}
