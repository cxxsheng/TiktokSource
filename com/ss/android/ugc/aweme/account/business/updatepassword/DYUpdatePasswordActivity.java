package com.ss.android.ugc.aweme.account.business.updatepassword;

import X.C0V1E;
import X.C0VIP;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C795670V3a;
import X.C800460VLl;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.user.password.UserPasswordSetStatusManager;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes13.dex */
public final class DYUpdatePasswordActivity extends BaseAccountFlowActivity {
    public static final Map<Step, Step> h = MapsKt__MapsJVMKt.mapOf(new Pair(Step.UPDATE_PASSWORD_PASSWORD, Step.UPDATE_PASSWORD_VERIFY));
    public boolean g;

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        if (TextUtils.equals(C0VIP.LIZ, "modify_password")) {
            C0VIP.LIZ = null;
            C0VIP.LIZIZ = null;
        }
        if (!this.g && !UserPasswordSetStatusManager.LIZIZ()) {
            C800460VLl.LJIIL(8, 2, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.updatepassword.DYUpdatePasswordActivity", "com_ss_android_ugc_aweme_account_business_updatepassword_DYUpdatePasswordActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.updatepassword.DYUpdatePasswordActivity", "com_ss_android_ugc_aweme_account_business_updatepassword_DYUpdatePasswordActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void k4(Bundle bundle) {
        this.g = true;
        DmtToast.makePositiveToast(this, R.string.__res_0x7f11115c).show();
        finish();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void j4(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        C795670V3a c795670V3a = Step.Companion;
        int i = bundle.getInt("current_show_page", Step.UPDATE_PASSWORD_PASSWORD.getValue());
        c795670V3a.getClass();
        Step step = h.get(C795670V3a.LIZ(i));
        if (step == null) {
            step = Step.UPDATE_PASSWORD_VERIFY;
        }
        W3(C0V1E.LIZ(step), bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        String name = DYUpdatePasswordActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C0VIP.LIZ("modify_password");
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        Intent intent = getIntent();
        if (intent != null && !intent.hasExtra("current_scene") && (extras = getIntent().getExtras()) != null) {
            extras.putInt("current_scene", Scene.MODIFY_PASSWORD.getValue());
        }
        BaseAccountFlowFragment baseAccountFlowFragmentLIZ = C0V1E.LIZ(Step.UPDATE_PASSWORD_PASSWORD);
        Bundle extras2 = getIntent().getExtras();
        if (extras2 == null) {
            extras2 = new Bundle();
        }
        W3(baseAccountFlowFragmentLIZ, extras2);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DYUpdatePasswordActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
