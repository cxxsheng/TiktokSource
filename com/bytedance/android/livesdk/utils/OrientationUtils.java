package com.bytedance.android.livesdk.utils;

import X.C1155204Xb;
import X.C1621630sBy;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.provider.Settings;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class OrientationUtils {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new OrientationUtils();
    }

    @JvmStatic
    public static final int LIZIZ() {
        return LIZJ(1, false);
    }

    @JvmStatic
    public static final int LIZLLL() {
        if (PadConfigUtils.LIZJ()) {
            return 13;
        }
        if (C1155204Xb.LIZ.getValue().booleanValue()) {
            return 6;
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LJIIL() {
        Configuration configuration;
        Resources resourcesLJIJI = C1621630sBy.LJIJI();
        if (resourcesLJIJI == null || (configuration = resourcesLJIJI.getConfiguration()) == null || configuration.orientation != 2) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final int screenRotateType() {
        Integer value = new SettingKey<Integer>() { // from class: X.0BUK
        }.getValue();
        if (value != null) {
            int i = 1;
            if (value.intValue() != 1) {
                i = 2;
                if (value.intValue() != 2) {
                    return 0;
                }
            }
            return i;
        }
        return 0;
    }

    @JvmStatic
    public static final boolean isUIPhysicalLandscape() {
        int i;
        Configuration configuration;
        Configuration configuration2;
        Resources resourcesLJIJI = C1621630sBy.LJIJI();
        if (resourcesLJIJI != null && (configuration2 = resourcesLJIJI.getConfiguration()) != null) {
            i = configuration2.orientation;
        } else {
            i = 1;
        }
        if (PadConfigUtils.LIZJ()) {
            Resources resourcesLJIJI2 = C1621630sBy.LJIJI();
            if (resourcesLJIJI2 != null && (configuration = resourcesLJIJI2.getConfiguration()) != null && configuration.orientation == 2) {
                return true;
            }
            return false;
        }
        return LJII(i);
    }

    @JvmStatic
    public static final int LIZ() {
        WindowManager windowManager;
        Display defaultDisplay;
        Object systemService = C1621630sBy.LJI().getSystemService("window");
        Integer numValueOf = null;
        if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            numValueOf = Integer.valueOf(defaultDisplay.getRotation());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realOrientation:");
        sb.append(numValueOf);
        ALogger.d("OrientationUtils", StringBuilderCache.release(sb));
        if (numValueOf == null || numValueOf.intValue() == 0) {
            return 1;
        }
        if (numValueOf.intValue() == 1) {
            return 0;
        }
        if (numValueOf.intValue() == 2) {
            return 9;
        }
        if (numValueOf.intValue() != 3) {
            return 1;
        }
        return 8;
    }

    @JvmStatic
    public static final boolean LJI(Activity activity) {
        if (activity == null) {
            return false;
        }
        return LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity));
    }

    @JvmStatic
    public static final boolean LJIILIIL(int i) {
        if (PadConfigUtils.LIZJ()) {
            if (i == 2) {
                return true;
            }
            return false;
        }
        if (i == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJII(int i) {
        if (i != 0 && i != 8) {
            if (C1155204Xb.LIZ.getValue().booleanValue() && i == 6) {
                return true;
            }
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIIZ(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation", 0) != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIJJI(int i) {
        Configuration configuration;
        if (PadConfigUtils.LIZJ()) {
            Resources resourcesLJIJI = C1621630sBy.LJIJI();
            if (resourcesLJIJI == null || (configuration = resourcesLJIJI.getConfiguration()) == null || configuration.orientation != 2) {
                return false;
            }
            return true;
        }
        return LJII(i);
    }

    @JvmStatic
    public static final boolean LJ(int i) {
        if (PadConfigUtils.LIZJ()) {
            Context contextLJI = C1621630sBy.LJI();
            Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
            if (PadConfigUtils.LJ(contextLJI) || new SettingKey<Boolean>() { // from class: X.07zK
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                return false;
            }
            return LJIIJJI(i);
        }
        return LJII(i);
    }

    @Deprecated(message = "pad 兼容好像有问题")
    @JvmStatic
    public static final boolean LJIIIIZZ(Activity activity) {
        if (PadConfigUtils.LIZJ()) {
            PadConfigUtils.LIZJ();
        }
        if (PadConfigUtils.LIZJ()) {
            PadConfigUtils.LIZJ();
            return false;
        }
        if (activity != null && (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 0 || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 8)) {
            return true;
        }
        if (!C1155204Xb.LIZ.getValue().booleanValue() || activity == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) != 6) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final int LIZJ(int i, boolean z) {
        if ((!PadConfigUtils.LIZJ() || !z) && PadConfigUtils.LIZJ()) {
            PadConfigUtils.LIZJ();
            return 13;
        }
        return i;
    }

    @JvmStatic
    public static final boolean LJFF(int i, Boolean bool) {
        if (PadConfigUtils.LIZJ()) {
            Context contextLJI = C1621630sBy.LJI();
            Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
            if (PadConfigUtils.LJ(contextLJI)) {
                return false;
            }
            return Intrinsics.areEqual(bool, Boolean.FALSE);
        }
        return LJII(i);
    }

    @JvmStatic
    public static final boolean LJIIJ(Context context, Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!PadConfigUtils.LIZJ()) {
            if (newConfig.orientation == 2) {
                return true;
            }
            return false;
        }
        if (!PadConfigUtils.LJ(context) && newConfig.orientation == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final int getScreenOrientationLand4Game(Activity activity, boolean z, int i) {
        if ((screenRotateType() == 1 || screenRotateType() == 2) && activity != null) {
            if (!LJIIIZ(activity) || z || i != 8) {
                return 0;
            }
            return 8;
        }
        if (screenRotateType() == 0) {
            return 0;
        }
        return LIZLLL();
    }
}
