package com.ss.android.ugc.aweme.setting.ui;

import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1489605lb;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;

/* loaded from: classes23.dex */
public final class DeleteCacheActivity extends C0XE4 {
    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d3267;
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.DeleteCacheActivity", "com_ss_android_ugc_aweme_setting_ui_DeleteCacheActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.DeleteCacheActivity", "com_ss_android_ugc_aweme_setting_ui_DeleteCacheActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = DeleteCacheActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (C1489605lb.LIZJ == null) {
            synchronized (C1489605lb.class) {
                if (C1489605lb.LIZJ == null) {
                    C1489605lb.LIZJ = new C1489605lb();
                }
            }
        }
        C1489605lb c1489605lb = C1489605lb.LIZJ;
        Intent intent = getIntent();
        c1489605lb.getClass();
        if (TextUtils.equals(intent.getStringExtra("enter_from"), "shortCut")) {
            c1489605lb.LIZ = true;
        }
        Task.delay(5000L).continueWith(new Continuation() { // from class: X.0erW
            /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
            
                if (X.C1677560teB.LIZ(r1) == false) goto L27;
             */
            @Override // bolts.Continuation
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object then(bolts.Task<java.lang.Void> r5) {
                /*
                    r4 = this;
                    X.05lb r0 = X.C1489605lb.LIZJ
                    if (r0 != 0) goto L17
                    java.lang.Class<X.05lb> r1 = X.C1489605lb.class
                    monitor-enter(r1)
                    X.05lb r0 = X.C1489605lb.LIZJ     // Catch: java.lang.Throwable -> L14
                    if (r0 != 0) goto L12
                    X.05lb r0 = new X.05lb     // Catch: java.lang.Throwable -> L14
                    r0.<init>()     // Catch: java.lang.Throwable -> L14
                    X.C1489605lb.LIZJ = r0     // Catch: java.lang.Throwable -> L14
                L12:
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
                    goto L17
                L14:
                    r0 = move-exception
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L14
                    throw r0
                L17:
                    X.05lb r3 = X.C1489605lb.LIZJ
                    boolean r0 = r3.LIZ
                    if (r0 == 0) goto L4f
                    r0 = 0
                    r3.LIZ = r0
                    com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                    android.app.Activity r0 = r0.getCurrentActivity()
                    boolean r0 = r0 instanceof X.InterfaceC942810aX6
                    if (r0 != 0) goto L40
                    androidx.fragment.app.FragmentActivity r0 = X.C1107090eo4.LIZ()
                    if (r0 == 0) goto L51
                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = X.C2002107m4.al1(r0)
                    boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJ(r1)
                    if (r0 != 0) goto L40
                    boolean r0 = X.C1677560teB.LIZ(r1)
                    if (r0 == 0) goto L51
                L40:
                    r0 = 10000(0x2710, double:4.9407E-320)
                    bolts.Task r2 = bolts.Task.delay(r0)
                    Y.AContinuationS673S0100000_25 r1 = new Y.AContinuationS673S0100000_25
                    r0 = 0
                    r1.<init>(r3, r0)
                    r2.continueWith(r1)
                L4f:
                    r0 = 0
                    return r0
                L51:
                    Y.ACallableS412S0100000_25 r1 = new Y.ACallableS412S0100000_25
                    r0 = 9
                    r1.<init>(r3, r0)
                    bolts.Task.callInBackground(r1)
                    goto L4f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1109230erW.then(bolts.Task):java.lang.Object");
            }
        });
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DeleteCacheActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
