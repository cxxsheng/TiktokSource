package com.bytedance.minigame.merge.appbase.base.ui.statusbar;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class StatusBarManager {
    public static HashSet<WeakReference<StatusBarHeightChangeListener>> listeners = new HashSet<>();
    public static volatile int statusBarHeight = 0;

    static {
        init(HostAppInfoUtil.getHostApplication());
    }

    public static void init(Context context) {
        statusBarHeight = getStatusBarHeight(context);
    }

    public static void unRegisterStatusBarHeightChangeListener(StatusBarHeightChangeListener statusBarHeightChangeListener) {
        StatusBarHeightChangeListener statusBarHeightChangeListener2;
        Iterator<WeakReference<StatusBarHeightChangeListener>> it = listeners.iterator();
        while (it.hasNext()) {
            WeakReference<StatusBarHeightChangeListener> next = it.next();
            if (next != null && (statusBarHeightChangeListener2 = next.get()) != null && statusBarHeightChangeListener2 == statusBarHeightChangeListener) {
                it.remove();
                return;
            }
        }
    }

    public static void dispatchStatusBarHeightChange(int i) {
        StatusBarHeightChangeListener statusBarHeightChangeListener;
        if (statusBarHeight != i) {
            statusBarHeight = i;
            Iterator<WeakReference<StatusBarHeightChangeListener>> it = listeners.iterator();
            while (it.hasNext()) {
                WeakReference<StatusBarHeightChangeListener> next = it.next();
                if (next != null && (statusBarHeightChangeListener = next.get()) != null) {
                    statusBarHeightChangeListener.onStatusBarHeightChange(statusBarHeight);
                }
            }
        }
    }

    public static void registerStatusBarHeightChangeListener(StatusBarHeightChangeListener statusBarHeightChangeListener) {
        StatusBarHeightChangeListener statusBarHeightChangeListener2;
        Iterator<WeakReference<StatusBarHeightChangeListener>> it = listeners.iterator();
        while (it.hasNext()) {
            WeakReference<StatusBarHeightChangeListener> next = it.next();
            if (next != null && (statusBarHeightChangeListener2 = next.get()) != null && statusBarHeightChangeListener2 == statusBarHeightChangeListener) {
                return;
            }
        }
        listeners.add(new WeakReference<>(statusBarHeightChangeListener));
        statusBarHeightChangeListener.onStatusBarHeightChange(statusBarHeight);
    }

    public static int getStatusBarHeight(Context context) throws Resources.NotFoundException {
        int dimensionPixelSize;
        if (Build.VERSION.SDK_INT >= 30) {
            return ((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.statusBars()).top;
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            if (dimensionPixelSize != 0) {
                return dimensionPixelSize;
            }
        } else {
            dimensionPixelSize = 0;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.R$dimen");
            dimensionPixelSize = context.getResources().getDimensionPixelSize(Integer.parseInt(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("status_bar_height").get(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance()).toString()));
            return dimensionPixelSize;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.app.ba.ui.sta14.sta24", "gstabarhe", "java/lang/Throwable", ProfileManager.VERSION);
            return dimensionPixelSize;
        }
    }

    public static boolean setStatusBarDarkMode(boolean z, Activity activity) {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        if (z) {
            i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192;
        } else {
            i = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i);
        return true;
    }
}
