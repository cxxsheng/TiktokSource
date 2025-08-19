package com.ss.android.ugc.aweme.login;

import X.C0WHN;
import X.C1261510ip8;
import X.C1261570ipE;
import Y.ARunnableS151S0000000_19;
import android.os.Looper;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes13.dex */
public class PushLoginActivity extends C0WHN {
    public static final /* synthetic */ int d = 0;
    public Long b;
    public final TransmitHandler c;

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.c, null);
    }

    public PushLoginActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
        QmiHandler.setName2(transmitHandler, "PushLoginActivity_<init>_handler");
        this.c = transmitHandler;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        Long l = this.b;
        if (l != null && l.longValue() != -1) {
            this.c.postDelayed(new ARunnableS151S0000000_19(1), this.b.longValue());
        }
    }

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.log4.PushLoginActivity", "com_ss_android_ugc_aweme_login_PushLoginActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.log4.PushLoginActivity", "com_ss_android_ugc_aweme_login_PushLoginActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ec  */
    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r18) {
        /*
            r17 = this;
            r8 = r17
            java.lang.Class r0 = r8.getClass()
            java.lang.String r2 = r0.getName()
            androidx.fragment.app.FixSpecialEffectControllerSetting r0 = androidx.fragment.app.FixSpecialEffectControllerSetting.INSTANCE
            java.util.List r1 = r0.getActivityList()
            if (r1 == 0) goto L25
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L25
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L25
            androidx.fragment.app.FragmentManager r0 = r8.getSupportFragmentManager()
            androidx.fragment.app.IgnoreAttachWindowSpecialEffectController.setController(r0)
        L25:
            r0 = r18
            super.onCreate(r0)
            android.content.Intent r1 = r8.getIntent()
            java.lang.String r0 = "next_step"
            android.os.Parcelable r13 = r1.getParcelableExtra(r0)
            android.content.Intent r13 = (android.content.Intent) r13
            android.content.Intent r1 = r8.getIntent()
            java.lang.String r0 = "next_steps"
            java.util.ArrayList r14 = r1.getParcelableArrayListExtra(r0)
            android.content.Intent r3 = r8.getIntent()
            r1 = 0
            if (r3 == 0) goto Lef
            java.lang.String r0 = "multi_account"
            android.os.Bundle r9 = com.GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(r3, r0)
            if (r9 == 0) goto Lf0
            java.lang.String r0 = "push_intent"
            android.os.Parcelable r11 = r9.getParcelable(r0)
            android.content.Intent r11 = (android.content.Intent) r11
        L57:
            if (r3 == 0) goto Lec
            java.lang.String r0 = "multi_account_push_uid"
            java.lang.String r10 = r3.getStringExtra(r0)
            java.lang.String r2 = "should_pause_main"
            r0 = -1
            long r0 = r3.getLongExtra(r2, r0)
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L6b:
            r8.b = r1
            android.content.Intent r1 = r8.getIntent()
            java.lang.String r0 = "EXTRA_AV_RECORD_CONFIG"
            java.io.Serializable r15 = r1.getSerializableExtra(r0)
            com.ss.android.ugc.aweme.services.external.ui.RecordConfig r15 = (com.ss.android.ugc.aweme.services.external.ui.RecordConfig) r15
            android.content.Intent r1 = r8.getIntent()
            java.lang.String r0 = "EXTRA_AV_RECORD_CREATION_CONFIG"
            java.io.Serializable r1 = r1.getSerializableExtra(r0)
            com.ss.android.ugc.aweme.services.composer.common.Creation r1 = (com.ss.android.ugc.aweme.services.composer.common.Creation) r1
            android.content.Intent r12 = new android.content.Intent
            r12.<init>()
            java.lang.String r0 = "com.ss.android.ugc.aweme.main.MainActivity"
            r12.setClassName(r8, r0)
            X.0Vn8 r7 = new X.0Vn8
            r16 = r1
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            if (r3 == 0) goto Le6
            android.os.Bundle r0 = r3.getExtras()
            if (r0 == 0) goto Le6
            java.lang.String r6 = "force_use_login_method"
            java.lang.String r5 = r3.getStringExtra(r6)
            java.lang.String r4 = "only_one_login_activity"
            r1 = 0
            boolean r0 = r3.getBooleanExtra(r4, r1)
            r2.putBoolean(r4, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto Lbc
            r2.putString(r6, r5)
        Lbc:
            java.lang.String r0 = "force_open_login_activity"
            boolean r1 = r3.getBooleanExtra(r0, r1)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 == 0) goto Le6
            if (r1 == 0) goto Le6
            java.lang.String r0 = "need_restart"
            r1 = 1
            r2.putBoolean(r0, r1)
            java.lang.String r0 = "is_switching_account"
            r2.putBoolean(r0, r1)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r1 = r0.getCurUserId()
            java.lang.String r0 = "multi_current_uid"
            r2.putString(r0, r1)
        Le6:
            java.lang.String r0 = "push"
            com.ss.android.ugc.aweme.account.AccountProxyService.showLogin(r8, r0, r0, r2, r7)
            return
        Lec:
            r10 = r1
            goto L6b
        Lef:
            r9 = r1
        Lf0:
            r11 = r1
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.login.PushLoginActivity.onCreate(android.os.Bundle):void");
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
