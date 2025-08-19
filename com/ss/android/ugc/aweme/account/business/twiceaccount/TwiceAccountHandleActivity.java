package com.ss.android.ugc.aweme.account.business.twiceaccount;

import X.AbstractC794300Uz3;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C795670V3a;
import X.C796490V6e;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.LoginFlowFactory;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class TwiceAccountHandleActivity extends BaseAccountFlowActivity {
    public static final /* synthetic */ int g = 0;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void k4(Bundle bundle) {
    }

    @Override // android.app.Activity
    public final void finish() {
        BaseAccountFlowFragment baseAccountFlowFragment;
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f010055);
        AbstractC794300Uz3<?> abstractC794300Uz3 = C796490V6e.LIZ;
        if (abstractC794300Uz3 != null && (baseAccountFlowFragment = abstractC794300Uz3.LIZ) != null) {
            baseAccountFlowFragment.s = true;
        }
        C796490V6e.LIZIZ = null;
        C796490V6e.LIZ = null;
        C796490V6e.LIZ(null);
    }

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

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.twi.TwiceAccountHandleActivity", "com_ss_android_ugc_aweme_account_business_twiceaccount_TwiceAccountHandleActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.twi.TwiceAccountHandleActivity", "com_ss_android_ugc_aweme_account_business_twiceaccount_TwiceAccountHandleActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void j4(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        String strVV = null;
        BaseAccountFlowFragment baseAccountFlowFragment = null;
        if (bundle.getBoolean("before_jump_finish_current", false)) {
            AbstractC794300Uz3<?> abstractC794300Uz3 = C796490V6e.LIZ;
            if (abstractC794300Uz3 != null) {
                baseAccountFlowFragment = abstractC794300Uz3.LIZ;
            }
            finish();
            if (baseAccountFlowFragment != null) {
                baseAccountFlowFragment.notifyResult(bundle, 1);
                return;
            }
            return;
        }
        C795670V3a c795670V3a = Step.Companion;
        int i = bundle.getInt("next_page_need_to_jump", Step.ONE_KEY_LOGIN.getValue());
        c795670V3a.getClass();
        Step stepLIZ = C795670V3a.LIZ(i);
        BaseAccountFlowFragment baseAccountFlowFragmentLIZJ = LoginFlowFactory.LIZJ.LIZJ(stepLIZ, bundle);
        BaseAccountFlowFragment baseAccountFlowFragmentD4 = d4();
        if (baseAccountFlowFragmentD4 != null) {
            strVV = baseAccountFlowFragmentD4.VV();
        }
        if (Intrinsics.areEqual(strVV, baseAccountFlowFragmentLIZJ.VV())) {
            return;
        }
        if (stepLIZ != Step.THIRD_PARTY_LOGIN && stepLIZ != Step.ONE_KEY_FORCE_BIND && stepLIZ != Step.PHONE_FORCE_BIND) {
            q4(baseAccountFlowFragmentLIZJ, bundle);
        } else {
            W3(baseAccountFlowFragmentLIZJ, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        BaseAccountFlowFragment baseAccountFlowFragment;
        String name = TwiceAccountHandleActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        getIntent().putExtra("next_page_need_to_jump", Step.TWICE_ACCOUNT_CONFIRM.getValue());
        AbstractC794300Uz3<?> abstractC794300Uz3 = C796490V6e.LIZ;
        if (abstractC794300Uz3 != null && (baseAccountFlowFragment = abstractC794300Uz3.LIZ) != null && (extras = baseAccountFlowFragment.getArguments()) != null) {
            extras.putAll(getIntent().getExtras());
        } else {
            extras = getIntent().getExtras();
        }
        j4(extras);
        overridePendingTransition(R.anim.slide_in_bottom, R.anim.__res_0x7f01005b);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TwiceAccountHandleActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
