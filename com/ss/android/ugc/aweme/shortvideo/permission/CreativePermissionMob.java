package com.ss.android.ugc.aweme.shortvideo.permission;

import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS10S3100000_16;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS23S2000000_16;
import kotlin.jvm.internal.ALambdaS37S2100000_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CreativePermissionMob {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(538));

    public static String LIZIZ(String str) {
        if (((Keva) LIZ.getValue()).getBoolean(str, true)) {
            return "app_toast";
        }
        return "system_page";
    }

    public static void LJII(String permissionType) {
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        Lazy lazy = LIZ;
        if (!((Keva) lazy.getValue()).getBoolean(permissionType, true)) {
            return;
        }
        ((Keva) lazy.getValue()).storeBoolean(permissionType, false);
    }

    public static void LIZLLL(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("tool_performance_permission_status", new ALambdaS141S1100000_16(context, str, 32));
    }

    public static void LJFF(String permissionType, String permissionResult) {
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        Intrinsics.checkNotNullParameter(permissionResult, "permissionResult");
        CreativeMonitorExperiment.LJII("permission_toast_result", new ALambdaS23S2000000_16(permissionType, permissionResult, 4));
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

    public static void LJ(String permissionType, String clickType, Map map) {
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        CreativeMonitorExperiment.LJII("permission_toast_click", new ALambdaS37S2100000_16(permissionType, clickType, (String) map, (Map<String, String>) 2));
    }

    public static void LJI(String permissionType, Boolean bool, Map map) {
        Intrinsics.checkNotNullParameter(permissionType, "permissionType");
        CreativeMonitorExperiment.LJII("permission_toast_show", new ALambdaS98S1200000_16(permissionType, (String) bool, (Boolean) map, (Map<String, String>) 10));
    }

    public static void LIZJ(FragmentActivity context, String enterFrom, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("layer_permission_page", new ALambdaS10S3100000_16(enterFrom, context, str2, str, 0));
    }
}
