package com.ss.android.ugc.aweme.innerpush.banner.window;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CallingBannerWindow extends BannerWindow {
    public DialogBannerFragment dialogFragmentBanner;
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
    public void show(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        super.show(content);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow, com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public void removeBannerView(ViewGroup viewGroup) {
        try {
            DialogBannerFragment dialogBannerFragment = this.dialogFragmentBanner;
            if (dialogBannerFragment != null) {
                dialogBannerFragment.dismissAllowingStateLoss();
            }
            ViewGroup viewGroup2 = this.rootView;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewGroup);
            }
            this.rootView = null;
            this.dialogFragmentBanner = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.wi.cal19", "rembanv", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow, com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public void addBannerView(Activity activity, View view) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        if (activity instanceof FragmentActivity) {
            this.dialogFragmentBanner = DialogBannerFragment.Companion.showDialogBanner(activity, view, getBannerLayoutParams());
            return;
        }
        Window window = activity.getWindow();
        ViewGroup viewGroup2 = null;
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            viewGroup.addView(view, getBannerLayoutParams());
            viewGroup2 = viewGroup;
        }
        this.rootView = viewGroup2;
    }
}
