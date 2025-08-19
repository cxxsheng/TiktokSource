package com.ss.android.ugc.aweme.innerpush.banner.window;

import O.O;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ActivityBannerWindowV2 extends BannerWindow {
    public WindowManager windowManager;

    /* renamed from: com_ss_android_ugc_aweme_innerpush_banner_window_ActivityBannerWindowV2_-1428117966_android_view_WindowManager_removeView, reason: not valid java name */
    public static void m927x7540b4d8(WindowManager windowManager, View view) {
        WindowViewHook.onWindowViewRemoved(new Object[]{view});
        windowManager.removeView(view);
    }

    public static void com_ss_android_ugc_aweme_innerpush_banner_window_ActivityBannerWindowV2_343049670_android_view_WindowManager_addView(WindowManager windowManager, View view, ViewGroup.LayoutParams layoutParams) {
        WindowViewHook.onWindowViewAdded(new Object[]{view, layoutParams});
        windowManager.addView(view, layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final WindowManager getWindowManager() {
        return this.windowManager;
    }

    private final WindowManager.LayoutParams getBannerLayoutParamsV2() {
        FrameLayout.LayoutParams bannerLayoutParams = getBannerLayoutParams();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = bannerLayoutParams.width;
        layoutParams.height = bannerLayoutParams.height;
        layoutParams.gravity = bannerLayoutParams.gravity;
        layoutParams.y = bannerLayoutParams.topMargin;
        layoutParams.format = -3;
        layoutParams.type = 2;
        layoutParams.flags = 808;
        return layoutParams;
    }

    public final void setWindowManager(WindowManager windowManager) {
        this.windowManager = windowManager;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow, com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public void removeBannerView(ViewGroup viewGroup) {
        String canonicalName;
        try {
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                m927x7540b4d8(windowManager, viewGroup);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.wi.act33", "rembanv", "java/lang/Exception", ProfileManager.VERSION);
            InnerPushLog2.e(InnerPushModuleTag.ERROR, "removeBannerView by ActivityBannerWindowV2 failed: ", null, e);
        }
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.WINDOW;
        WindowManager windowManager2 = this.windowManager;
        if (windowManager2 != null) {
            canonicalName = windowManager2.getClass().getCanonicalName();
        } else {
            canonicalName = null;
        }
        InnerPushLog2.i(innerPushModuleTag, O.C("removeContentView, windowManager=", canonicalName), null);
        this.windowManager = null;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow, com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public void addBannerView(Activity activity, View view) {
        WindowManager windowManager;
        String canonicalName;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Object systemService = activity.getSystemService("window");
        if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null) {
            try {
                com_ss_android_ugc_aweme_innerpush_banner_window_ActivityBannerWindowV2_343049670_android_view_WindowManager_addView(windowManager, view, getBannerLayoutParamsV2());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.wi.act33", "abanv", "java/lang/Exception", ProfileManager.VERSION);
                InnerPushLog2.e(InnerPushModuleTag.ERROR, "addBannerView by ActivityBannerWindowV2 failed: ", null, e);
            }
        } else {
            windowManager = null;
        }
        this.windowManager = windowManager;
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.WINDOW;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addContentView, windowManager=");
        WindowManager windowManager2 = this.windowManager;
        if (windowManager2 != null) {
            canonicalName = windowManager2.getClass().getCanonicalName();
        } else {
            canonicalName = null;
        }
        sb.append(canonicalName);
        InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
    }
}
