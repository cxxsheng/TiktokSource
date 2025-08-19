package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C2236181CXl;
import android.content.Intent;
import android.net.Uri;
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
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCreationToolThemeStyleColorEnable;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.property.AICreationAddEnable;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationCreateLoraActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraPortraitManageActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.duet.MultiLoraDuetPanelActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSaveImgActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSwitchPanelActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.AIProfilePortraitActivity;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationCreateMediumActivity extends AmeSSActivity {
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser1.aic.AICreationCreateMediumActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_AICreationCreateMediumActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ser1.aic.AICreationCreateMediumActivity", "com_ss_android_ugc_aweme_servicimpl_aicreation_AICreationCreateMediumActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String host;
        boolean zIsNightMode;
        boolean zIsNightMode2;
        boolean zIsNightMode3;
        boolean zIsNightMode4;
        boolean zIsNightMode5;
        Uri data;
        Uri data2;
        String name = AICreationCreateMediumActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        boolean booleanExtra = true;
        if (Build.VERSION.SDK_INT != 26) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        overridePendingTransition(0, 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("//");
        Intent intent = getIntent();
        String path = null;
        if (intent != null && (data2 = intent.getData()) != null) {
            host = data2.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        Intent intent2 = getIntent();
        if (intent2 != null && (data = intent2.getData()) != null) {
            path = data.getPath();
        }
        sb.append(path);
        String strRelease = StringBuilderCache.release(sb);
        switch (strRelease.hashCode()) {
            case -2109592255:
                if (strRelease.equals("//tools/ai_creation/lora/portrait/save")) {
                    Intent intent3 = getIntent();
                    if (intent3 != null) {
                        zIsNightMode5 = intent3.getBooleanExtra("force_dark", TiktokSkinHelper.isNightMode());
                    } else {
                        zIsNightMode5 = TiktokSkinHelper.isNightMode();
                    }
                    C2236181CXl.LIZ(zIsNightMode5);
                    Intent intentAddFlags = new Intent(this, (Class<?>) LoraMultiPortraitSaveImgActivity.class).putExtras(getIntent()).addFlags(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
                    Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intentAddFlags);
                    break;
                }
                break;
            case -1996654157:
                if (strRelease.equals("//tools/ai_creation/profile/portrait/lora")) {
                    Intent intent4 = getIntent();
                    if (intent4 != null) {
                        booleanExtra = intent4.getBooleanExtra("force_dark", true);
                    }
                    C2236181CXl.LIZ(booleanExtra);
                    Intent intentAddFlags2 = new Intent(this, (Class<?>) AIProfilePortraitActivity.class).setData(getIntent().getData()).putExtras(getIntent()).addFlags(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
                    Intrinsics.checkNotNullExpressionValue(intentAddFlags2, "addFlags(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intentAddFlags2);
                    break;
                }
                break;
            case -1680038622:
                if (strRelease.equals("//tools/ai_creation/lora/multi/portrait/switch")) {
                    Intent intent5 = getIntent();
                    if (intent5 != null) {
                        zIsNightMode4 = intent5.getBooleanExtra("force_dark", TiktokSkinHelper.isNightMode());
                    } else {
                        zIsNightMode4 = TiktokSkinHelper.isNightMode();
                    }
                    C2236181CXl.LIZ(zIsNightMode4);
                    Intent intentAddFlags3 = new Intent(this, (Class<?>) LoraMultiPortraitSwitchPanelActivity.class).putExtras(getIntent()).addFlags(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
                    Intrinsics.checkNotNullExpressionValue(intentAddFlags3, "addFlags(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intentAddFlags3);
                    break;
                }
                break;
            case -1606856179:
                if (strRelease.equals("//tools/ai_creation/add/lora")) {
                    C2236181CXl.LIZ(false);
                    Intent intent6 = getIntent();
                    if (intent6 != null) {
                        intent6.putExtra("force_dark", false);
                    }
                    Intent intentAddFlags4 = new Intent(this, (Class<?>) AICreationCreateLoraActivity.class).putExtras(getIntent()).addFlags(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
                    Intrinsics.checkNotNullExpressionValue(intentAddFlags4, "addFlags(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intentAddFlags4);
                    break;
                }
                break;
            case -1580316485:
                if (strRelease.equals("//tools/ai_creation/ugc_fusion_tools")) {
                    boolean z = ActivityStack.getPreviousActivity() instanceof VideoRecordNewActivity;
                    if (AigcUgcFusionMainConfig.LIZ() && AigcUgcFusionCreationToolThemeStyleColorEnable.LIZ()) {
                        booleanExtra = TiktokSkinHelper.isNightMode();
                    }
                    Intent intent7 = getIntent();
                    if (intent7 != null) {
                        booleanExtra = intent7.getBooleanExtra("force_dark", booleanExtra);
                    }
                    C2236181CXl.LIZ(booleanExtra);
                    Intent intentAddFlags5 = new Intent(this, (Class<?>) AICreationCreateActivity.class).putExtras(getIntent()).putExtra("inspire_page", z).addFlags(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
                    Intrinsics.checkNotNullExpressionValue(intentAddFlags5, "addFlags(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intentAddFlags5);
                    break;
                }
                break;
            case -942149100:
                if (strRelease.equals("//tools/ai_creation/add")) {
                    if (AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable() && AICreationAddEnable.LIZ()) {
                        Intent intent8 = getIntent();
                        if (intent8 != null) {
                            zIsNightMode3 = intent8.getBooleanExtra("force_dark", TiktokSkinHelper.isNightMode());
                        } else {
                            zIsNightMode3 = TiktokSkinHelper.isNightMode();
                        }
                        C2236181CXl.LIZ(zIsNightMode3);
                        Intent intentAddFlags6 = new Intent(this, (Class<?>) AICreationCreateActivity.class).putExtras(getIntent()).putExtra("type", "normal_custom").addFlags(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
                        Intrinsics.checkNotNullExpressionValue(intentAddFlags6, "addFlags(...)");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intentAddFlags6);
                        break;
                    } else {
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f110444, this);
                        break;
                    }
                }
                break;
            case 402797064:
                if (strRelease.equals("//tools/ai_creation/portrait")) {
                    Intent intent9 = getIntent();
                    if (intent9 != null) {
                        zIsNightMode2 = intent9.getBooleanExtra("force_dark", TiktokSkinHelper.isNightMode());
                    } else {
                        zIsNightMode2 = TiktokSkinHelper.isNightMode();
                    }
                    C2236181CXl.LIZ(zIsNightMode2);
                    getIntent().putExtra("force_dark", zIsNightMode2);
                    Intent intentAddFlags7 = new Intent(this, (Class<?>) AICreationLoraPortraitManageActivity.class).putExtras(getIntent()).addFlags(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
                    Intrinsics.checkNotNullExpressionValue(intentAddFlags7, "addFlags(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intentAddFlags7);
                    break;
                }
                break;
            case 468735386:
                if (strRelease.equals("//tools/ai_creation/multi/lora/duet")) {
                    Intent intent10 = getIntent();
                    if (intent10 != null) {
                        zIsNightMode = intent10.getBooleanExtra("force_dark", TiktokSkinHelper.isNightMode());
                    } else {
                        zIsNightMode = TiktokSkinHelper.isNightMode();
                    }
                    C2236181CXl.LIZ(zIsNightMode);
                    Intent intentAddFlags8 = new Intent(this, (Class<?>) MultiLoraDuetPanelActivity.class).putExtras(getIntent()).addFlags(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
                    Intrinsics.checkNotNullExpressionValue(intentAddFlags8, "addFlags(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intentAddFlags8);
                    break;
                }
                break;
            case 709960115:
                if (strRelease.equals("//tools/ai_creation/add/lora/custom")) {
                    C2236181CXl.LIZ(TiktokSkinHelper.isNightMode());
                    Intent intentAddFlags9 = new Intent(this, (Class<?>) AICreationCreateActivity.class).putExtras(getIntent()).putExtra("type", "lora_custom").addFlags(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
                    Intrinsics.checkNotNullExpressionValue(intentAddFlags9, "addFlags(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intentAddFlags9);
                    break;
                }
                break;
            case 1078298458:
                if (strRelease.equals("//tools/ai_creation/task/invalid")) {
                    Intent intentPutExtras = new Intent(this, (Class<?>) AICreationTaskInvalidActivity.class).putExtras(getIntent());
                    Intrinsics.checkNotNullExpressionValue(intentPutExtras, "putExtras(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intentPutExtras);
                    overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                    break;
                }
                break;
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AICreationCreateMediumActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
