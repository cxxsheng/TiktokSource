package com.ss.android.excitingvideo;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C21456018rD;
import X.C444440HOd;
import Y.ARunnableS380S0100000_44;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.sdk.ExcitingVideoFragment;
import com.ss.android.excitingvideo.sdk.IFragmentCloseListener;
import com.ss.android.excitingvideo.sdk.InnerVideoAd;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.utils.UIUtils;
import com.ss.android.excitingvideo.utils.ViewUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class ExcitingVideoActivity extends FragmentActivity implements IFragmentCloseListener {
    public static final /* synthetic */ int d = 0;
    public ExcitingAdParamsModel a;
    public C21456018rD b = C21456018rD.LJ;
    public ExcitingVideoFragment c;

    @Override // com.ss.android.excitingvideo.sdk.IFragmentCloseListener
    public final void closeFragment() {
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        RewardLogUtils.aLogInfo("ExcitingVideoActivity onDestroy()");
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        C21456018rD c21456018rD = this.b;
        if (c21456018rD != null && c21456018rD != C21456018rD.LJ) {
            overridePendingTransition(c21456018rD.LIZ(), this.b.LIZIZ());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ExcitingVideoFragment excitingVideoFragment = this.c;
        if (excitingVideoFragment == null || !excitingVideoFragment.onBackPressed()) {
            super.onBackPressed();
        }
        RewardLogUtils.aLogInfo("ExcitingVideoActivity onBackPressed()");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        RewardLogUtils.aLogInfo("ExcitingVideoActivity onPause()");
        BDARExecutors.INSTANCE.background().execute(new ARunnableS380S0100000_44(this, 21));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        RewardLogUtils.aLogInfo("ExcitingVideoActivity onResume()");
        UIUtils.fitFullScreen(this);
        BDARExecutors.INSTANCE.background().execute(new ARunnableS380S0100000_44(this, 20));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.exc.exc5", "cossanexc1exc10cobysys1ent2on", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.exc.exc5", "cossanexc1exc10cossanugawlaact4on", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final <T extends View> T findViewById(int i) {
        T t2 = (T) super.findViewById(i);
        if (t2 == null && ViewUtils.isViewIdGenerated(i)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can not find View By generatedId: ");
            sb.append(i);
            RewardLogUtils.error(StringBuilderCache.release(sb));
            return (T) super.findViewById(R.id._07q_res_0x7f0ab0c6);
        }
        return t2;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.exc5", "INVOKESPECIAL_com_ss_android_excitingvideo_ExcitingVideoActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        RewardLogUtils.aLogInfo("ExcitingVideoActivity: activity config change");
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) throws JSONException {
        ActivityManager.MemoryInfo memoryInfo;
        long j;
        boolean z;
        long j2;
        VideoAd videoAd;
        Object systemService;
        ActivityManager activityManager;
        Context applicationContext;
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("reward_restore_with_hook_classloader", true);
        int i = C444440HOd.LIZ;
        try {
            IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
            if (iAppContextDepend != null && (applicationContext = iAppContextDepend.getApplicationContext()) != null) {
                systemService = applicationContext.getSystemService("activity");
            } else {
                systemService = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.RewardedAdCpuUtils", "gmem2i", "java/lang/Exception", ProfileManager.VERSION);
            RewardLogUtils.error("getMemoryInfo error", e);
        }
        if ((systemService instanceof ActivityManager) && (activityManager = (ActivityManager) systemService) != null) {
            memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
        } else {
            memoryInfo = null;
        }
        if (memoryInfo != null) {
            z = memoryInfo.lowMemory;
            j = memoryInfo.availMem;
            j2 = memoryInfo.threshold;
        } else {
            j = 0;
            z = false;
            j2 = 0;
        }
        String str = String.format("ExcitingVideoActivity: activity recreate, isLowMemory=%b, availMem=%dKB, threshold=%dKB", Boolean.valueOf(z), Long.valueOf(j / 1024), Long.valueOf(j2 / 1024));
        RewardLogUtils.aLogInfo(str);
        if (this.a != null) {
            videoAd = InnerVideoAd.inst().getVideoAd(this.a.getAdFrom(), this.a.getCreatorId());
        } else {
            videoAd = null;
        }
        ExcitingSdkMonitorUtils.monitorLogInfo(videoAd, 23, str, null, 1);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        boolean z;
        VideoAd videoAd;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        this.a = (ExcitingAdParamsModel) getIntent().getParcelableExtra("extra_ad_params_model");
        boolean booleanExtra = getIntent().getBooleanExtra("extra_is_draw_reward_page", false);
        ExcitingAdParamsModel excitingAdParamsModel = this.a;
        if (excitingAdParamsModel != null) {
            C21456018rD activityTransitionAnimStyle = excitingAdParamsModel.getActivityTransitionAnimStyle();
            this.b = activityTransitionAnimStyle;
            if (activityTransitionAnimStyle.LJ()) {
                overridePendingTransition(this.b.LIZJ(), this.b.LIZLLL());
            }
        }
        requestWindowFeature(1);
        if (bundle != null && bundle.getBoolean("reward_restore_with_hook_classloader", false)) {
            z = true;
        } else {
            z = false;
        }
        super.onCreate(bundle);
        if (z) {
            if (this.a != null) {
                videoAd = InnerVideoAd.inst().getVideoAd(this.a.getAdFrom(), this.a.getCreatorId());
            } else {
                videoAd = null;
            }
            ExcitingSdkMonitorUtils.monitorLogInfo(videoAd, 20, String.format("ExcitingVideoActivity: activity is restored, isDrawRewardPage = %b", Boolean.valueOf(booleanExtra)), null, 1);
            BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
            if (!booleanExtra ? !(settings == null || !settings.LJIIL()) : !(settings == null || !settings.LJIILIIL())) {
                RewardLogUtils.aLogInfo("ExcitingVideoActivity: enableFinishRestoreActivity == true, activity start finish");
                finish();
                return;
            }
            RewardLogUtils.aLogError("ExcitingVideoActivity: enableFinishRestoreActivity == false, unknown status", null);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(getWindow(), 1024, 1024);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2cdf);
        try {
            ExcitingVideoFragment excitingVideoFragment = new ExcitingVideoFragment();
            excitingVideoFragment.setParamsModel(this.a);
            excitingVideoFragment.setFragmentCloseListener(this);
            this.c = excitingVideoFragment;
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.h0e, excitingVideoFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.exc5", "cadfr", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        RewardLogUtils.aLogInfo("ExcitingVideoActivity onCreate()");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
