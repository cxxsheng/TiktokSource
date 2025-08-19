package com.ss.android.ugc.aweme.feedback;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1771670w5y;
import X.C384570Evk;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.kmp.play_feedback.model.IssueGroup;
import com.bytedance.kmp.play_feedback.model.PlayerFeedbackDetailScreenParams;
import com.bytedance.kmp.play_feedback.service.IPlayerFeedbackKmpService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class PlayerFeedbackKmpActivity extends AmeSSActivity {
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        IPlayerFeedbackKmpService iPlayerFeedbackKmpService = C384570Evk.LIZ;
        Intrinsics.checkNotNull(iPlayerFeedbackKmpService, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedback.PlayerFeedbackKmpService");
        PlayerFeedbackKmpService playerFeedbackKmpService = (PlayerFeedbackKmpService) iPlayerFeedbackKmpService;
        playerFeedbackKmpService.LIZIZ = null;
        playerFeedbackKmpService.LIZ = AFLambdaS304S0000000_8.get$arr$(155);
        AFLambdaS304S0000000_8.get$arr$(156);
        ((CompositeDisposable) playerFeedbackKmpService.LIZLLL.getValue()).clear();
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fee2.PlayerFeedbackKmpActivity", "com_ss_android_ugc_aweme_feedback_PlayerFeedbackKmpActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fee2.PlayerFeedbackKmpActivity", "com_ss_android_ugc_aweme_feedback_PlayerFeedbackKmpActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        long longExtra = getIntent().getLongExtra("krouter-builtin_status_bar_color_key", -1L);
        if (longExtra >= 0) {
            immersionBarWith.statusBarColorInt((int) longExtra);
        } else {
            immersionBarWith.statusBarColor("#FFF3F3F4");
        }
        immersionBarWith.autoStatusBarDarkModeEnable(getIntent().getBooleanExtra("krouter-builtin_auto_status_bar_dark_mode_enabled_key", true));
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        IssueGroup issueGroup;
        String name = PlayerFeedbackKmpActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        IPlayerFeedbackKmpService iPlayerFeedbackKmpService = C384570Evk.LIZ;
        Intrinsics.checkNotNull(iPlayerFeedbackKmpService, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedback.PlayerFeedbackKmpService");
        PlayerFeedbackKmpService playerFeedbackKmpService = (PlayerFeedbackKmpService) iPlayerFeedbackKmpService;
        new ALambdaS839S0100000_8(this, 132);
        playerFeedbackKmpService.getClass();
        C1771670w5y c1771670w5y = new C1771670w5y(this);
        Intrinsics.checkNotNull(iPlayerFeedbackKmpService, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedback.PlayerFeedbackKmpService");
        playerFeedbackKmpService.LIZIZ = c1771670w5y;
        String stringExtra = getIntent().getStringExtra("issueGroup");
        if (stringExtra != null) {
            issueGroup = (IssueGroup) Json.INSTANCE.fromJson(stringExtra, IssueGroup.class);
        } else {
            issueGroup = null;
        }
        PlayerFeedbackDetailScreenParams playerFeedbackDetailScreenParams = new PlayerFeedbackDetailScreenParams();
        playerFeedbackDetailScreenParams.LIZ = issueGroup;
        ComposeView composeView = new ComposeView(this);
        composeView.setContent(new ComposableLambdaImpl(-1297999106, new ALambdaS945S0100000_8(playerFeedbackDetailScreenParams, 39), true));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, composeView);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PlayerFeedbackKmpActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
