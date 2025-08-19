package com.bytedance.common.push.notification;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes53.dex */
public class BaseBannerActivity extends Activity {
    public void com_bytedance_common_push_notification_BaseBannerActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity
    public void onStop() {
        com_bytedance_common_push_notification_BaseBannerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public static void com_bytedance_common_push_notification_BaseBannerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(BaseBannerActivity baseBannerActivity) {
        baseBannerActivity.com_bytedance_common_push_notification_BaseBannerActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(baseBannerActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.pus.no.BaseBannerActivity", "com_bytedance_common_push_notification_BaseBannerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
