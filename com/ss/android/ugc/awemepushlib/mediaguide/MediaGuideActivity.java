package com.ss.android.ugc.awemepushlib.mediaguide;

import X.C0HDD;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C15GI;
import X.C15L3;
import android.content.Intent;
import android.os.Build;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.awemepushapi.settings.PushMediaGuideExperiment;
import com.ss.android.ugc.awemepushlib.interaction.PushReportService;
import com.ss.android.ugc.awemepushlib.mediaguide.MediaGuideActivity;

/* loaded from: classes38.dex */
public final class MediaGuideActivity extends AmeActivity {
    public boolean a;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    public static void X3() {
        CrashlyticsWrapper.log(4, "PushPermissionMediaGuide", "notifyNotificationOpenSuccess");
        String[] strArr = C15L3.LIZ;
        PushReportService.LIZ().reportDialogEvent("status_bar", "notification", "open", String.valueOf(C15L3.LIZIZ), "play_background", C15L3.LIZIZ());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        if (!this.a) {
            if (Build.VERSION.SDK_INT >= 26) {
                Intent intent = new Intent(this, (Class<?>) MediaGuidePlayerService.class);
                intent.setAction("action_media_guide_open_notification_settings");
                startService(intent);
                C15GI.LJIIIZ(PushMediaGuideExperiment.LIZ().LIZ());
                C15GI.LJ("media_guide", new IPushPermissionRequestCallback() { // from class: X.15L0
                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                    public final void onPermissionDenied() {
                        this.LIZ.finish();
                    }

                    @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
                    public final void onPermissionGranted() {
                        this.LIZ.getClass();
                        MediaGuideActivity.X3();
                        this.LIZ.finish();
                    }
                });
            }
            this.a = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        if (this.a) {
            if (C0HDD.LIZJ(this)) {
                X3();
            }
            finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.awe.mediaguide.MediaGuideActivity", "com_ss_android_ugc_awemepushlib_mediaguide_MediaGuideActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.awe.mediaguide.MediaGuideActivity", "com_ss_android_ugc_awemepushlib_mediaguide_MediaGuideActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MediaGuideActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
