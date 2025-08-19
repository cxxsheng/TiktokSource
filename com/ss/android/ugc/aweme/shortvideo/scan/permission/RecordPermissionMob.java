package com.ss.android.ugc.aweme.shortvideo.scan.permission;

import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS23S2000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordPermissionMob {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(571));

    public static String LIZIZ(String str) {
        if (((Keva) LIZ.getValue()).getBoolean(str, true)) {
            return "app_toast";
        }
        return "system_page";
    }

    public static void LJ(String permissionType) {
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        Lazy lazy = LIZ;
        if (!((Keva) lazy.getValue()).getBoolean(permissionType, true)) {
            return;
        }
        ((Keva) lazy.getValue()).storeBoolean(permissionType, false);
    }

    public static void LIZJ(String permissionType, String clickType) {
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        CreativeMonitorExperiment.LJII("permission_toast_click", new ALambdaS23S2000000_16(permissionType, clickType, 7));
    }

    public static void LIZLLL(String permissionType, String permissionResult) {
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        Intrinsics.checkNotNullParameter(permissionResult, "permissionResult");
        CreativeMonitorExperiment.LJII("permission_toast_result", new ALambdaS23S2000000_16(permissionType, permissionResult, 8));
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, Context context) {
        int i = Build.VERSION.SDK_INT;
        String str = ProfileManager.VERSION;
        if (i >= 33) {
            if (ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_IMAGES") != 0 && ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_VIDEO") != 0) {
                if (i >= 34 && ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0) {
                    eventMapBuilder.appendParam("storage", "2");
                    return;
                }
            } else {
                eventMapBuilder.appendParam("storage", ProfileManager.VERSION);
                return;
            }
        }
        if (!CreativePermissionManager.LJIIIIZZ(1, context)) {
            str = "0";
        }
        eventMapBuilder.appendParam("storage", str);
    }
}
