package com.ss.android.ugc.aweme.account.business.login.authorize;

import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C800460VLl;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.account.business.login.DYLoginActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;

/* loaded from: classes13.dex */
public final class AuthorizeWrapActivity extends C0XE4 {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 132));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 133));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 134));

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        if (!C800460VLl.LJI()) {
            C800460VLl.LJIIL(1, 2, "");
        }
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.log4.aut7.AuthorizeWrapActivity", "com_ss_android_ugc_aweme_account_business_login_authorize_AuthorizeWrapActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.log4.aut7.AuthorizeWrapActivity", "com_ss_android_ugc_aweme_account_business_login_authorize_AuthorizeWrapActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = AuthorizeWrapActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        hideTitleBar();
        Intent intent = new Intent(this, (Class<?>) DYLoginActivity.class);
        intent.putExtras(getIntent());
        intent.putExtra("login_setting_dialog_hide", true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this, intent, 1001);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AuthorizeWrapActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0043 A[PHI: r5
      0x0043: PHI (r5v1 int) = (r5v0 int), (r5v5 int) binds: [B:16:0x0033, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a6 A[PHI: r1
      0x01a6: PHI (r1v16 java.lang.String) = (r1v15 java.lang.String), (r1v17 java.lang.String) binds: [B:64:0x01a2, B:61:0x0198] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e6 A[PHI: r1 r5
      0x01e6: PHI (r1v21 java.lang.String) = (r1v1 java.lang.String), (r1v22 java.lang.String) binds: [B:20:0x0044, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x01e6: PHI (r5v4 int) = (r5v1 int), (r5v5 int) binds: [B:20:0x0044, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r11, int r12, android.content.Intent r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeWrapActivity.onActivityResult(int, int, android.content.Intent):void");
    }
}
