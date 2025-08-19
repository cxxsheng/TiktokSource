package com.minigame.merge.miniapp.activity;

import X.AbstractActivityC490530J5k;
import X.C1261510ip8;
import X.C1261570ipE;
import X.RunnableC490540J5l;
import Y.AObjectS736S0100000_11;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.util.List;

/* loaded from: classes4.dex */
public class OpenSchemaRelayActivity extends AbstractActivityC490530J5k {
    public static final /* synthetic */ int g = 0;
    public boolean c;
    public boolean d;
    public boolean e;
    public final RunnableC490540J5l f = new Runnable() { // from class: X.0J5l
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            AppBrandLogger.i("OpenSchemaRelayActivity", "AutoShowMiniApp");
            if (!this.a.isFinishing()) {
                this.a.finish();
            }
        }
    };

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (this.d && this.e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 0);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        AppBrandLogger.i("OpenSchemaRelayActivity", "onPause");
        if (this.c) {
            BdpPool.cancelRunnable(this.f);
            BdpPool.postMain(this, 1000L, this.f);
        }
    }

    @Override // X.AbstractActivityC490530J5k, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        AppBrandLogger.i("OpenSchemaRelayActivity", "onStop");
        if (!isFinishing()) {
            finish();
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.act.OpenSchemaRelayActivity", "com_minigame_merge_miniapp_activity_OpenSchemaRelayActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.act.OpenSchemaRelayActivity", "com_minigame_merge_miniapp_activity_OpenSchemaRelayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC494880JMd, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        AppBrandLogger.i("OpenSchemaRelayActivity", "onCreate");
        this.c = getIntent().getBooleanExtra("ignore_multi_jump", false);
        this.d = getIntent().getBooleanExtra("need_turn_to_portrait", false);
        boolean booleanExtra = getIntent().getBooleanExtra("is_landScape", false);
        this.e = booleanExtra;
        if (this.d && booleanExtra) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        W3(new AObjectS736S0100000_11(this, 1));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
