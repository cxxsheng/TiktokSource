package com.ss.android.ugc.aweme.utils;

import X.C840820Wrt;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Build;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;

/* loaded from: classes14.dex */
public class StatusBarUtil {
    public static int getStatusBarHeight() {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(C840820Wrt.LIZJ().getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return C840820Wrt.LIZJ().getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public static boolean LIZJ(FragmentActivity fragmentActivity) {
        Window window;
        if (fragmentActivity == null || (window = fragmentActivity.getWindow()) == null || (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) & 8192) <= 0) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(Window window) {
        if (window != null && Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
    }

    public static int LIZ(int i) throws Resources.NotFoundException {
        int dimensionPixelSize;
        try {
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(C840820Wrt.LIZJ().getResources(), "status_bar_height", "dimen", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                dimensionPixelSize = C840820Wrt.LIZJ().getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            } else {
                dimensionPixelSize = i;
            }
            i = UIUtils.px2dip(C840820Wrt.LIZJ(), dimensionPixelSize);
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.sta71", "getStatusBarHeightDp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return i;
        }
    }

    public static void LIZIZ(Activity activity) {
        if (activity != null) {
            Window window = activity.getWindow();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(activity.getApplicationContext().getClassLoader(), "android.os.SystemProperties");
                if (((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getMethod("getInt", String.class, Integer.TYPE), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, new Object[]{"ro.miui.notch", 0})).intValue() == 1) {
                    if (Build.VERSION.SDK_INT < 28) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Window.class.getMethod("addExtraFlags", Integer.TYPE), window, new Object[]{Integer.valueOf(CameraPositionConfigMaxFrameSize.DEFAULT)});
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.sta71", "histabar", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.sta71", "histabar", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }

    public static void setStatusBarColor(Activity activity, int i) {
        activity.getWindow().setStatusBarColor(i);
    }

    public static void LJ(Activity activity, boolean z) {
        int i;
        if (activity != null) {
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()));
            if (z) {
                i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192;
            } else {
                i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193);
            }
            if (i != iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setStatusBarFont text dark = ");
                sb.append(z);
                ALog.i("StatusBarUtil", StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), i);
            }
        }
    }
}
