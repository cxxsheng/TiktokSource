package com.bytedance.gamecp.cloudgame_impl.activity;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes3.dex */
public class PortraitCloudGameActivity extends CloudGameActivity {
    public static final String d = Reflection.getOrCreateKotlinClass(CloudGameActivity.class).getQualifiedName();

    @Override // com.bytedance.gamecp.cloudgame_impl.activity.CloudGameActivity, X.C0X5R, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.act.PortraitCloudGameActivity", "com_bytedance_gamecp_cloudgame_impl_activity_PortraitCloudGameActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
