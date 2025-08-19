package com.ss.android.ugc.aweme.shortvideo.ui;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS25S2000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class RecordPermissionMob {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(458));

    public static void LJ() {
        Lazy lazy = LIZ;
        if (!((Keva) lazy.getValue()).getBoolean("storage", true)) {
            return;
        }
        ((Keva) lazy.getValue()).storeBoolean("storage", false);
    }

    public static void LIZLLL(Boolean bool) {
        CreativeMonitorExperiment.LJII("permission_toast_show", new ALambdaS143S1100000_18("storage", bool, 25));
    }

    public static String LIZ(String str) {
        if (((Keva) LIZ.getValue()).getBoolean(str, true)) {
            return "app_toast";
        }
        return "system_page";
    }

    public static void LIZIZ(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        CreativeMonitorExperiment.LJII("permission_toast_click", new ALambdaS25S2000000_18("storage", clickType, 2));
    }

    public static void LIZJ(String permissionResult) {
        Intrinsics.checkNotNullParameter(permissionResult, "permissionResult");
        CreativeMonitorExperiment.LJII("permission_toast_result", new ALambdaS25S2000000_18("storage", permissionResult, 3));
    }
}
