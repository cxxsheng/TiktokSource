package com.ss.android.ugc.aweme.opensdk;

import X.C0LEE;
import X.C0LFF;
import X.C0LGZ;
import X.C0LH3;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C535900KtF;
import X.C544260LGb;
import X.C544390LGo;
import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.openplatform.share.ShareCheck;
import com.ss.android.ugc.aweme.openplatform.share.ShareRespHelper;
import com.ss.android.ugc.aweme.openplatform.share.Utils;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import com.ss.android.ugc.aweme.openplatform.share.share.SharePipeline;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class OpenCameraActivity extends AppCompatActivity {
    public static final C544390LGo Companion = new Object() { // from class: X.0LGo
    };
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public Long launchTime;
    public Dialog privacyPolicyDialog;
    public final Lazy shareData$delegate;
    public final Lazy shareLaunchTime$delegate;
    public SharePipeline sharePipeline;

    public boolean com_ss_android_ugc_aweme_opensdk_OpenCameraActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_ss_android_ugc_aweme_opensdk_OpenCameraActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_ss_android_ugc_aweme_opensdk_OpenCameraActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_ss_android_ugc_aweme_opensdk_OpenCameraActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        com_ss_android_ugc_aweme_opensdk_OpenCameraActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_ugc_aweme_opensdk_OpenCameraActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_ss_android_ugc_aweme_opensdk_OpenCameraActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_ss_android_ugc_aweme_opensdk_OpenCameraActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_opensdk_OpenCameraActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private final C0LFF getShareData() {
        return (C0LFF) this.shareData$delegate.getValue();
    }

    public final long getShareLaunchTime() {
        return ((Number) this.shareLaunchTime$delegate.getValue()).longValue();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SharePipeline sharePipeline;
        if (C0LEE.LIZJ().getBackConfig().LIZIZ() == 1 && (sharePipeline = this.sharePipeline) != null) {
            sharePipeline.LJ(this, getShareData());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!this.compositeDisposable.isDisposed()) {
            C535900KtF.LJ("OpenPlatform_SHARE_OpenCameraActivity", "finish compositeDisposable.isDisposed=false");
            this.compositeDisposable.dispose();
        }
    }

    public OpenCameraActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.shareLaunchTime$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS300S0000000_4.get$arr$(784));
        this.shareData$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS843S0100000_12(this, 273));
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
        if (!this.compositeDisposable.isDisposed()) {
            C535900KtF.LJ("OpenPlatform_SHARE_OpenCameraActivity", "finish compositeDisposable.isDisposed=false");
            this.compositeDisposable.dispose();
        }
    }

    public final void startRecordNew() throws Throwable {
        getShareData();
        ShareContext shareContextLJII = getShareData().LJII();
        if (shareContextLJII != null) {
            shareContextLJII.setEnterIntoType(BaseShareContext.EnterIntoType.ENTER_INTO_RECORD);
        }
        C0LGZ c0lgz = new C0LGZ() { // from class: X.0LGq
            @Override // X.C0LGZ, X.InterfaceC544500LGz
            public final void LJII(C0LFF shareData) {
                Intrinsics.checkNotNullParameter(shareData, "shareData");
                this.LIZ.finish();
            }

            @Override // X.C0LGZ, X.InterfaceC544500LGz
            public final void LJIIIIZZ(C0LFF shareData) {
                Intrinsics.checkNotNullParameter(shareData, "shareData");
                C535900KtF.LJ("OpenPlatform_SHARE_OpenCameraActivity", "onStart");
            }

            @Override // X.C0LGZ, X.InterfaceC544500LGz
            public final void LJ(Activity activity, OpenShareResult result) {
                boolean z;
                Intrinsics.checkNotNullParameter(result, "result");
                int shareMobType = result.LIZLLL.getShareMobType() & 61440;
                ShareRespHelper shareRespHelper = new ShareRespHelper(activity);
                if (shareMobType == 8192 && !Intrinsics.areEqual(result.LJFF, Boolean.TRUE)) {
                    z = true;
                } else {
                    z = false;
                }
                shareRespHelper.LIZIZ(result, z);
                try {
                    this.LIZ.finish();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope47.OpenCameraActivity$startRecordNew$callback$1", "onShareResult", "java/lang/Exception", ProfileManager.VERSION);
                    C535900KtF.LIZLLL("OpenPlatform_SHARE_OpenCameraActivity", e);
                }
            }
        };
        SharePipeline sharePipeline = new SharePipeline();
        sharePipeline.LIZLLL(new C544260LGb());
        sharePipeline.LIZLLL(new C0LH3());
        sharePipeline.LIZLLL(c0lgz);
        this.compositeDisposable.add(sharePipeline.LJIIJJI(this, getShareData(), true, null));
        this.sharePipeline = sharePipeline;
        List<String> list = Utils.LIZ;
        Utils.LJIIJJI(this, getShareData().LJ, "aweme://open_platform/record", "click_open_record");
    }

    public static void com_ss_android_ugc_aweme_opensdk_OpenCameraActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(OpenCameraActivity openCameraActivity) {
        com_ss_android_ugc_aweme_opensdk_OpenCameraActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(openCameraActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(openCameraActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ope47.ope105", "com_ss_android_ugc_aweme_opensdk_OpenCameraActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_ugc_aweme_opensdk_OpenCameraActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(OpenCameraActivity openCameraActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(openCameraActivity);
        openCameraActivity.com_ss_android_ugc_aweme_opensdk_OpenCameraActivity__onResume$___twin___();
    }

    public static void com_ss_android_ugc_aweme_opensdk_OpenCameraActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(OpenCameraActivity openCameraActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(openCameraActivity);
        openCameraActivity.com_ss_android_ugc_aweme_opensdk_OpenCameraActivity__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_opensdk_OpenCameraActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(OpenCameraActivity openCameraActivity) {
        openCameraActivity.com_ss_android_ugc_aweme_opensdk_OpenCameraActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(openCameraActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ope47.ope105", "com_ss_android_ugc_aweme_opensdk_OpenCameraActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void com_ss_android_ugc_aweme_opensdk_OpenCameraActivity__onCreate$___twin___(Bundle bundle) {
        if (PreinstallUtils.LIZIZ(this)) {
            super.onCreate(bundle);
            PreinstallUtils.LIZLLL(this, getIntent());
            finish();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
            return;
        }
        super.onCreate(bundle);
        this.launchTime = Long.valueOf(System.currentTimeMillis());
        List<String> list = Utils.LIZ;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        String stringExtra = getIntent().getStringExtra("_aweme_open_sdk_params_client_key");
        if (stringExtra == null) {
            stringExtra = "";
        }
        Utils.LIZ(intent, "shoot", stringExtra);
        List<String> list2 = ShareCheck.LIZ;
        this.privacyPolicyDialog = ShareCheck.LIZ(this, this.privacyPolicyDialog, new ALambdaS843S0100000_12(this, 272));
    }

    public static void com_ss_android_ugc_aweme_opensdk_OpenCameraActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(OpenCameraActivity openCameraActivity, Bundle bundle) {
        String name = openCameraActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(openCameraActivity.getSupportFragmentManager());
        }
        openCameraActivity.com_ss_android_ugc_aweme_opensdk_OpenCameraActivity__onCreate$___twin___(bundle);
    }

    public static boolean com_ss_android_ugc_aweme_opensdk_OpenCameraActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(OpenCameraActivity openCameraActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), openCameraActivity.getClass().getName(), null);
        }
        return openCameraActivity.com_ss_android_ugc_aweme_opensdk_OpenCameraActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
