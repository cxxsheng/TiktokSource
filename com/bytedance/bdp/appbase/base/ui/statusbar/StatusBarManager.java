package com.bytedance.bdp.appbase.base.ui.statusbar;

import X.InterfaceC845600Wzb;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class StatusBarManager {
    public static HashSet<WeakReference<InterfaceC845600Wzb>> listeners = new HashSet<>();
    public static volatile int statusBarHeight;

    static {
        statusBarHeight = 0;
        statusBarHeight = getStatusBarHeight(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());
    }

    public static void unRegisterStatusBarHeightChangeListener(InterfaceC845600Wzb interfaceC845600Wzb) {
        InterfaceC845600Wzb interfaceC845600Wzb2;
        Iterator<WeakReference<InterfaceC845600Wzb>> it = listeners.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC845600Wzb> next = it.next();
            if (next != null && (interfaceC845600Wzb2 = next.get()) != null && interfaceC845600Wzb2 == interfaceC845600Wzb) {
                it.remove();
                return;
            }
        }
    }

    public static void dispatchStatusBarHeightChange(int i) {
        InterfaceC845600Wzb interfaceC845600Wzb;
        if (statusBarHeight != i) {
            statusBarHeight = i;
            Iterator<WeakReference<InterfaceC845600Wzb>> it = listeners.iterator();
            while (it.hasNext()) {
                WeakReference<InterfaceC845600Wzb> next = it.next();
                if (next != null && (interfaceC845600Wzb = next.get()) != null) {
                    interfaceC845600Wzb.LIZ();
                }
            }
        }
    }

    public static void registerStatusBarHeightChangeListener(InterfaceC845600Wzb interfaceC845600Wzb) {
        InterfaceC845600Wzb interfaceC845600Wzb2;
        Iterator<WeakReference<InterfaceC845600Wzb>> it = listeners.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC845600Wzb> next = it.next();
            if (next != null && (interfaceC845600Wzb2 = next.get()) != null && interfaceC845600Wzb2 == interfaceC845600Wzb) {
                return;
            }
        }
        listeners.add(new WeakReference<>(interfaceC845600Wzb));
        interfaceC845600Wzb.LIZ();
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
            CatcherTrace.reportThrowable(th, "c.b.bd.app.ba.ui.sta14.sta24", "gstabarhe", "java/lang/Throwable", ProfileManager.VERSION);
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
