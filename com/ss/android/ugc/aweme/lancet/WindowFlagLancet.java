package com.ss.android.ugc.aweme.lancet;

import X.AbstractC21647719h2;
import X.C2207811BMi;
import X.C565630M0g;
import X.C818160VwR;
import android.app.Activity;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.lancet.WindowFlagLancet;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.viewopt.SystemFlagMerger;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class WindowFlagLancet {
    public static String TAG = "lightStatusBar";
    public static boolean isMonitor = ABManager.getInstance().getBooleanValue(true, "home_window_flag_monitor", 31744, false);
    public static int navigationBarColorMonitorLevel = ABManager.getInstance().getIntValue(true, "hp_navigation_bar_color_monitor", 31744, 0);
    public static boolean isLightStatusBarMonitorOpen = ABManager.getInstance().getBooleanValue(true, "home_light_status_bar_flag_monitor", 31744, false);
    public static boolean curIsLightStatusBar = false;

    public int getSystemUiVisibility() {
        int iLIZJ = SystemFlagMerger.LIZJ(This.get());
        if (iLIZJ < 0) {
            return ((Integer) Origin.call()).intValue();
        }
        return iLIZJ;
    }

    public void addFlags(int i) {
        if (!SystemFlagMerger.LIZ(i, This.get())) {
            Origin.callVoid();
            if (isMonitor && (This.get() instanceof Window)) {
                monitor(i, i, (Window) This.get());
            }
        }
    }

    public void clearFlags(int i) {
        if (!SystemFlagMerger.LIZIZ(i, This.get())) {
            Origin.callVoid();
            if (isMonitor && (This.get() instanceof Window)) {
                monitor(i, i, (Window) This.get());
            }
        }
    }

    public <T extends View> T findViewById(int i) {
        T t2;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                t2 = (T) OdViewStubUtil.handleOdViewById((View) Origin.call(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView((Window) This.get()), i);
            }
            return t2;
        }
        return (T) OdViewStubUtil.handleOdViewById((View) Origin.call(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView((Window) This.get()), i);
    }

    public void setNavigationBarColor(int i) {
        boolean zQl;
        Origin.callVoid();
        if (!(This.get() instanceof Window) || navigationBarColorMonitorLevel == 0) {
            return;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            zQl = bottomTabAbility.Ql();
        } else {
            zQl = false;
        }
        if (navigationBarColorMonitorLevel == 1 && zQl) {
            return;
        }
        monitorNavigationBarColor(i, zQl);
    }

    public void setSystemUiVisibility(int i) {
        if (!SystemFlagMerger.LJ(i, UserPublishActiveness.INVALID_VALUE, "systemUiVisibility", This.get())) {
            Origin.callVoid();
            if (isMonitor && (This.get() instanceof View)) {
                monitor(i, (View) This.get());
            }
            if (isLightStatusBarMonitorOpen && (This.get() instanceof View)) {
                lightStatusBarMonitor(i, (View) This.get());
            }
        }
    }

    public static void postReportFalseLightBar(final FragmentActivity fragmentActivity, final int i) {
        final Throwable th = new Throwable();
        final String stackTraceString = Log.getStackTraceString(th);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0W6g
            @Override // java.lang.Runnable
            public final void run() {
                WindowFlagLancet.lambda$postReportFalseLightBar$0(fragmentActivity, i, stackTraceString, th);
            }
        });
    }

    public static void lightStatusBarMonitor(int i, View view) {
        if ((i & 8192) == 8192) {
            if (!curIsLightStatusBar) {
                Activity mainActivity = ActivityStack.getMainActivity();
                if (mainActivity != null && mainActivity.getWindow() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(mainActivity.getWindow()) == view && (mainActivity instanceof IMainActivity) && (mainActivity instanceof FragmentActivity)) {
                    postReportFalseLightBar((FragmentActivity) mainActivity, i);
                }
                curIsLightStatusBar = true;
                return;
            }
            return;
        }
        curIsLightStatusBar = false;
    }

    public void setFlags(int i, int i2) {
        if (!SystemFlagMerger.LJ(i, i2, "windowAttrs", This.get())) {
            Origin.callVoid();
            if (isMonitor && (This.get() instanceof Window)) {
                monitor(i, i2, (Window) This.get());
            }
        }
    }

    public static void monitor(int i, View view) {
        Activity mainActivity;
        if ((i & 4) == 4 && (mainActivity = ActivityStack.getMainActivity()) != null && mainActivity.getWindow() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(mainActivity.getWindow()) == view) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("View.setSystemUiVisibility, set View.SYSTEM_UI_FLAG_FULLSCREEN, ");
            sb.append(i);
            ALog.i("FullscreenMonitor", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("topActivity:");
            sb2.append(ActivityStack.getTopActivity());
            sb2.append("View.setSystemUiVisibility, set View.SYSTEM_UI_FLAG_FULLSCREEN,");
            sb2.append(i);
            EnsureManager.ensureNotReachHere(new Exception(StringBuilderCache.release(sb2)));
        }
    }

    public static void monitorNavigationBarColor(int i, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("topActivity:");
        sb.append(ActivityStack.getTopActivity());
        sb.append("Window.setNavigationBarColor, set color: ");
        sb.append(i);
        sb.append(", isHomepageChanging: ");
        sb.append(z);
        RuntimeException runtimeException = new RuntimeException(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("monitorNavigationBarColor, monitorLevel ");
        sb2.append(navigationBarColorMonitorLevel);
        sb2.append(", isHomepageChanging: ");
        sb2.append(z);
        sb2.append(", color: ");
        sb2.append(i);
        String strRelease = StringBuilderCache.release(sb2);
        C2207811BMi.LIZIZ.LIZIZ("WindowFlagLancet", strRelease, runtimeException);
        Ensure.ensureNotReachHereWithLogType("LOG_TYPE_NAVIGATION_BAR_COLOR_MONITOR", runtimeException, strRelease);
    }

    public static void monitor(int i, int i2, Window window) {
        Activity mainActivity;
        if ((i & 1024) == 1024 && (mainActivity = ActivityStack.getMainActivity()) != null && mainActivity.getWindow() == window) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Window.setFlags(or addFlags), set FLAG_FULLSCREEN flag, ");
            sb.append(i);
            sb.append(", mask ");
            sb.append(i2);
            ALog.i("FullscreenMonitor", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("topActivity:");
            sb2.append(ActivityStack.getTopActivity());
            sb2.append("Window.setFlags(or addFlags), set FLAG_FULLSCREEN flag ");
            sb2.append(i);
            sb2.append(", mask ");
            sb2.append(i2);
            EnsureManager.ensureNotReachHere(new Exception(StringBuilderCache.release(sb2)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void lambda$postReportFalseLightBar$0(FragmentActivity fragmentActivity, int i, String str, Throwable th) {
        AbstractC21647719h2.w.getClass();
        if ("page_feed".equals(C565630M0g.LIZ(fragmentActivity).getCurrentPagerName()) && ((IMainActivity) fragmentActivity).onFeedPage()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("View.setSystemUiVisibility, View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR, ");
            sb.append(i);
            ALog.i("LightStatusBarMonitor", StringBuilderCache.release(sb));
            ALog.e("LightStatusBarMonitor", str);
            Ensure.ensureNotReachHereWithLogType(TAG, th, "light status bar in recommend");
        }
    }
}
