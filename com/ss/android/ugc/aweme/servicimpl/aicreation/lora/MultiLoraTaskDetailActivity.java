package com.ss.android.ugc.aweme.servicimpl.aicreation.lora;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C569790MGg;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.service.IExternalSTService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.servicimpl.aicreation.base.BaseAICreationActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfileMultiPortraitIMJumper;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public final class MultiLoraTaskDetailActivity extends BaseAICreationActivity {
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        Job job = AIProfileMultiPortraitIMJumper.LIZ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        AIProfileMultiPortraitIMJumper.LIZ = null;
    }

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

    @Override // com.ss.android.ugc.aweme.servicimpl.aicreation.base.BaseAICreationActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.lor.MultiLoraTaskDetailActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_MultiLoraTaskDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ser1.aic.lor.MultiLoraTaskDetailActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_MultiLoraTaskDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Serializable serializableExtra;
        IExternalSTService.AIPhotoDetailParticipateParams aIPhotoDetailParticipateParams;
        String name = MultiLoraTaskDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        overridePendingTransition(0, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d02bc);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(false);
        immersionBarWith.navigationBarColor(R.color.__res_0x7f060311);
        immersionBarWith.autoNavigationBarDarkModeEnable(true);
        immersionBarWith.init();
        Intent intent = getIntent();
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("extra_lora_task_detail");
        } else {
            serializableExtra = null;
        }
        if ((serializableExtra instanceof IExternalSTService.AIPhotoDetailParticipateParams) && (aIPhotoDetailParticipateParams = (IExternalSTService.AIPhotoDetailParticipateParams) serializableExtra) != null) {
            aIPhotoDetailParticipateParams.setHideEffectTitle(Boolean.TRUE);
            aIPhotoDetailParticipateParams.setDismissAction(AFLambdaS305S0000000_9.get$arr$(486));
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getAIGroupPhotoService().getClass();
            IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openAIPhotoDetailDialog, params = ");
            sb.append(aIPhotoDetailParticipateParams);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            IMNewShootTogetherDetailDialog.Companion.getClass();
            C569790MGg.LIZ(this, aIPhotoDetailParticipateParams);
            return;
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MultiLoraTaskDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
