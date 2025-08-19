package com.ss.android.ugc.aweme.app;

import X.C01AS;
import X.C0WHN;
import X.C1256760ihT;
import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$ToScene;
import com.ss.android.ugc.aweme.deeplink.ab.DeeplinkHandlerActivityLaunchOptimizeExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.reflect.Field;

/* loaded from: classes21.dex */
public class DeepLinkHandlerActivity extends C0WHN {
    public static Intent mContextLancetIntentOut;
    public DeepLinkImpl b = new DeepLinkImpl();
    public final C1256760ihT c = new C1256760ihT();
    public DeepLinkEnv$FromScene d = DeepLinkEnv$FromScene.DEEPLINK;
    public boolean e = false;
    public boolean f = false;

    @Override // android.app.Activity
    public final boolean isFinishing() {
        if (super.isFinishing() && this.f) {
            return true;
        }
        return false;
    }

    @Override // X.C0WHN, android.app.Activity
    public final void finish() {
        if (!isFinishing() && !isDestroyed()) {
            this.f = true;
            super.finish();
        }
    }

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (C01AS.LIZ) {
            AccountProxyService.loginService().LJJI("DeepLinkHandlerActivity onDestroy");
        }
        CrashlyticsWrapper.log(6, "DeepLinkHandlerActivity", "onDestroy");
        this.b.clear();
    }

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.dee7", "com_ss_android_ugc_aweme_app_DeepLinkHandlerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        CrashlyticsWrapper.log(6, "DeepLinkHandlerActivity", "onResume");
        if (DeeplinkHandlerActivityLaunchOptimizeExp.LIZ()) {
            try {
                Field declaredField = Activity.class.getDeclaredField("mFinished");
                declaredField.setAccessible(true);
                declaredField.set(this, Boolean.TRUE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.dee7", "sesup2fin2fla", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(th);
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart, mStopFinish = [");
        sb.append(this.e);
        sb.append("]");
        CrashlyticsWrapper.log(6, "DeepLinkHandlerActivity", StringBuilderCache.release(sb));
        if (!this.e) {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        try {
            super.setTheme(i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.dee7", "sethe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01e3  */
    @Override // X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity.onCreate(android.os.Bundle):void");
    }

    @Override // X.C0WHN
    public final void superOverridePendingTransition(int i, int i2) {
        CrashlyticsWrapper.log(6, "DeepLinkHandlerActivity", "superOverridePendingTransition");
        if (getIntent() != null) {
            int intExtra = getIntent().getIntExtra("key_bundle_slide_anim_type", -1);
            if (intExtra == 3) {
                overridePendingTransition(R.anim.__res_0x7f0102e2, R.anim.__res_0x7f0102e3);
                return;
            } else if (intExtra == 4) {
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                return;
            }
        }
        if (this.b.getToScene() != DeepLinkEnv$ToScene.AWEME_DETAIL) {
            super.superOverridePendingTransition(i, i2);
        }
    }
}
