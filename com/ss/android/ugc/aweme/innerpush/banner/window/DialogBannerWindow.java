package com.ss.android.ugc.aweme.innerpush.banner.window;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.tools.ExceptionMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DialogBannerWindow extends BannerWindow {
    public DialogBannerFragment dialogFragmentBanner;

    @Override // com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow, com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public void removeBannerView(ViewGroup viewGroup) {
        try {
            DialogBannerFragment dialogBannerFragment = this.dialogFragmentBanner;
            if (dialogBannerFragment != null) {
                dialogBannerFragment.dismissAllowingStateLoss();
            }
            this.dialogFragmentBanner = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.wi.dia16", "rembanv", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.INSTANCE.report("DialogBannerWindow", "", e, "");
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.banner.window.BannerWindow, com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow
    public void addBannerView(Activity activity, View view) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            this.dialogFragmentBanner = DialogBannerFragment.Companion.showDialogBanner(activity, view, getBannerLayoutParams());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.wi.dia16", "abanv", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.INSTANCE.report("DialogBannerWindow", "", e, "");
        }
    }
}
