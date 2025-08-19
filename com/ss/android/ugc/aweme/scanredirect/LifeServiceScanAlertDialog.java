package com.ss.android.ugc.aweme.scanredirect;

import X.C1261510ip8;
import X.C1261570ipE;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes23.dex */
public final class LifeServiceScanAlertDialog extends AmeSSActivity {
    public static final /* synthetic */ int a = 0;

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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.scanredirect.LifeServiceScanAlertDialog", "com_ss_android_ugc_aweme_scanredirect_LifeServiceScanAlertDialog_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.scanredirect.LifeServiceScanAlertDialog", "com_ss_android_ugc_aweme_scanredirect_LifeServiceScanAlertDialog_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006e A[PHI: r2 r4
      0x006e: PHI (r2v7 android.os.BaseBundle) = (r2v3 android.os.BaseBundle), (r2v9 android.os.BaseBundle) binds: [B:21:0x006c, B:19:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x006e: PHI (r4v5 java.lang.String) = (r4v0 java.lang.String), (r4v6 java.lang.String) binds: [B:21:0x006c, B:19:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076 A[PHI: r2 r4
      0x0076: PHI (r2v6 android.os.BaseBundle) = (r2v3 android.os.BaseBundle), (r2v7 android.os.BaseBundle) binds: [B:21:0x006c, B:23:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x0076: PHI (r4v4 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String) binds: [B:21:0x006c, B:23:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007a A[PHI: r2 r3 r4
      0x007a: PHI (r2v4 android.os.BaseBundle) = (r2v6 android.os.BaseBundle), (r2v7 android.os.BaseBundle) binds: [B:25:0x0078, B:23:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x007a: PHI (r3v0 java.lang.String) = (r3v3 java.lang.String), (r3v4 java.lang.String) binds: [B:25:0x0078, B:23:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x007a: PHI (r4v1 java.lang.String) = (r4v4 java.lang.String), (r4v5 java.lang.String) binds: [B:25:0x0078, B:23:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082 A[PHI: r3 r4
      0x0082: PHI (r3v2 java.lang.String) = (r3v0 java.lang.String), (r3v3 java.lang.String) binds: [B:27:0x0080, B:25:0x0078] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r4v3 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:27:0x0080, B:25:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r6) {
        /*
            r5 = this;
            java.lang.Class<com.ss.android.ugc.aweme.scanredirect.LifeServiceScanAlertDialog> r0 = com.ss.android.ugc.aweme.scanredirect.LifeServiceScanAlertDialog.class
            java.lang.String r2 = r0.getName()
            androidx.fragment.app.FixSpecialEffectControllerSetting r0 = androidx.fragment.app.FixSpecialEffectControllerSetting.INSTANCE
            java.util.List r1 = r0.getActivityList()
            if (r1 == 0) goto L21
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L21
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L21
            androidx.fragment.app.FragmentManager r0 = r5.getSupportFragmentManager()
            androidx.fragment.app.IgnoreAttachWindowSpecialEffectController.setController(r0)
        L21:
            super.onCreate(r6)
            android.widget.FrameLayout r2 = new android.widget.FrameLayout
            r2.<init>(r5)
            android.graphics.drawable.ColorDrawable r1 = new android.graphics.drawable.ColorDrawable
            r0 = -1
            r1.<init>(r0)
            r2.setBackground(r1)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(r5, r2)
            com.gyf.barlibrary.ImmersionBar r1 = com.gyf.barlibrary.ImmersionBar.with(r5)
            r0 = 2131100080(0x7f0601b0, float:1.7812531E38)
            r1.statusBarColor(r0)
            r0 = 1
            r1.statusBarDarkFont(r0)
            r1.init()
            android.content.Intent r0 = r5.getIntent()
            r2 = 0
            if (r0 == 0) goto La8
            android.os.Bundle r1 = r0.getExtras()
            if (r1 == 0) goto La8
            java.lang.String r0 = "alert_info"
            java.lang.Object r1 = r1.get(r0)
        L59:
            boolean r0 = r1 instanceof android.os.Bundle
            if (r0 == 0) goto L6a
            r2 = r1
            android.os.BaseBundle r2 = (android.os.BaseBundle) r2
            if (r2 == 0) goto L6a
            java.lang.String r0 = "title"
            java.lang.String r4 = r2.getString(r0)
            if (r4 != 0) goto L6e
        L6a:
            java.lang.String r4 = "发生错误"
            if (r2 == 0) goto L76
        L6e:
            java.lang.String r0 = "message"
            java.lang.String r3 = r2.getString(r0)
            if (r3 != 0) goto L7a
        L76:
            java.lang.String r3 = "页面加载出了点问题，请稍后重试"
            if (r2 == 0) goto L82
        L7a:
            java.lang.String r0 = "button_text"
            java.lang.String r1 = r2.getString(r0)
            if (r1 != 0) goto L84
        L82:
            java.lang.String r1 = "确定"
        L84:
            com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder r2 = new com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder
            r2.<init>(r5)
            r2.title(r4)
            r2.message(r3)
            r0 = 36
            kotlin.jvm.internal.AFLambdaS415S0000000_2 r0 = kotlin.jvm.internal.AFLambdaS415S0000000_2.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS415S0000000_2 r0 = (kotlin.jvm.internal.AFLambdaS415S0000000_2) r0
            r2.positiveButton(r1, r0)
            Y.ADListenerS696S0100000_2 r1 = new Y.ADListenerS696S0100000_2
            r0 = 18
            r1.<init>(r5, r0)
            r2.onDismiss(r1)
            r2.show()
            return
        La8:
            r1 = r2
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.scanredirect.LifeServiceScanAlertDialog.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LifeServiceScanAlertDialog.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
