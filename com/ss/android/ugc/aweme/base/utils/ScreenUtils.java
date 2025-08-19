package com.ss.android.ugc.aweme.base.utils;

import X.C840820Wrt;
import Y.AObjectS336S0100000_49;
import Y.AObjectS526S0100000_49;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES10;
import android.opengl.GLES20;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Pair;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.common.ability.AppMonitorAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad.PadBaseAbilityServiceKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Locale;

/* loaded from: classes46.dex */
public class ScreenUtils {
    public static int mMaxTextureSizeBelowLollipop = -1;
    public static int mMaxTextureSizeForLollipop = -1;
    public static int navigationBarHeight = -1;
    public static int screenHeight = -1;
    public static int screenWidth = -1;
    public static int statusBarHeight = -1;

    public static void clearScreenCache() {
        screenWidth = -1;
        screenHeight = -1;
    }

    public static int getMaxTextureSize() {
        int i = getmMaxTextureSizeForLollipop();
        if (i <= 0) {
            return getScreenHeight();
        }
        return i;
    }

    public static int getMinScreenContentHeight() {
        return (getScreenHeight() - getStatusBarHeight()) - getNavigationBarHeight();
    }

    public static int getScreenWidth() {
        return getScreenWidth(C840820Wrt.LIZJ());
    }

    public static int[] getScreenSize() {
        DisplayMetrics displayMetrics = C840820Wrt.LIZJ().getResources().getDisplayMetrics();
        return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
    }

    public static int getmMaxTextureSizeBelowLollipop() {
        int i = mMaxTextureSizeBelowLollipop;
        if (i > 0) {
            return i;
        }
        int[] iArr = new int[1];
        GLES10.glGetIntegerv(3379, iArr, 0);
        int i2 = iArr[0];
        mMaxTextureSizeBelowLollipop = i2;
        return i2;
    }

    public static Bitmap captureScreenshot() {
        Activity currentActivity = AppMonitorAbility.LIZJ().getCurrentActivity();
        if (currentActivity == null) {
            return null;
        }
        int screenWidth2 = getScreenWidth(currentActivity);
        int screenHeight2 = getScreenHeight(currentActivity);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(currentActivity.getWindow());
        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setDrawingCacheEnabled(true);
        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.buildDrawingCache();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getDrawingCache(), 0, 0, screenWidth2, screenHeight2);
        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setDrawingCacheEnabled(false);
        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.destroyDrawingCache();
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static int getNavigationBarHeight() throws Resources.NotFoundException {
        int dimensionPixelSize;
        int i = navigationBarHeight;
        if (i != -1) {
            return i;
        }
        Resources resources = C840820Wrt.LIZJ().getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "navigation_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        navigationBarHeight = dimensionPixelSize;
        return dimensionPixelSize;
    }

    public static int getScreenHeight() {
        WindowManager windowManager = (WindowManager) C840820Wrt.LIZJ().getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            if (defaultDisplay == null) {
                return 0;
            }
            defaultDisplay.getSize(point);
            return point.y;
        }
        return C840820Wrt.LIZJ().getResources().getDisplayMetrics().heightPixels;
    }

    public static int getStatusBarHeight() throws Resources.NotFoundException {
        int dimensionPixelSize;
        int i = statusBarHeight;
        if (i != -1) {
            return i;
        }
        Resources resources = C840820Wrt.LIZJ().getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        statusBarHeight = dimensionPixelSize;
        return dimensionPixelSize;
    }

    public static boolean isOppoFoldDevice() {
        try {
            String str = Build.BRAND;
            if (StringUtils.isEmpty(str) || !str.toLowerCase(Locale.getDefault()).startsWith("oppo")) {
                String str2 = Build.MANUFACTURER;
                if (StringUtils.isEmpty(str2) || !str2.toLowerCase(Locale.getDefault()).startsWith("oppo")) {
                    return false;
                }
            }
            String str3 = Build.PRODUCT;
            if (StringUtils.isEmpty(str3) || !str3.toLowerCase(Locale.getDefault()).startsWith("peum00")) {
                String str4 = Build.MODEL;
                if (StringUtils.isEmpty(str4)) {
                    return false;
                }
                if (!str4.toLowerCase(Locale.getDefault()).startsWith("peum00")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ut.scr55", "isOppoFoldDevice", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static int getmMaxTextureSizeForLollipop() {
        int i = mMaxTextureSizeForLollipop;
        if (i > 0) {
            return i;
        }
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        int[] iArr = new int[2];
        EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12351, 12430, 12329, 0, 12352, 4, 12339, 1, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfig, new int[]{12375, 64, 12374, 64, 12344}, 0);
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
        int[] iArr2 = new int[1];
        GLES20.glGetIntegerv(3379, iArr2, 0);
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        EGL14.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
        EGL14.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
        EGL14.eglTerminate(eGLDisplayEglGetDisplay);
        int i2 = iArr2[0];
        mMaxTextureSizeForLollipop = i2;
        return i2;
    }

    public static int getScreenHeight(Context context) {
        int i = screenHeight;
        if (i > 0) {
            return i;
        }
        if (context == null) {
            return 0;
        }
        initScreenSize(context);
        int i2 = screenHeight;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static int getScreenWidth(Context context) {
        int i = screenWidth;
        if (i > 0) {
            return i;
        }
        if (context == null) {
            return 0;
        }
        initScreenSize(context);
        int i2 = screenWidth;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static int getWindowContentHeight(Activity activity) {
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), rect);
        return rect.height();
    }

    public static /* synthetic */ Pair lambda$getFixedScreenWidth$1(Context context) {
        return new Pair(Integer.valueOf(getScreenWidth(context)), Integer.valueOf(getScreenHeight(context)));
    }

    public static int getFixedScreenWidth(Context context) {
        Pair pair = (Pair) AwemePaasTargetUtilsKt.call(new AObjectS336S0100000_49(context, 1));
        int iIntValue = ((Integer) pair.first).intValue();
        int iIntValue2 = ((Integer) pair.second).intValue();
        if (!isOppoFoldDevice() && iIntValue > iIntValue2) {
            return iIntValue2;
        }
        return iIntValue;
    }

    public static int getScreenWidth2(Context context) {
        if (context == null) {
            return 0;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            if (i > i2) {
                i = i2;
            }
            if (i != 0) {
                return i;
            }
        }
        return getScreenWidth(context);
    }

    public static int getScreenWidthForFold(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                if (defaultDisplay == null) {
                    return 0;
                }
                defaultDisplay.getSize(point);
                return point.x;
            }
            return getScreenWidth(context);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.scr55", "getScreenWidthForFold", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static /* synthetic */ Pair lambda$getFixedScreenWidth$0(Context context) {
        int screenWidth2;
        if (ToolUtils.isHuaweiDevice()) {
            screenWidth2 = getScreenWidthForFold(context);
        } else {
            screenWidth2 = UIUtils.getScreenWidth(context);
        }
        return new Pair(Integer.valueOf(screenWidth2), Integer.valueOf(UIUtils.getScreenHeight(context)));
    }

    public static boolean checkDeviceHasNavigationBar(Context context) throws Resources.NotFoundException {
        boolean z;
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "config_showNavigationBar", "bool", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            z = resources.getBoolean(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            z = false;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            String str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"qemu.hw.mainkeys"});
            if (ProfileManager.VERSION.equals(str)) {
                return false;
            }
            if (!"0".equals(str)) {
                return z;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.scr55", "chdevhanavbar", "java/lang/Exception", ProfileManager.VERSION);
            return z;
        }
    }

    public static int getDynamicNavigationBarHeight(Activity activity) throws NumberFormatException {
        if (!hasNavigationBar(activity)) {
            return 0;
        }
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()));
        if (rootWindowInsets != null) {
            return rootWindowInsets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom;
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(activity.getResources(), "navigation_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return activity.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.R$dimen");
            return activity.getResources().getDimensionPixelSize(Integer.parseInt(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("navigation_bar_height").get(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance()).toString()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.scr55", "getDynamicNavigationBarHeight", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static int getFullScreenHeight(Context context) {
        WindowManager windowManager;
        if (context instanceof Activity) {
            windowManager = ((Activity) context).getWindowManager();
        } else {
            windowManager = (WindowManager) context.getSystemService("window");
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Display").getMethod("getRealMetrics", DisplayMetrics.class), defaultDisplay, new Object[]{displayMetrics});
            return displayMetrics.heightPixels;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.scr55", "gfuscrhe", "java/lang/Exception", ProfileManager.VERSION);
            int screenHeight2 = getScreenHeight(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return screenHeight2;
        }
    }

    public static int getNavigationBarHeight(Context context) {
        int i = navigationBarHeight;
        if (i != -1) {
            return i;
        }
        int dimensionPixelSize = 0;
        if (!checkDeviceHasNavigationBar(context)) {
            navigationBarHeight = 0;
            return 0;
        }
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "navigation_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        navigationBarHeight = dimensionPixelSize;
        return dimensionPixelSize;
    }

    public static boolean hasNavigationBar(Activity activity) {
        if (activity == null) {
            return false;
        }
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()));
        if (rootWindowInsets != null) {
            return rootWindowInsets.isVisible(WindowInsetsCompat.Type.navigationBars());
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics2);
        if (displayMetrics.heightPixels <= displayMetrics2.heightPixels && displayMetrics.widthPixels <= displayMetrics2.widthPixels) {
            return false;
        }
        return true;
    }

    public static void initScreenSize(Context context) {
        WindowManager windowManager;
        String simpleName;
        if (context == null) {
            return;
        }
        try {
            WindowManager windowManager2 = (WindowManager) context.getSystemService("window");
            if (windowManager2 != null) {
                Display defaultDisplay = windowManager2.getDefaultDisplay();
                Point point = new Point();
                if (defaultDisplay == null) {
                    return;
                }
                defaultDisplay.getRealSize(point);
                screenHeight = point.y;
                screenWidth = point.x;
            } else {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                screenHeight = displayMetrics.heightPixels;
                screenWidth = displayMetrics.widthPixels;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.scr55", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!PadBaseAbilityServiceKt.getPadBaseAbilityService().isPad()) {
            int screenWidth2 = getScreenWidth(context);
            int screenHeight2 = getScreenHeight(context);
            int rotation = 0;
            if (screenWidth2 > screenHeight2) {
                if (context instanceof Activity) {
                    windowManager = ((Activity) context).getWindowManager();
                } else {
                    windowManager = (WindowManager) context.getSystemService("window");
                }
                Display defaultDisplay2 = windowManager.getDefaultDisplay();
                if (defaultDisplay2 != null) {
                    rotation = defaultDisplay2.getRotation();
                }
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity == null) {
                    simpleName = "null";
                } else {
                    simpleName = topActivity.getClass().getSimpleName();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ScreenInfoLancet activity: ");
                sb.append(simpleName);
                sb.append(" width: ");
                sb.append(screenWidth2);
                sb.append(" height: ");
                sb.append(screenHeight2);
                sb.append(" rotation ");
                sb.append(rotation);
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ScreenInfoLancet width: ");
            sb2.append(screenWidth2);
            sb2.append(" height: ");
            sb2.append(screenHeight2);
            sb2.append("  rotation ");
            sb2.append(rotation);
            sb2.append(Log.getStackTraceString(new Throwable()));
            CrashlyticsWrapper.logExcludePoorDevice(4, null, StringBuilderCache.release(sb2));
        }
    }

    public static /* synthetic */ CallResult lambda$getFixedScreenWidth$2(Context context, CallScope callScope) {
        callScope.on(1, new AObjectS526S0100000_49(context, 1));
        return callScope.onDefault(new AObjectS526S0100000_49(context, 2));
    }

    public static void solidateHeight(View view, int i) {
        if (view.getLayoutParams().height != i) {
            view.getLayoutParams().height = i;
            view.requestLayout();
        }
    }
}
