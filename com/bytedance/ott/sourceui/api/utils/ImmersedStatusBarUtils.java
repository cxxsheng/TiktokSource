package com.bytedance.ott.sourceui.api.utils;

import X.C0XNL;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class ImmersedStatusBarUtils {
    public static final ImmersedStatusBarUtils INSTANCE = new ImmersedStatusBarUtils();
    public static final int STATUS_BAR_ALPHA_20 = 51;
    public static boolean sIsInited;
    public static boolean sIsMiui;
    public static Field sMeizuDarkFlag;
    public static Field sMeizuFlags;
    public static Field sMiuiDarkMode;
    public static Method sSetExtraFlags;

    public final void ImmersedStatusBarUtils() {
    }

    public final int calculateStatusColor(int i, int i2) {
        float f = 1.0f - (i2 / 255.0f);
        return ((int) (((i & 255) * f) + 0.5d)) | (((int) ((((i >> 16) & 255) * f) + 0.5d)) << 16) | ViewCompat.MEASURED_STATE_MASK | (((int) ((((i >> 8) & 255) * f) + 0.5d)) << 8);
    }

    public final boolean canUseTransparentStateBar() {
        return true;
    }

    public final boolean getSIsInited() {
        return sIsInited;
    }

    public final boolean getSIsMiui() {
        return sIsMiui;
    }

    public final int getSTATUS_BAR_ALPHA_20() {
        return STATUS_BAR_ALPHA_20;
    }

    private final int getNormalSystemUiFlags() {
        if (canUseTransparentStateBar()) {
            return OpenOptimizeTakePhotoMaxH.OPTION_H;
        }
        return 256;
    }

    public final boolean isFlyme() {
        try {
            if (!StringsKt__StringsJVMKt.equals("flyme", Build.USER, true)) {
                String str = Build.DISPLAY;
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                Intrinsics.checkExpressionValueIsNotNull(str, "Build.DISPLAY");
                String lowerCase = str.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                if (!StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "flyme", false, 2, (Object) null)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "isFlyme", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final boolean isMiui() {
        if (!sIsInited) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build") != null) {
                    sIsMiui = true;
                    sIsInited = true;
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "ismiu", "java/lang/Exception", ProfileManager.VERSION);
            }
            sIsInited = true;
        }
        return sIsMiui;
    }

    public final void setSIsInited(boolean z) {
        sIsInited = z;
    }

    public final void setSIsMiui(boolean z) {
        sIsMiui = z;
    }

    /* loaded from: classes12.dex */
    public static final class ImmerseStatusBarView extends View {
        public boolean com_bytedance_ott_sourceui_api_utils_ImmersedStatusBarUtils$ImmerseStatusBarView__onTouchEvent$___twin___(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_bytedance_ott_sourceui_api_utils_ImmersedStatusBarUtils$ImmerseStatusBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        public ImmerseStatusBarView(Context context) {
            super(context);
        }

        public ImmerseStatusBarView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public static boolean com_bytedance_ott_sourceui_api_utils_ImmersedStatusBarUtils$ImmerseStatusBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ImmerseStatusBarView immerseStatusBarView, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(immerseStatusBarView.com_bytedance_ott_sourceui_api_utils_ImmersedStatusBarUtils$ImmerseStatusBarView__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, immerseStatusBarView);
                        return zBooleanValue;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.ImmersedStatusBarUtils$ImmerseStatusBarView", "com_bytedance_ott_sourceui_api_utils_ImmersedStatusBarUtils$ImmerseStatusBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        public ImmerseStatusBarView(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
        }
    }

    public final void disableImmersiveMode(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, Integer.MIN_VALUE);
        }
    }

    public final void enableImmersiveMode(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        }
    }

    public final void enableTranslucentMode(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 67108864);
        }
    }

    public final void setStatusBarTransparentAdjustTextColorWithDefaultBaseColor(Window window) {
        if (window != null) {
            setStatusBarTransparentAdjustTextColor(window, -1);
        }
    }

    private final void enableTransparentStatusBar(Activity activity) {
        if (activity != null) {
            enableTransparentStatusBar(activity.getWindow());
        }
    }

    public final void disableImmersiveMode(Activity activity) {
        if (activity != null) {
            disableImmersiveMode(activity.getWindow());
        }
    }

    public final void enableImmersiveMode(Activity activity) {
        if (activity != null) {
            enableImmersiveMode(activity.getWindow());
        }
    }

    public final void enableTranslucentMode(Activity activity) {
        if (activity != null) {
            enableTranslucentMode(activity.getWindow());
        }
    }

    public final int getCurrentStatusBarColor(Activity activity) {
        Window window;
        if (activity == null || (window = activity.getWindow()) == null) {
            return -1;
        }
        return window.getStatusBarColor();
    }

    public final void setFitsSystemWindows(View view) {
        if (view != null) {
            ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.bytedance.ott.sourceui.api.utils.ImmersedStatusBarUtils.setFitsSystemWindows.1
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                    if (view2 != null) {
                        if (windowInsetsCompat.getSystemWindowInsetTop() != 0) {
                            windowInsetsCompat = windowInsetsCompat.replaceSystemWindowInsets(windowInsetsCompat.getSystemWindowInsetLeft(), 0, windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom());
                            Intrinsics.checkExpressionValueIsNotNull(windowInsetsCompat, "insets.replaceSystemWind…                        )");
                        }
                        return ViewCompat.onApplyWindowInsets(view2, windowInsetsCompat);
                    }
                    return null;
                }
            });
            ViewCompat.setFitsSystemWindows(view, true);
        }
    }

    public final void setStatusBarDarkMode(Activity activity) {
        if (activity != null) {
            setStatusBarDarkMode(activity.getWindow());
        }
    }

    public final void setStatusBarLightMode(Activity activity) {
        if (activity != null) {
            setStatusBarLightMode(activity.getWindow());
        }
    }

    public final void setStatusBarTransparentAdjustTextColorWithDefaultBaseColor(Activity activity) {
        if (activity != null) {
            setStatusBarTransparentAdjustTextColorWithDefaultBaseColor(activity.getWindow());
        }
    }

    public final void adjustEnterFullScreen(Activity activity) {
        if (activity != null) {
            try {
                Window window = activity.getWindow();
                if (window != null) {
                    enterFullScreenForJellyBean(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "adjustEnterFullScreen", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void adjustMaterialTheme(Activity activity) {
        if (activity != null) {
            if (canUseTransparentStateBar()) {
                enableTransparentStatusBar(activity);
            } else {
                SystemUiUtils.INSTANCE.appendSystemUiFlags(activity, 256);
            }
        }
    }

    public final void enterFullScreen(Activity activity) {
        if (activity != null) {
            try {
                Window window = activity.getWindow();
                if (window != null) {
                    enterFullScreenForJellyBean(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "enfuscr", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void enterFullScreenHideNavigation(Activity activity) {
        if (activity != null) {
            try {
                Window window = activity.getWindow();
                if (window != null) {
                    enterFullScreenForJellyBean(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "enterFullScreenHideNavigation", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void exitFullScreen(Activity activity) {
        if (activity != null) {
            try {
                Window window = activity.getWindow();
                if (window != null) {
                    exitFullScreenForJellyBean(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), false);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "exitFullScreen", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final boolean hasWindowFullscreenFlag(Window window) {
        if (window != null && window.getAttributes() != null && (window.getAttributes().flags & 1024) == 1024) {
            return true;
        }
        return false;
    }

    public final void disableLayoutFullscreen(Activity activity) {
        if (activity != null) {
            try {
                Window window = activity.getWindow();
                if (window != null && isLayoutFullscreen(activity)) {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                    Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, BitOperationUtils.INSTANCE.clearFlag(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView), 1024));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "disableLayoutFullscreen", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void enableTransparentStatusBar(Window window) {
        if (window != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
                window.setStatusBarColor(0);
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) | getNormalSystemUiFlags());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "enableTransparentStatusBar", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void enterFullScreen(Dialog dialog) {
        if (dialog != null) {
            try {
                Window window = dialog.getWindow();
                if (window != null) {
                    enterFullScreenForJellyBean(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "enfuscr", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final boolean isLayoutFullscreen(Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            BitOperationUtils bitOperationUtils = BitOperationUtils.INSTANCE;
            Window window = activity.getWindow();
            Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "activity.window.decorView");
            if (!bitOperationUtils.hasFlag(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView), 1024)) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "isLayoutFullscreen", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void setStatusBarDarkMode(Window window) {
        if (window != null) {
            try {
                Intrinsics.checkExpressionValueIsNotNull(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), "window.decorView");
                SystemUiUtils.INSTANCE.clearSystemUiFlags(window, 8192);
                setMiuiStatusBarLightMode(window, false);
                setFlymeStatusBarLightMode(window, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "sestabardarmod1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void setStatusBarLightMode(Window window) {
        if (window != null) {
            try {
                Intrinsics.checkExpressionValueIsNotNull(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), "window.decorView");
                SystemUiUtils.INSTANCE.appendSystemUiFlags(window, 9216);
                setMiuiStatusBarLightMode(window, true);
                setFlymeStatusBarLightMode(window, true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "setStatusBarLightMode", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final boolean isLightColor(int i) {
        try {
            if (1.0d - ((((Color.red(i) * 0.299d) + (Color.green(i) * 0.587d)) + (Color.blue(i) * 0.114d)) / 255.0d) >= 0.22d) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "isLightColor", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void adjustStatusBarTextColorBasedOnStatusColor(Window window, int i) {
        if (window != null) {
            if (isLightColor(i)) {
                setStatusBarLightMode(window);
            } else {
                setStatusBarDarkMode(window);
            }
        }
    }

    public final void setStatusBarColor(Window window, int i) {
        if (window != null && window.getStatusBarColor() != i) {
            window.setStatusBarColor(i);
        }
    }

    public final void setStatusBarColorAdjustTextColor(Window window, int i) {
        if (window != null) {
            setStatusBarColor(window, i);
            adjustStatusBarTextColorBasedOnStatusColor(window, i);
        }
    }

    public final void setStatusBarTransparentAdjustTextColor(Window window, int i) {
        if (window != null) {
            setStatusBarColor(window, 0);
            adjustStatusBarTextColorBasedOnStatusColor(window, i);
        }
    }

    public final void adjustStatusBarTextColorBasedOnStatusColor(Activity activity, int i) {
        if (activity != null) {
            adjustStatusBarTextColorBasedOnStatusColor(activity.getWindow(), i);
        }
    }

    public final void setDarkNavigationBarColor(Window window, int i) {
        if (Build.VERSION.SDK_INT >= 27) {
            SystemUiUtils.INSTANCE.clearSystemUiFlags(window, 16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
        }
    }

    public final void setLightNavigationBarColor(Window window, int i) {
        if (Build.VERSION.SDK_INT >= 27) {
            SystemUiUtils.INSTANCE.appendSystemUiFlags(window, 16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
        }
    }

    public final void setStatusBarColor(Activity activity, int i) {
        if (activity != null) {
            setStatusBarColor(activity.getWindow(), i);
        }
    }

    public final void setStatusBarColorAdjustTextColor(Activity activity, int i) {
        if (activity != null) {
            setStatusBarColorAdjustTextColor(activity.getWindow(), i);
        }
    }

    public final void setStatusBarTransparentAdjustTextColor(Activity activity, int i) {
        if (activity != null) {
            setStatusBarTransparentAdjustTextColor(activity.getWindow(), i);
        }
    }

    private final boolean setFlymeStatusBarLightMode(Window window, boolean z) {
        int i;
        if (window == null) {
            return false;
        }
        try {
            if (!isFlyme()) {
                return false;
            }
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (sMeizuDarkFlag == null) {
                    Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                    sMeizuDarkFlag = declaredField;
                    if (declaredField == null) {
                        Intrinsics.throwNpe();
                    }
                    declaredField.setAccessible(true);
                }
                if (sMeizuFlags == null) {
                    Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                    sMeizuFlags = declaredField2;
                    if (declaredField2 == null) {
                        Intrinsics.throwNpe();
                    }
                    declaredField2.setAccessible(true);
                }
                Field field = sMeizuDarkFlag;
                if (field == null) {
                    Intrinsics.throwNpe();
                }
                int i2 = field.getInt(null);
                Field field2 = sMeizuFlags;
                if (field2 == null) {
                    Intrinsics.throwNpe();
                }
                int i3 = field2.getInt(attributes);
                if (z) {
                    i = i3 | i2;
                } else {
                    i = i3 & (~i2);
                }
                Field field3 = sMeizuFlags;
                if (field3 == null) {
                    Intrinsics.throwNpe();
                }
                field3.setInt(attributes, i);
                window.setAttributes(attributes);
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.ut.imm8", "seflystabarligmod1", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "seflystabarligmod1", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    private final boolean setMiuiStatusBarLightMode(Window window, boolean z) {
        int i;
        if (window == null) {
            return false;
        }
        try {
            if (!isMiui()) {
                return false;
            }
            Class<?> cls = window.getClass();
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.MiuiWindowManager$LayoutParams");
            if (sMiuiDarkMode == null || sSetExtraFlags == null) {
                Field field = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE");
                sMiuiDarkMode = field;
                if (field == null) {
                    Intrinsics.throwNpe();
                }
                field.setAccessible(true);
                Class<?> cls2 = Integer.TYPE;
                Method method = cls.getMethod("setExtraFlags", cls2, cls2);
                sSetExtraFlags = method;
                if (method == null) {
                    Intrinsics.throwNpe();
                }
                method.setAccessible(true);
            }
            Field field2 = sMiuiDarkMode;
            if (field2 == null) {
                Intrinsics.throwNpe();
            }
            int i2 = field2.getInt(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            Method method2 = sSetExtraFlags;
            if (method2 == null) {
                Intrinsics.throwNpe();
            }
            Object[] objArr = new Object[2];
            if (z) {
                i = i2;
            } else {
                i = 0;
            }
            objArr[0] = Integer.valueOf(i);
            objArr[1] = Integer.valueOf(i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, window, objArr);
            return true;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.ut.imm8", "semiustabarligmod1", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "semiustabarligmod1", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
    }

    private final void enterFullScreenForJellyBean(Window window, View view, int i) {
        if (window != null && view != null) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (hasWindowFullscreenFlag(window)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                }
                int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(view);
                int i3 = 5124;
                if (i != 0) {
                    i3 = 5124 | i;
                }
                if (i2 >= 27) {
                    i3 |= 16;
                }
                if (iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility != i3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(view, i3);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "enterFullScreenForJellyBean", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    private final void exitFullScreenForJellyBean(Window window, View view, boolean z) {
        if (window != null && view != null) {
            try {
                int i = Build.VERSION.SDK_INT;
                if (hasWindowFullscreenFlag(window)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                }
                int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(view);
                int normalSystemUiFlags = getNormalSystemUiFlags();
                if (i >= 27) {
                    normalSystemUiFlags |= 16;
                }
                if (iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility != normalSystemUiFlags) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(view, normalSystemUiFlags);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.ut.imm8", "exitFullScreenForJellyBean", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
