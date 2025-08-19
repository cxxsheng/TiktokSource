package com.ss.android.ugc.aweme.legoImp.task;

import X.C01ET;
import X.C1070760drT;
import X.C674802dT;
import Y.AObjectS195S0200000_27;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.degrade.experiment.MainActivityRepoReploadOpt;
import com.ss.android.ugc.aweme.experiment.App32BitPreloadOpt;
import com.ss.android.ugc.aweme.experiment.AppLogInitOptAB;
import com.ss.android.ugc.aweme.experiment.ColdStartFeedAdaptionAB;
import com.ss.android.ugc.aweme.experiment.KevaDisablePreloadAB;
import com.ss.android.ugc.aweme.experiment.OptKevaObtainAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelEnablePageAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppEnlargeAuthorArea;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarScrollAngleExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.ability.cloudpile.OcrPileAvoidAB;
import com.ss.android.ugc.aweme.juggle.ability.cloudpile.OcrPileAvoidLogAB;
import com.ss.android.ugc.aweme.keva.KevaPreloadHolder;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lazydata.LazyDataManager;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.pile.clientcount.ClientOcrPileAB;
import com.ss.android.ugc.aweme.player.PlayerHelper;
import com.ss.android.ugc.aweme.teen.api.quality.TeenQualityServiceProxy;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

/* loaded from: classes21.dex */
public class SharePreferencePreloadTask implements LegoTask {
    public boolean a;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        double dTan;
        boolean z;
        boolean z2;
        int i;
        int i2;
        if (!C674802dT.LIZ && !App32BitPreloadOpt.LIZ()) {
            if ((((Number) OptKevaObtainAB.LIZ.getValue()).intValue() & 1) > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("uninstall_prevent_sp", 1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("poi_repo", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("hot_search_caption_sp", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("ktv_mvp", 0);
            }
            KevaPreloadHolder.initFetchable();
            if (KevaPreloadHolder.isRepoPreloadEnable()) {
                for (KevaPreloadHolder.RepoInfo repoInfo : KevaPreloadHolder.getPreloadRepoInfos()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync(repoInfo.name, repoInfo.mode);
                }
            }
            if (!KevaDisablePreloadAB.LIZ()) {
                CrashlyticsWrapper.log("SharePreferencePreloadTask");
                if ((C01ET.LIZ() & 1) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                this.a = z;
                if ((C01ET.LIZ() & 2) == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    if (AppLogInitOptAB.LIZIZ()) {
                        i2 = 0;
                        LIZ(0, context, "MainTabPreferences");
                    } else {
                        i2 = 0;
                    }
                    LIZ(i2, context, "prefs_feed_check");
                    LIZ(4, context, "aweme_user");
                    LIZ(i2, context, "default_config");
                    LIZ(i2, context, "KEY_NEED_UPLOAD_LAUNCHLOG");
                    LIZ(i2, context, "splash_ad_sp");
                    LIZ(i2, context, "aweme-app");
                    if (!AppLogInitOptAB.LIZIZ()) {
                        LIZ(i2, context, "MainTabPreferences");
                    }
                    LIZ(i2, context, "awesome_splash");
                    LIZ(i2, context, "av_settings.xml");
                    LIZ(i2, context, "VideoRecord");
                    LIZJ(context, "live_plugin_enable");
                    LIZJ(context, "custom_channels");
                    LIZJ(context, "app_install_info");
                    LIZJ(context, "com.ss.spipe_setting");
                    LIZJ(context, "av_ab.xml");
                    LIZJ(context, "x2c_error");
                    LIZJ(context, "local_ab_test_config");
                    LIZJ(context, "is_go_profile");
                    LIZJ(context, "enable_douyidou_and_shake");
                    LIZJ(context, "red_point_count");
                    LIZJ(context, "share_theme_data");
                    LIZJ(context, "is_upload_pre_info");
                    LIZJ(context, "umeng_general_config");
                    LIZJ(context, "apps_flyer_cache");
                    LIZJ(context, "ab_test_model");
                    LIZJ(context, "InitialChooseLanguagePreferences");
                    LIZJ(context, "TabStatus");
                    LIZJ(context, "main_swipere_fresh");
                    LIZJ(context, "pref_language_key");
                    LIZJ(context, "USER_PROFILE");
                    LIZJ(context, "douyin_praise_sp");
                    LIZJ(context, "com.ss.android.ugc.aweme");
                    LIZJ(context, "ACCS_SDK");
                    LIZJ(context, "ACCS_SDK_CHANNEL");
                    LIZJ(context, "imbase_0");
                    i = 0;
                } else {
                    if (AppLogInitOptAB.LIZIZ()) {
                        LIZ(0, context, "MainTabPreferences");
                    }
                    LIZ(0, context, "KEY_NEED_UPLOAD_LAUNCHLOG");
                    LIZJ(context, "live_plugin_enable");
                    LIZ(0, context, "splash_ad_sp");
                    LIZ(0, context, "awesome_splash");
                    LIZ(0, context, "default_config");
                    LIZJ(context, "custom_channels");
                    LIZJ(context, "app_install_info");
                    LIZ(0, context, "aweme-app");
                    LIZ(4, context, "aweme_user");
                    LIZJ(context, "com.ss.spipe_setting");
                    LIZJ(context, "av_ab.xml");
                    LIZ(0, context, "av_settings.xml");
                    LIZJ(context, "x2c_error");
                    LIZJ(context, "local_ab_test_config");
                    if (!AppLogInitOptAB.LIZIZ()) {
                        LIZ(0, context, "MainTabPreferences");
                    }
                    LIZJ(context, "is_go_profile");
                    LIZJ(context, "enable_douyidou_and_shake");
                    LIZJ(context, "red_point_count");
                    LIZJ(context, "share_theme_data");
                    LIZJ(context, "is_upload_pre_info");
                    LIZJ(context, "umeng_general_config");
                    LIZJ(context, "apps_flyer_cache");
                    LIZJ(context, "ab_test_model");
                    LIZJ(context, "InitialChooseLanguagePreferences");
                    LIZJ(context, "TabStatus");
                    LIZJ(context, "main_swipere_fresh");
                    LIZJ(context, "pref_language_key");
                    i = 0;
                    LIZ(0, context, "push_setting");
                    LIZJ(context, "USER_PROFILE");
                    LIZ(0, context, "VideoRecord");
                    LIZJ(context, "douyin_praise_sp");
                    LIZJ(context, "com.ss.android.ugc.aweme");
                    LIZJ(context, "ACCS_SDK");
                    LIZJ(context, "ACCS_SDK_CHANNEL");
                    LIZJ(context, "imbase_0");
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("SelectOldCities", i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("music_dislike_keva", i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("history_keva", i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("recommend_history_keva", i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("super_entrance_keva", i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("moment_fusion_");
                sb.append(AccountProxyService.userService().getCurUserId());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync(StringBuilderCache.release(sb), 1);
                AwemePaasTargetUtilsKt.call(new AObjectS195S0200000_27(this, context, 4));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSpSync(context, "test_sp", 0);
                if (TeenQualityServiceProxy.INSTANCE.LIZIZ()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("teen_mode_time_repo", 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("teen_only_time_lock_repo", 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("is_eye_protection_open", 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("teen_auto_play_repo", 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("compliance_setting", 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("privacy_dialog_repo", 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("anti_addiction_display_state", 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("anti_addiction_display_state", 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("EyeProtectionRepo", 1);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("teen_feed_pre_cache", 1);
                }
                ((Keva) LazyDataManager.LIZIZ.getValue()).name();
                ((Keva) LazyDataManager.LIZJ.getValue()).name();
            } else {
                LoadKevaRepoTask.a = true;
            }
            ((Boolean) OcrPileAvoidLogAB.LIZ.getValue()).booleanValue();
            OcrPileAvoidAB.LIZ();
            ClientOcrPileAB.LIZ();
            PlayerHelper.LIZ.getClass();
            ((Boolean) PlayerHelper.LJII.getValue()).booleanValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            DetailPagePanelConfig.LIZIZ.getValue();
            ((Boolean) DppEnlargeAuthorArea.LIZ.getValue()).booleanValue();
            DetailPagePanelEnablePageAB.LIZIZ.getValue();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preload task, duration: ");
            sb2.append(jCurrentTimeMillis2);
            sb2.append(" ms");
            C1070760drT.LIZIZ(StringBuilderCache.release(sb2), true);
            ((Number) ColdStartFeedAdaptionAB.LIZ.getValue()).intValue();
            if (SeekBarScrollAngleExperiment.LIZ() != 90 && SeekBarScrollAngleExperiment.LIZ() > 0 && SeekBarScrollAngleExperiment.LIZ() < 180) {
                dTan = Math.tan(Math.toRadians(SeekBarScrollAngleExperiment.LIZ() / 2.0d));
            } else {
                dTan = 1.0d;
            }
            SeekBarScrollAngleExperiment.LIZIZ = dTan;
            if (((Boolean) MainActivityRepoReploadOpt.LIZ.getValue()).booleanValue()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("key_repo_social_setting", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("familiar_social_setting_keva", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("familiar_keva_v1", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("privacy_monitor", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("sp_ad_open_appback", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("local_user", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("in_burn", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("ec-sdk", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("anti_addiction_display_state", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("c2_landing_optimize_store", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("familiar_tab_landing_result_pitaya", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("nearby_collection", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("C2LandingStore", 0);
            }
        }
    }

    public final void LIZJ(Context context, String str) {
        if (this.a) {
            return;
        }
        KevaSpAopHook.getSharedPreferences(context, str, 0).getInt("douyin", 0);
    }

    public final void LIZ(int i, Context context, String str) {
        KevaSpAopHook.getSharedPreferences(context, str, i).getInt("douyin", 0);
    }
}
