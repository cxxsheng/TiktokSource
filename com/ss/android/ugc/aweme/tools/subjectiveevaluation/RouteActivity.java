package com.ss.android.ugc.aweme.tools.subjectiveevaluation;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C2219421Bmz;
import X.C2219431Bn0;
import X.InterfaceC789150Uqk;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.subjectiveevaluation.view.CancelableLoadingDialog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class RouteActivity extends AppCompatActivity {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 985));

    public final CancelableLoadingDialog W3() {
        return (CancelableLoadingDialog) this.a.getValue();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        W3().cancel();
    }

    @Override // android.app.Activity
    public final Intent getIntent() {
        Intent intent = super.getIntent();
        if (intent != null && !SmartRouter.isSmartIntent(intent)) {
            Intent intentSmartIntent = SmartRouter.smartIntent(intent);
            setIntent(intentSmartIntent);
            return intentSmartIntent;
        }
        return intent;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.subjectiveevaluation.RouteActivity", "com_ss_android_ugc_aweme_tools_subjectiveevaluation_RouteActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.subjectiveevaluation.RouteActivity", "com_ss_android_ugc_aweme_tools_subjectiveevaluation_RouteActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = RouteActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(W3());
        final ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(this, 986);
        InterfaceC789150Uqk interfaceC789150Uqk = new InterfaceC789150Uqk() { // from class: X.0jny
            @Override // X.InterfaceC789150Uqk
            public final void onFailedInMainThread(String str, boolean z, int i) {
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccessInMainThread(String str, boolean z) {
            }

            @Override // X.InterfaceC789150Uqk
            public final void onSuccess(String str, boolean z) {
                this.LIZ.W3().dismiss();
                aLambdaS859S0100000_28.invoke();
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str, boolean z) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1186c3, AppContextManager.INSTANCE.getApplicationContext());
                this.LIZ.W3().cancel();
            }

            @Override // X.InterfaceC789150Uqk
            public final void onFailed(String str, boolean z, int i) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1186c3, AppContextManager.INSTANCE.getApplicationContext());
                this.LIZ.W3().cancel();
            }
        };
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        Intrinsics.checkNotNullExpressionValue(iPluginServiceCreateIPluginServicebyMonsterPlugin, "getService(...)");
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.ss.android.ugc.aweme.subjectiveevaluation") && !iPluginServiceCreateIPluginServicebyMonsterPlugin.needUpgradePlugin("com.ss.android.ugc.aweme.subjectiveevaluation")) {
            aLambdaS859S0100000_28.invoke();
            W3().cancel();
            return;
        }
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZIZ = "com.ss.android.ugc.aweme.subjectiveevaluation";
        c2219431Bn0.LIZ = this;
        c2219431Bn0.LIZJ = true;
        c2219431Bn0.LJIIIIZZ = interfaceC789150Uqk;
        C2219421Bmz c2219421BmzLIZ = c2219431Bn0.LIZ();
        Intrinsics.checkNotNullExpressionValue(c2219421BmzLIZ, "build(...)");
        iPluginServiceCreateIPluginServicebyMonsterPlugin.install(c2219421BmzLIZ);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), RouteActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
