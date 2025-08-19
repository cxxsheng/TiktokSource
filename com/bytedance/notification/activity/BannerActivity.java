package com.bytedance.notification.activity;

import X.C0HZA;
import X.C451370HgC;
import X.C451520HgR;
import android.app.ActivityManager;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.notification.BaseBannerActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes3.dex */
public class BannerActivity extends BaseBannerActivity {
    public boolean a = true;
    public int b = R.anim.__res_0x7f01006a;

    @Override // com.bytedance.common.push.notification.BaseBannerActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.no.act.BannerActivity", "com_bytedance_notification_activity_BannerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        ActivityManager.AppTask appTask;
        C451520HgR c451520HgRLIZ = C451520HgR.LIZ();
        c451520HgRLIZ.LJFF = false;
        c451520HgRLIZ.LJ = 0L;
        c451520HgRLIZ.LIZLLL = 0L;
        c451520HgRLIZ.LIZ = null;
        c451520HgRLIZ.LIZIZ = null;
        super.finish();
        if (this.a) {
            overridePendingTransition(0, this.b);
        }
        List<ActivityManager.AppTask> appTasks = ((ActivityManager) getSystemService(ActivityManager.class)).getAppTasks();
        if (appTasks != null && appTasks.size() > 0 && (appTask = appTasks.get(0)) != null) {
            C0HZA.LIZIZ("BannerActivityTag", "set topTask excludeFrom Recents to true");
            appTask.setExcludeFromRecents(true);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate of BannerActivity, sIsShowing is ");
        sb.append(C451520HgR.LIZ().LJFF);
        C0HZA.LIZIZ("BannerActivityTag", StringBuilderCache.release(sb));
        if (C451520HgR.LIZ().LJFF) {
            C0HZA.LJIIIZ("BannerActivityTag", "onCreate of BannerActivity, sIsShowing is true,finish self");
            finish();
            return;
        }
        C451520HgR.LIZ().LIZ = new WeakReference<>(this);
        C451520HgR.LIZ().LJFF = true;
        WeakReference<View> weakReference = C451520HgR.LIZ().LIZIZ;
        if (weakReference == null) {
            C0HZA.LJIIIZ("BannerActivityTag", "bannerViewRef is null,finish self");
            finish();
            return;
        }
        View view = weakReference.get();
        if (view == null) {
            C0HZA.LJIIIZ("BannerActivityTag", "bannerView is null,finish self");
            finish();
            return;
        }
        Window window = getWindow();
        try {
            window.setGravity(49);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 35;
            attributes.y = C451520HgR.LIZ().LIZJ + getResources().getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getResources(), "status_bar_height", "dimen", "android"));
            attributes.height = -2;
            attributes.width = -1;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 32, 32);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, view);
            overridePendingTransition(R.anim.__res_0x7f010068, R.anim.__res_0x7f01006e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onCreate of BannerActivity, sDuration is ");
            sb2.append(C451520HgR.LIZ().LIZLLL);
            C0HZA.LIZ(StringBuilderCache.release(sb2));
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0HgQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0HZA.LIZ("finish BannerActivity");
                    this.a.finish();
                }
            }, C451520HgR.LIZ().LIZLLL);
            ((C451370HgC) C451370HgC.LJJ()).LJJIIJ(C451520HgR.LIZ().LJ, "success", "actual", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.no.act.BannerActivity", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("BannerActivityTag", "exception in banner,finish self ", th);
            finish();
        }
    }

    public static void LIZ(View view, long j, long j2, int i) {
        C451520HgR.LIZ().LIZIZ = new WeakReference<>(view);
        C451520HgR.LIZ().LIZJ = i;
        C451520HgR.LIZ().LIZLLL = j;
        C451520HgR.LIZ().LJ = j2;
    }
}
