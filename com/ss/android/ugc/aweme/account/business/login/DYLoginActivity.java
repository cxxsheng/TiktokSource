package com.ss.android.ugc.aweme.account.business.login;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C798360VDj;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginAnimationOptExp;
import com.ss.android.ugc.aweme.im.service.mayaPreLogin.IMDefaultPreLoginServiceImpl;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class DYLoginActivity extends BaseDYLoginActivity {
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(40));

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity, android.app.Activity
    public final void finish() {
        super.finish();
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DYLoginActivity finish call hashCode = ");
        sb.append(hashCode());
        log.d("DYLoginActivity", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            super.onBackPressed();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        super.onEnterAnimationComplete();
        if (!AccountLoginAnimationOptExp.LIZ()) {
            C798360VDj.LIZ.LIZJ();
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            PadCommonServiceImpl.LIZJ().LJJ();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.log4.DYLoginActivity", "com_ss_android_ugc_aweme_account_business_login_DYLoginActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.log4.DYLoginActivity", "com_ss_android_ugc_aweme_account_business_login_DYLoginActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String name = DYLoginActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        Log.INSTANCE.d("DYLoginActivity", "DYLoginActivity onCreate()");
        IMDefaultPreLoginServiceImpl.LIZJ().LIZIZ(this);
        int intExtra = getIntent().getIntExtra("login_background_id", -1);
        if (intExtra > 0) {
            getWindow().setBackgroundDrawable(ContextCompat.getDrawable(this, intExtra));
        }
        super.onCreate(bundle);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (!getIntent().getBooleanExtra("use_one_key_login_half_screen_force", false) && !getIntent().getBooleanExtra("login_activity_without_anim", false)) {
                if (AccountLoginAnimationOptExp.LIZ()) {
                    overridePendingTransition(0, R.anim.__res_0x7f010431);
                } else {
                    overridePendingTransition(R.anim.slide_in_bottom, R.anim.__res_0x7f01005d);
                }
            } else {
                overridePendingTransition(0, 0);
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DYLoginActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
