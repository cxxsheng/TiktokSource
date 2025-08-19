package com.bytedance.ies.bullet.core.device;

import X.C1539920q4B;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.RomUtils;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes26.dex */
public final class UIUtils {
    public static final UIUtils INSTANCE = new UIUtils();
    public static float LIZ = -1.0f;
    public static final int LIZIZ = -1;
    public static final int LIZJ = -1;
    public static boolean LIZLLL;
    public static float LJ;

    public final void setCacheScale(float f) {
        LJ = f;
    }

    public final void setEnableCacheScale(boolean z) {
        LIZLLL = z;
    }

    public final int getScreenHeight(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.heightPixels;
    }

    public final int getScreenWidth(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.widthPixels;
    }

    public static int LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        if (resources == null) {
            resources = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
            Intrinsics.checkNotNullExpressionValue(resources, "getSystem()");
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public static boolean LIZ(Context context) throws Resources.NotFoundException {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "config_showNavigationBar", "bool", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            z = resources.getBoolean(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            z = false;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"qemu.hw.mainkeys"});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.String");
            str = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.dev.UIUtils", "chdevhanavbar", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (Intrinsics.areEqual(ProfileManager.VERSION, str)) {
            return false;
        }
        if (Intrinsics.areEqual("0", str)) {
            return true;
        }
        return z;
    }

    @JvmStatic
    public static final C1539920q4B LIZJ(Context context) {
        Display defaultDisplay;
        Point point;
        Intrinsics.checkNotNullParameter(context, "context");
        int iLJFF = LIZIZ;
        int iLJFF2 = LIZJ;
        if (iLJFF > 0 && iLJFF2 > 0 && iLJFF2 >= iLJFF) {
            return new C1539920q4B(iLJFF, iLJFF2);
        }
        try {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            point = new Point();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.dev.UIUtils", "getDisplayMetrics$anniex_release", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (defaultDisplay == null) {
            return new C1539920q4B(iLJFF, iLJFF2);
        }
        defaultDisplay.getRealSize(point);
        iLJFF = LJFF(point.x, context);
        iLJFF2 = LJFF(point.y, context);
        return new C1539920q4B(iLJFF, iLJFF2);
    }

    public final int LIZLLL(Context context) throws Resources.NotFoundException {
        int dimensionPixelSize;
        int screenHeight;
        WindowManager windowManager;
        Intrinsics.checkNotNullParameter(context, "context");
        if (((Boolean) RomUtils.LIZ.getValue()).booleanValue() && Settings.Global.getInt(context.getContentResolver(), "hide_gesture_line", 0) == 1) {
            return 0;
        }
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "navigation_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        Rect rect = new Rect();
        if (context instanceof Activity) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow()), rect);
            int iHeight = rect.height();
            try {
                if (context instanceof Activity) {
                    windowManager = ((Activity) context).getWindowManager();
                } else {
                    Object systemService = context.getSystemService("window");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                    windowManager = (WindowManager) systemService;
                }
                Intrinsics.checkNotNullExpressionValue(windowManager, "{\n            if (contex…r\n            }\n        }");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Display");
                    Intrinsics.checkNotNullExpressionValue(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "forName(\"android.view.Display\")");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getRealMetrics", DisplayMetrics.class), defaultDisplay, new Object[]{displayMetrics});
                    screenHeight = displayMetrics.heightPixels;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.dev.UIUtils", "gfuscrhe", "java/lang/Exception", ProfileManager.VERSION);
                    screenHeight = getScreenHeight(context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.bul.co.dev.UIUtils", "gfuscrhe", "java/lang/Exception", ProfileManager.VERSION);
                screenHeight = getScreenHeight(context);
            }
            return RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast((screenHeight - LJ(context)) - iHeight, 0), dimensionPixelSize);
        }
        if (!LIZ(context)) {
            return 0;
        }
        return dimensionPixelSize;
    }

    public final float dip2Px(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public final int px2dip(Context context, float f) {
        float f2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZLLL) {
            f2 = LJ;
        } else {
            f2 = context.getResources().getDisplayMetrics().density;
        }
        return (int) ((f / f2) + 0.5f);
    }

    @JvmStatic
    public static final int LIZIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ < 0.0f) {
            LIZ = context.getResources().getDisplayMetrics().density;
        }
        if (IConditionCallKt.enableDpToPxRoundToIntFix()) {
            return (int) ((i * LIZ) + 0.5f);
        }
        return MathKt__MathJVMKt.roundToInt((i * LIZ) + 0.5f);
    }

    @JvmStatic
    public static final int LJFF(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ < 0.0f) {
            LIZ = context.getResources().getDisplayMetrics().density;
        }
        return (int) ((i / LIZ) + 0.5f);
    }
}
