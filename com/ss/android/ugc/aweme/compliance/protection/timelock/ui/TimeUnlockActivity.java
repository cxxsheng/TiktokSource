package com.ss.android.ugc.aweme.compliance.protection.timelock.ui;

import X.AbstractActivityC819310VyI;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1315250kDo;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;

/* loaded from: classes22.dex */
public class TimeUnlockActivity extends AbstractActivityC819310VyI {
    public static final /* synthetic */ int b = 0;

    @Override // X.AbstractActivityC819310VyI
    public final int getLayout() {
        return R.layout.__res_0x7f0d0a3d;
    }

    @Override // X.AbstractActivityC819310VyI, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (C1315250kDo.LIZJ() != null) {
            super.onBackPressed();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // X.AbstractActivityC819310VyI, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.tim6.ui.TimeUnlockActivity", "com_ss_android_ugc_aweme_compliance_protection_timelock_ui_TimeUnlockActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com6.pro1.tim6.ui.TimeUnlockActivity", "com_ss_android_ugc_aweme_compliance_protection_timelock_ui_TimeUnlockActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC819310VyI, com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        boolean z;
        super.onSaveInstanceState(bundle);
        if (C1315250kDo.LIZJ() != null) {
            z = true;
        } else {
            z = false;
        }
        bundle.putBoolean("has_session", z);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0042 A[PHI: r1
      0x0042: PHI (r1v3 X.0kDv) = (r1v2 X.0kDv), (r1v5 X.0kDv) binds: [B:3:0x0023, B:10:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractActivityC819310VyI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z3(android.os.Bundle r4) {
        /*
            r3 = this;
            r0 = 2131375343(0x7f0a34ef, float:1.8370831E38)
            r3.findViewById(r0)
            java.lang.Class<X.0kEM> r1 = X.C1315590kEM.class
            X.0kBN r0 = new X.0kBN
            r0.<init>(r1)
            androidx.fragment.app.Fragment r1 = r0.LIZ()
            r3.a = r1
            android.content.Intent r0 = r3.getIntent()
            android.os.Bundle r0 = r0.getExtras()
            r1.setArguments(r0)
            X.0kDv r1 = X.C1315250kDo.LIZJ()
            r2 = 0
            if (r1 != 0) goto L42
            if (r4 == 0) goto L47
            java.lang.String r0 = "has_session"
            boolean r0 = r4.getBoolean(r0, r2)
            if (r0 == 0) goto L47
            X.0kDs r1 = X.C1315290kDs.LIZ()
            java.lang.String r0 = "UNLOCK"
            X.0kDv r1 = r1.LIZIZ(r0)
            X.0kDy r0 = X.C1315250kDo.LIZIZ
            if (r0 == 0) goto L47
            r1.LIZ(r3, r0)
            if (r1 == 0) goto L47
        L42:
            androidx.fragment.app.Fragment r0 = r3.a
            r1.LIZIZ(r0)
        L47:
            androidx.fragment.app.Fragment r0 = r3.a
            r3.X3(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.timelock.ui.TimeUnlockActivity.Z3(android.os.Bundle):void");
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
