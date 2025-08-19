package com.ss.android.ugc.aweme.account.business.subaccount;

import X.C0V32;
import X.C0V52;
import X.C0VB8;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C305670Brm;
import X.C795670V3a;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MediatorLiveData;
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
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ChooseAccountActivity extends BaseAccountFlowActivity {
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void k4(Bundle bundle) {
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

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f010055);
        BaseAccountFlowFragment baseAccountFlowFragmentLIZIZ = C0V32.LIZIZ();
        if (baseAccountFlowFragmentLIZIZ != null) {
            baseAccountFlowFragmentLIZIZ.s = true;
        }
        C0V32.LIZ = null;
        C0V32.LIZJ = null;
        Function1<? super C0V52, Unit> function1 = C0V32.LIZIZ;
        if (function1 != null) {
            function1.invoke(null);
        } else {
            C0V32.LIZLLL(null);
            BaseAccountFlowFragment baseAccountFlowFragmentLIZIZ2 = C0V32.LIZIZ();
            if (baseAccountFlowFragmentLIZIZ2 != null) {
                baseAccountFlowFragmentLIZIZ2.showErrorToast("操作失败");
            }
        }
        C0V32.LIZIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.sub5.ChooseAccountActivity", "com_ss_android_ugc_aweme_account_business_subaccount_ChooseAccountActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.sub5.ChooseAccountActivity", "com_ss_android_ugc_aweme_account_business_subaccount_ChooseAccountActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void j4(Bundle bundle) {
        String strVV;
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (bundle.getBoolean("before_jump_finish_current", false)) {
            BaseAccountFlowFragment baseAccountFlowFragmentLIZIZ = C0V32.LIZIZ();
            finish();
            if (baseAccountFlowFragmentLIZIZ != null) {
                baseAccountFlowFragmentLIZIZ.notifyResult(bundle, 1);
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
        } else {
            strVV = null;
        }
        if (TextUtils.equals(strVV, baseAccountFlowFragmentLIZJ.VV())) {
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
        C0VB8 c0vb8LIZ;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        String name = ChooseAccountActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        getIntent().putExtra("next_page_need_to_jump", Step.CHOOSE_MULTI_ACCOUNT.getValue());
        BaseAccountFlowFragment baseAccountFlowFragmentLIZIZ = C0V32.LIZIZ();
        if (baseAccountFlowFragmentLIZIZ != null && (c0vb8LIZ = C305670Brm.LIZ(this)) != null && (mediatorLiveData = c0vb8LIZ.a) != null) {
            FragmentActivity fragmentActivityRequireActivity = baseAccountFlowFragmentLIZIZ.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            C0VB8 c0vb8LIZ2 = C305670Brm.LIZ(fragmentActivityRequireActivity);
            if (c0vb8LIZ2 != null && (mediatorLiveData2 = c0vb8LIZ2.a) != null) {
                value = mediatorLiveData2.getValue();
            } else {
                value = null;
            }
            mediatorLiveData.setValue(value);
        }
        BaseAccountFlowFragment baseAccountFlowFragmentLIZIZ2 = C0V32.LIZIZ();
        if (baseAccountFlowFragmentLIZIZ2 != null && (extras = baseAccountFlowFragmentLIZIZ2.getArguments()) != null) {
            extras.putAll(getIntent().getExtras());
        } else {
            extras = getIntent().getExtras();
        }
        j4(extras);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ChooseAccountActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
