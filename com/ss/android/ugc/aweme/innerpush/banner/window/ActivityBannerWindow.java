package com.ss.android.ugc.aweme.innerpush.banner.window;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ActivityBannerWindow extends BannerWindow {
    public ViewGroup rootView;

    @Override // com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final ViewGroup getRootView() {
        return this.rootView;
    }

    public final void setRootView(ViewGroup viewGroup) {
        this.rootView = viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow, com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public void removeBannerView(ViewGroup viewGroup) {
        String canonicalName;
        ViewGroup viewGroup2 = this.rootView;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewGroup);
        }
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.WINDOW;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeContentView, rootView=");
        ViewGroup viewGroup3 = this.rootView;
        if (viewGroup3 != null) {
            canonicalName = viewGroup3.getClass().getCanonicalName();
        } else {
            canonicalName = null;
        }
        sb.append(canonicalName);
        InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
        this.rootView = null;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow, com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public void addBannerView(Activity activity, View view) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Window window = activity.getWindow();
        String canonicalName = null;
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            viewGroup.addView(view, getBannerLayoutParams());
        } else {
            viewGroup = null;
        }
        this.rootView = viewGroup;
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.WINDOW;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addContentView, rootView=");
        ViewGroup viewGroup2 = this.rootView;
        if (viewGroup2 != null) {
            canonicalName = viewGroup2.getClass().getCanonicalName();
        }
        sb.append(canonicalName);
        InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
    }
}
