package com.ss.android.ugc.aweme.legoImp.task;

import X.C01ET;
import X.C674802dT;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.App32BitPreloadOpt;
import com.ss.android.ugc.aweme.experiment.AppLogInitOptAB;
import com.ss.android.ugc.aweme.experiment.KevaDisablePreloadAB;
import com.ss.android.ugc.aweme.experiment.OptKevaObtainAB;
import com.ss.android.ugc.aweme.experiment.SharePreferencePreloadDelayExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes21.dex */
public class SharePreferencePreloadForNotInLaunchTask implements LegoTask {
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
        if (((Boolean) SharePreferencePreloadDelayExperiment.LIZ.getValue()).booleanValue()) {
            return WorkType.BOOT_FINISH;
        }
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        boolean z;
        int i;
        if (!C674802dT.LIZ && !App32BitPreloadOpt.LIZ()) {
            boolean z2 = true;
            if ((((Number) OptKevaObtainAB.LIZ.getValue()).intValue() & 1) > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("nearby_collection", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("CoinGlobalManager", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("keva_familiar_dot", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("mutual_friend_comment_setting_status", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("use_local_time", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("skylight_repo", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("ad_share_panel_dislike", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("uidwise_browse_record_permission", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("TeenageModeSetting", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("keva_has_insert_clean_guide_store_key", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("older_guide_repo_name", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("history_entrance", 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("privacy_monitor", 0);
            }
            if (!KevaDisablePreloadAB.LIZ()) {
                CrashlyticsWrapper.log("SharePreferencePreloadForNotInLaunchTask");
                if ((C01ET.LIZ() & 1) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                this.a = z;
                if ((C01ET.LIZ() & 2) != 2) {
                    z2 = false;
                }
                if (z2) {
                    if (AppLogInitOptAB.LIZIZ()) {
                        i = 0;
                        LIZ(0, context, "applog_stats");
                    } else {
                        i = 0;
                    }
                    LIZ(i, context, "ttnet_tnc_config");
                    LIZ(i, context, "app_setting");
                    LIZ(i, context, "push_setting");
                    LIZ(i, context, "live-app-core-sdk");
                    LIZ(i, context, "guide");
                    LIZ(i, context, "long_video_mock");
                    LIZ(i, context, "share_setting_preference");
                    LIZ(i, context, "search");
                    LIZ(i, context, "aweme-userupdate-hooker");
                    LIZ(i, context, "sp_show_share_guide_cache");
                    LIZ(i, context, "aweme_local_video");
                    LIZ(i, context, "aweme_feed_cookie_store");
                    if (!AppLogInitOptAB.LIZIZ()) {
                        LIZ(i, context, "applog_stats");
                    }
                    LIZ(i, context, "plugin_visit_log");
                    LIZJ(context, "ai_music");
                    LIZJ(context, "settings");
                    LIZJ(context, "DeviceSettingSp");
                    LIZJ(context, "PoiPreferences");
                    LIZJ(context, "VerifyActionManager");
                } else {
                    i = 0;
                    if (AppLogInitOptAB.LIZIZ()) {
                        LIZ(0, context, "applog_stats");
                    }
                    LIZ(0, context, "aweme_feed_cookie_store");
                    if (!AppLogInitOptAB.LIZIZ()) {
                        LIZ(0, context, "applog_stats");
                    }
                    LIZ(0, context, "guide");
                    LIZJ(context, "ai_music");
                    LIZ(0, context, "search");
                    LIZ(0, context, "aweme_local_video");
                    LIZ(0, context, "live-app-core-sdk");
                    LIZ(0, context, "aweme-userupdate-hooker");
                    LIZ(0, context, "prefs_feed_check");
                    LIZ(0, context, "sp_show_share_guide_cache");
                    LIZ(0, context, "share_setting_preference");
                    LIZ(0, context, "ttnet_tnc_config");
                    LIZJ(context, "settings");
                    LIZ(0, context, "app_setting");
                    LIZJ(context, "DeviceSettingSp");
                    LIZ(0, context, "long_video_mock");
                    LIZ(0, context, "push_setting");
                    LIZJ(context, "PoiPreferences");
                    LIZ(0, context, "plugin_visit_log");
                    LIZJ(context, "VerifyActionManager");
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("TTSettingData", i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("first_install_version", i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("user_reminded_keva", i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("dou_lab_switch", i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSpSync(context, "music_sp", i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSpSync(context, "setting_repo_sp", i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSpSync(context, "CommercePreferences", i);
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
        KevaSpAopHook.getSharedPreferences(context, str, 0).getInt("douyin", 0);
    }
}
