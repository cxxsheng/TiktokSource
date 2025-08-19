package com.bytedance.android.push.permission.boot.component;

import X.C0HZA;
import X.C1261510ip8;
import X.C1261570ipE;
import Y.ARunnableS346S0100000_10;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* loaded from: classes3.dex */
public class GoogleBottomSysActivity extends GoogleNotificationPermissionRequestActivity {
    public static WeakReference<GoogleBottomSysActivity> p;
    public boolean n = true;
    public LinearLayout o;

    @Override // com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity
    public final String LJ() {
        return "GoogleProxySysActivity";
    }

    @Override // com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity, android.app.Activity
    public final void finish() {
        C0HZA.LJI("GoogleProxySysActivity", "[finish]");
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.GoogleBottomSysActivity", "com_bytedance_android_push_permission_boot_component_GoogleBottomSysActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.pus.per.boo2.com3.GoogleBottomSysActivity", "com_bytedance_android_push_permission_boot_component_GoogleBottomSysActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        C0HZA.LJI("GoogleProxySysActivity", "[onResume]mIsFirstResume:" + this.n);
        super.onResume();
        if (this.n) {
            this.n = false;
            try {
                TimonTransmit.android_view_View_post(this.o, new ARunnableS346S0100000_10(this, 22));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.pus.per.boo2.com3.GoogleBottomSysActivity", "com_bytedance_android_push_permission_boot_component_GoogleBottomSysActivity__onResume$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                C0HZA.LJ("GoogleProxySysActivity", "[onResume]exception:" + e.getLocalizedMessage());
                finish();
                LJII(false, "exception:" + e.getLocalizedMessage());
                return;
            }
        }
        finish();
    }

    @Override // com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p = new WeakReference<>(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00fe);
        this.o = (LinearLayout) findViewById(R.id.root_view);
    }

    @Override // com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity
    public final void LJII(boolean z, String str) {
        if (z) {
            this.o.setVisibility(0);
        }
        super.LJII(z, str);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
