package com.ss.android.ugc.aweme.account.business.verify;

import X.C0V30;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C795670V3a;
import X.C800460VLl;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.LoginFlowFactory;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;

/* loaded from: classes13.dex */
public final class DyVerifyActivity extends BaseAccountFlowActivity {
    public static final /* synthetic */ int j = 0;
    public boolean g;
    public final String h = "";
    public Bundle i;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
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
        int i;
        super.finish();
        if (this.g) {
            i = 1;
        } else {
            i = 3;
        }
        Bundle bundle = new Bundle();
        bundle.putString(PushMessageHelper.ERROR_MESSAGE, this.h);
        Bundle bundle2 = this.i;
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle.putAll(bundle2);
        C800460VLl.LJIIL(16, i, bundle);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.ver.DyVerifyActivity", "com_ss_android_ugc_aweme_account_business_verify_DyVerifyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.ver.DyVerifyActivity", "com_ss_android_ugc_aweme_account_business_verify_DyVerifyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void k4(Bundle bundle) {
        this.g = true;
        this.i = bundle;
        finish();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void j4(Bundle bundle) {
        int value;
        if (bundle != null && bundle.containsKey("next_page_need_to_jump")) {
            C795670V3a c795670V3a = Step.Companion;
            if (bundle != null) {
                value = bundle.getInt("next_page_need_to_jump", Step.ONE_KEY_LOGIN.getValue());
            } else {
                value = Step.ONE_KEY_LOGIN.getValue();
            }
            c795670V3a.getClass();
            Step stepLIZ = C795670V3a.LIZ(value);
            int i = -1;
            if (bundle != null) {
                i = bundle.getInt("current_show_page", -1);
            } else {
                bundle = new Bundle();
            }
            bundle.putInt("last_page_jump_here", i);
            bundle.putInt("current_show_page", stepLIZ.getValue());
            bundle.remove("next_page_need_to_jump");
            q4(LoginFlowFactory.LIZJ.LIZJ(stepLIZ, bundle), bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Intent intent;
        Bundle extras;
        String name = DyVerifyActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Bundle extras2 = getIntent().getExtras();
        if (extras2 == null) {
            extras2 = new Bundle();
        }
        Intent intent2 = getIntent();
        if (intent2 != null && !intent2.hasExtra("current_scene") && (intent = getIntent()) != null && (extras = intent.getExtras()) != null) {
            extras.putInt("current_scene", Scene.VERIFY_CREDENTIAL.getValue());
        }
        int intExtra = getIntent().getIntExtra("next_page_need_to_jump", 0);
        if (intExtra == 0) {
            finish();
        }
        Step.Companion.getClass();
        Step stepLIZ = C795670V3a.LIZ(intExtra);
        MediatorLiveData mediatorLiveDataLIZ = C0V30.LIZ(this);
        extras2.putInt("next_page_need_to_jump", stepLIZ.getValue());
        mediatorLiveDataLIZ.postValue(extras2);
        overridePendingTransition(R.anim.slide_in_bottom, R.anim.__res_0x7f01005d);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DyVerifyActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
