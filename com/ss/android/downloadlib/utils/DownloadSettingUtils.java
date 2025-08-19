package com.ss.android.downloadlib.utils;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadSettingUtils {
    public static final String TAG = "DownloadSettingUtils";

    public static boolean checkEnableDownloadChainOpt() {
        TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
        if (tTDownloadSettingsModel != null && tTDownloadSettingsModel.getEnableDownloadChainProcessOpt() == 1) {
            return true;
        }
        return false;
    }

    public static JSONObject getAdSettingJson() {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider != null) {
            return iAdSDKSettingsProvider.getTTDownloaderAdSettings().optJSONObject("ad");
        }
        return new JSONObject();
    }

    public static long getInstallInterval() {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider != null) {
            long jOptLong = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optLong("start_install_interval");
            if (jOptLong != 0) {
                return jOptLong;
            }
        }
        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    public static long getNextInstallMinInterval() {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider != null) {
            long jOptLong = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optLong("next_install_min_interval");
            if (jOptLong != 0) {
                return jOptLong;
            }
        }
        return ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }

    public static long interceptInnerTryStartDownloadTimeMs() {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider == null) {
            return 6000L;
        }
        return iAdSDKSettingsProvider.getTTDownloaderAdSettings().optLong("intercept_inner_start_download", 6000L);
    }

    public static boolean isEnableStartInstallAgain() {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("is_enable_start_install_again") == 1) {
            return true;
        }
        return false;
    }

    public static boolean enablePopUpUnInstalledModel() {
        JSONObject adSettingJson = getAdSettingJson();
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (adSettingJson == null) {
            return false;
        }
        if ((iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("uninstalled_retain_with_pop_up", 0) != 1) && adSettingJson.optInt("uninstalled_retain_with_pop_up", 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean enablePopUpUnfinishedModel() {
        JSONObject adSettingJson = getAdSettingJson();
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (adSettingJson == null) {
            return false;
        }
        if ((iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("unfinished_retain_with_pop_up", 0) != 1) && adSettingJson.optInt("unfinished_retain_with_pop_up", 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean enablePushUnInstalledModel() {
        JSONObject adSettingJson = getAdSettingJson();
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (adSettingJson == null) {
            return false;
        }
        if ((iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("uninstalled_retain_with_push", 0) != 1) && adSettingJson.optInt("uninstalled_retain_with_push", 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean enablePushUnfinishedModel() {
        JSONObject adSettingJson = getAdSettingJson();
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (adSettingJson == null) {
            return false;
        }
        if ((iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("unfinished_retain_with_push", 0) != 1) && adSettingJson.optInt("unfinished_retain_with_push", 0) != 1) {
            return false;
        }
        return true;
    }

    public static JSONObject generateSegmentSettings() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("thread_count", 4);
            jSONObject.putOpt("ip_strategy", 2);
            jSONObject.putOpt("ratio_segment", 1);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.DownloadSettingUtils", "generateSegmentSettings", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "generateSegmentSettings", "在构建分块下载配置时出现问题");
            return jSONObject;
        }
    }

    public static int getSavePathType(DownloadSetting downloadSetting) {
        return downloadSetting.optInt("external_storage_permission_path_type", 0);
    }

    public static boolean checkEnableGetRedirectDownloadUrl(NativeDownloadModel nativeDownloadModel) {
        if (getSetting(nativeDownloadModel).optInt("enable_get_redirect_download_url", 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean checkIfInsertAppendInApkEnabled(NativeDownloadModel nativeDownloadModel) {
        if (getSetting(nativeDownloadModel).optInt("enable_insert_append_in_apk", 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean checkIfOverrideEnabled(NativeDownloadModel nativeDownloadModel) {
        if (getSetting(nativeDownloadModel).optInt("enable_channel_override", 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean cleanAppCacheDir(int i) {
        if (DownloadSetting.obtain(i).optInt("clean_app_cache_dir", 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean cleanSpaceEnable(int i) {
        if (DownloadSetting.obtain(i).optInt("clean_space_switch", 0) != 1) {
            return false;
        }
        return true;
    }

    public static long getFetchApkHeadTimeout(int i) {
        return DownloadSetting.obtain(i).optLong("clean_fetch_apk_head_time_out", 800L);
    }

    public static boolean getInstallGuideEnable(int i) {
        if (DownloadSetting.obtain(i).optInt("install_guide_switch", 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean getInstallGuideHuaweiEnable(int i) {
        if (DownloadSetting.obtain(i).optInt("install_guide_huawei", 1) == 1) {
            return true;
        }
        return false;
    }

    public static String getInstallGuideLottieUrlHuawei(int i) {
        return DownloadSetting.obtain(i).optString("install_guide_lottie_url_huawei");
    }

    public static String getInstallGuideLottieUrlOppo(int i) {
        return DownloadSetting.obtain(i).optString("install_guide_lottie_url_kllk");
    }

    public static String getInstallGuideLottieUrlVivo(int i) {
        return DownloadSetting.obtain(i).optString("install_guide_lottie_url_vivo");
    }

    public static String getInstallGuideLottieUrlXiaomi(int i) {
        return DownloadSetting.obtain(i).optString("install_guide_lottie_url_xiaomi");
    }

    public static boolean getInstallGuideOppoEnable(int i) {
        if (DownloadSetting.obtain(i).optInt("install_guide_kllk", 1) == 1) {
            return true;
        }
        return false;
    }

    public static long getInstallGuideShowTime(int i) {
        return DownloadSetting.obtain(i).optLong("install_guide_show_time", PageSessionHandleDelay.DEFAULT);
    }

    public static boolean getInstallGuideVivoEnable(int i) {
        if (DownloadSetting.obtain(i).optInt("install_guide_vivo", 1) == 1) {
            return true;
        }
        return false;
    }

    public static boolean getInstallGuideXiaomiEnable(int i) {
        if (DownloadSetting.obtain(i).optInt("install_guide_xiaomi", 1) == 1) {
            return true;
        }
        return false;
    }

    public static int getInstallHijackDays(int i) {
        return DownloadSetting.obtain(i).optInt("install_hijack_days", 15);
    }

    public static int getInstallHijackInterval(int i) {
        return DownloadSetting.obtain(i).optInt("install_guide_interval", 3);
    }

    public static double getInstallHijackRatio(int i) {
        return DownloadSetting.obtain(i).optDouble("install_hijack_ratio", 0.5d);
    }

    public static int getSavePathType(DownloadModel downloadModel) {
        return getSavePathType(getSetting(downloadModel));
    }

    public static DownloadSetting getSetting(DownloadModel downloadModel) {
        return DownloadSetting.obtain(getTaskSettingJson(downloadModel));
    }

    public static long getStorageMinSize(int i) {
        return DownloadSetting.obtain(i).optLong("storage_min_size", 0L);
    }

    public static double minInstallSize(int i) {
        return DownloadSetting.obtain(i).optDouble("clean_min_install_size", 0.0d);
    }

    public static boolean shouldModifyApkName(DownloadSetting downloadSetting) {
        if (downloadSetting == null || downloadSetting.optInt("kllk_need_rename_apk", 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean shouldRequestAppStorePermit(DownloadModel downloadModel) {
        if (getSetting(downloadModel).optInt("enable_appstore_permit_request", 1) == 1) {
            return true;
        }
        return false;
    }

    public static boolean shouldRollbackLandingPage(DownloadModel downloadModel) {
        if (getSetting(downloadModel).optInt("enable_appstore_compliance_rollback", 1) == 1) {
            return true;
        }
        return false;
    }

    public static boolean checkInstallFinishComplianceOptRollBack(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel != null) {
            if (getSetting(nativeDownloadModel).optInt("download_install_finish_opt_rollback_switch", 0) == 1) {
                return true;
            }
            return false;
        }
        if (GlobalInfo.getDownloadSettings().optInt("download_install_finish_opt_rollback_switch", 0) == 1) {
            return true;
        }
        return false;
    }

    public static boolean checkQuickAppOpenDelayCheckOpen(DownloadModel downloadModel) {
        if (downloadModel == null || getSetting(downloadModel).optInt("need_do_delay_check_for_quick_app", 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean checkSpecialAppLinkOpenUrlScheme(String str) {
        JSONArray jSONArrayOptJSONArray;
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider != null) {
            jSONArrayOptJSONArray = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optJSONArray("special_applink_open_url_scheme_white_list");
        } else {
            jSONArrayOptJSONArray = null;
        }
        return checkWhiteList(jSONArrayOptJSONArray, str);
    }

    public static boolean checkSpecialAppLinkPackageName(String str) {
        JSONArray jSONArrayOptJSONArray;
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider != null) {
            jSONArrayOptJSONArray = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optJSONArray("special_applink_package_name_white_list");
        } else {
            jSONArrayOptJSONArray = null;
        }
        return checkWhiteList(jSONArrayOptJSONArray, str);
    }

    public static boolean cleanSpaceBeforeDownloadSwitch(int i) {
        if (DownloadSetting.obtain(i).optLong("clean_space_before_download_switch", 0L) == 1) {
            return true;
        }
        return false;
    }

    public static boolean fetchApkSizeSwitch(int i) {
        if (DownloadSetting.obtain(i).optLong("clean_fetch_apk_switch", 0L) == 1) {
            return true;
        }
        return false;
    }

    public static boolean checkEnableStarFailDownloadResume(NativeDownloadModel nativeDownloadModel) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (getSetting(nativeDownloadModel).optInt("enable_star_non_ad_fail_download_resume", 0) != 1 && (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_star_non_ad_fail_download_resume", 0) != 1)) {
            return false;
        }
        return true;
    }

    public static boolean checkPackageNameEnableOrderMessage(NativeDownloadModel nativeDownloadModel) {
        JSONArray jSONArrayOptJSONArray = getSetting(nativeDownloadModel).optJSONArray("package_name_white_list_for_order_download_message_retain");
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取的预约下载站内信挽留白名单为:");
        sb.append(jSONArrayOptJSONArray);
        tTDownloaderLogger.innerLogD(str, "checkPackageNameEnableOrderMessage", StringBuilderCache.release(sb));
        return checkWhiteList(jSONArrayOptJSONArray, nativeDownloadModel.getPackageName());
    }

    public static boolean checkSpecialAppLinkOptOpen(NativeDownloadModel nativeDownloadModel) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (nativeDownloadModel != null) {
            if (getSetting(nativeDownloadModel).optInt("enable_special_applink_opt", 0) == 1) {
                return true;
            }
            return false;
        }
        if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_special_applink_opt", 0) == 1) {
            return true;
        }
        return false;
    }

    public static boolean enableBpeaCert(long j) {
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if ((nativeDownloadModel != null && getSetting(nativeDownloadModel).optInt("enable_jump_intent_bpea_cert", 0) == 1) || (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_jump_intent_bpea_cert", 0) == 1)) {
            return true;
        }
        return false;
    }

    public static int getPauseOptimiseCount(NativeDownloadModel nativeDownloadModel) {
        if (!nativeDownloadModel.isAd()) {
            if (getAdSettingJson() == null) {
                return 2;
            }
            return getSetting(nativeDownloadModel).optInt("cancel_pause_optimise_show_dialog_count", 2);
        }
        return getSetting(nativeDownloadModel).optInt("cancel_pause_optimise_show_dialog_count", 2);
    }

    public static DownloadSetting getSetting(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel == null) {
            return DownloadSetting.obtainGlobal();
        }
        if (nativeDownloadModel.getDownloadId() != 0) {
            return DownloadSetting.obtain(nativeDownloadModel.getDownloadId());
        }
        if (nativeDownloadModel.isAd()) {
            return DownloadSetting.obtain(getAdSettingJson());
        }
        if (nativeDownloadModel.getDownloadSettings() != null) {
            return DownloadSetting.obtain(nativeDownloadModel.getDownloadSettings());
        }
        return DownloadSetting.obtainGlobal();
    }

    public static JSONObject getTaskSettingJson(DownloadModel downloadModel) {
        if (downloadModel == null) {
            return null;
        }
        if (downloadModel.isAd()) {
            return ToolUtils.mergeJson(getAdSettingJson(), downloadModel.getDownloadSettings());
        }
        return downloadModel.getDownloadSettings();
    }

    public static boolean pauseReserveOnWifiIsOpen(NativeDownloadModel nativeDownloadModel) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (((iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("pause_reserve_on_wifi", 0) == 1) || getSetting(nativeDownloadModel).optInt("pause_reserve_on_wifi", 0) == 1) && nativeDownloadModel.enableNewActivity()) {
            return true;
        }
        return false;
    }

    public static boolean shouldOpenMarketBySettings(boolean z) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("disable_market") == 1) {
            return false;
        }
        if (z && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("disable_lp_market") == 1) {
            return false;
        }
        if (iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("disable_smartisan_market", 1) == 1 && RomUtils.isSmartisan()) {
            return false;
        }
        return true;
    }

    public static JSONObject appendFailDownloadResumeSetting(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ad结构下的settings为");
        sb.append(jSONObject);
        tTDownloaderLogger.innerLogD(str, "checkDownloadSetting", StringBuilderCache.release(sb));
        ToolUtils.safePut(jSONObject2, "failed_resume_max_hours", Double.valueOf(jSONObject.optDouble("failed_resume_max_hours", 72.0d)));
        ToolUtils.safePut(jSONObject2, "failed_resume_min_hours", Double.valueOf(jSONObject.optDouble("failed_resume_min_hours", 12.0d)));
        ToolUtils.safePut(jSONObject2, "failed_resume_max_count", Integer.valueOf(jSONObject.optInt("failed_resume_max_count", 0)));
        ToolUtils.safePut(jSONObject2, "auto_install_when_resume", Integer.valueOf(jSONObject.optInt("auto_install_when_resume", 0)));
        ToolUtils.safePut(jSONObject2, "failed_resume_need_wait_wifi", Integer.valueOf(jSONObject.optInt("failed_resume_need_wait_wifi", 0)));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("在接口方法内返回的任务级settings为");
        sb2.append(jSONObject2);
        tTDownloaderLogger.innerLogD(str, "checkDownloadSetting", StringBuilderCache.release(sb2));
        return jSONObject2;
    }

    public static boolean checkJumpManagementOpen(NativeDownloadModel nativeDownloadModel) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        try {
            if (nativeDownloadModel.isFromGameUnionLive()) {
                JSONObject adSettingJson = getAdSettingJson();
                if (adSettingJson != null) {
                    if (adSettingJson.optInt("cancel_pause_optimise_switch", 0) != 1) {
                        return false;
                    }
                    return true;
                }
                if (getSetting(nativeDownloadModel).optInt("cancel_pause_optimise_switch", 0) != 1) {
                    return false;
                }
                return true;
            }
            if (!nativeDownloadModel.isAd()) {
                JSONObject adSettingJson2 = getAdSettingJson();
                if (adSettingJson2 == null || adSettingJson2.optInt("cancel_pause_optimise_switch", 0) != 1) {
                    return false;
                }
                return true;
            }
            if (DownloadSetting.obtain(nativeDownloadModel.getDownloadId()).optInt("cancel_pause_optimise_switch", 0) != 1 && (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("cancel_pause_optimise_switch", 0) != 1)) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.DownloadSettingUtils", "checkJumpManagementOpen", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e, "check jump management open error");
            return false;
        }
    }

    public static JSONObject checkNonAdFailResumeDownload(NativeDownloadModel nativeDownloadModel) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        JSONObject jSONObjectOptJSONObject = null;
        if (nativeDownloadModel != null && checkEnableStarFailDownloadResume(nativeDownloadModel)) {
            boolean zCheckFromStar = ToolUtils.checkFromStar(nativeDownloadModel);
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("是否来自星图?");
            sb.append(zCheckFromStar);
            tTDownloaderLogger.innerLogD(str, "checkDownloadSetting", StringBuilderCache.release(sb));
            if (zCheckFromStar) {
                tTDownloaderLogger.innerLogD(str, "checkDownloadSetting", "需要针对星图场景优化settings注入策略");
                AdEventHandler.getInstance().sendUserEvent("bdal_enable_star_non_ad_fail_download_resume", null, nativeDownloadModel);
                if (iAdSDKSettingsProvider != null) {
                    jSONObjectOptJSONObject = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optJSONObject("ad");
                }
                return appendFailDownloadResumeSetting(jSONObjectOptJSONObject);
            }
            tTDownloaderLogger.innerLogD(str, "checkDownloadSetting", "不符合优化场景，不进行处理");
        }
        return null;
    }

    public static boolean pauseCancelReserveOnWifiIsOpen(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel.isFromGameUnionLive()) {
            JSONObject adSettingJson = getAdSettingJson();
            if (adSettingJson != null) {
                if (adSettingJson.optInt("cancel_pause_optimise_wifi_retain_switch", 0) == 1) {
                    return true;
                }
                return false;
            }
            if (getSetting(nativeDownloadModel).optInt("cancel_pause_optimise_wifi_retain_switch", 0) == 1) {
                return true;
            }
            return false;
        }
        if (!nativeDownloadModel.isAd()) {
            JSONObject adSettingJson2 = getAdSettingJson();
            if (adSettingJson2 != null && adSettingJson2.optInt("cancel_pause_optimise_wifi_retain_switch", 0) == 1) {
                return true;
            }
            return false;
        }
        if (getSetting(nativeDownloadModel).optInt("cancel_pause_optimise_wifi_retain_switch", 0) == 1 && nativeDownloadModel.enableNewActivity()) {
            return true;
        }
        return false;
    }

    public static boolean whetherDisableInGameLive(NativeDownloadModel nativeDownloadModel) {
        String strOptString;
        if (nativeDownloadModel != null && nativeDownloadModel.getExtra() != null) {
            strOptString = nativeDownloadModel.getExtra().optString("product_type");
        } else {
            strOptString = "";
        }
        if ((DownloadSetting.obtain(nativeDownloadModel.getDownloadId()).optInt("cancel_pause_optimise_disable_game_live", 0) != 1 && getSetting(nativeDownloadModel).optInt("cancel_pause_optimise_disable_game_live", 0) != 1) || nativeDownloadModel.getCallScene() != 8 || !TextUtils.equals(strOptString, "live_union")) {
            return false;
        }
        return true;
    }

    public static boolean checkWhiteList(JSONArray jSONArray, String str) {
        return checkWhiteList(jSONArray, str, false);
    }

    public static boolean checkSpecialAppLinkOpenUrlScheme(NativeDownloadModel nativeDownloadModel, String str) {
        JSONArray jSONArrayOptJSONArray;
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (nativeDownloadModel == null) {
            if (iAdSDKSettingsProvider != null) {
                jSONArrayOptJSONArray = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optJSONArray("special_applink_open_url_scheme_white_list");
            } else {
                jSONArrayOptJSONArray = null;
            }
        } else {
            jSONArrayOptJSONArray = getSetting(nativeDownloadModel).optJSONArray("special_applink_open_url_scheme_white_list");
        }
        return checkWhiteList(jSONArrayOptJSONArray, str);
    }

    public static boolean checkSpecialAppLinkPackageName(NativeDownloadModel nativeDownloadModel, String str) {
        JSONArray jSONArrayOptJSONArray;
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (nativeDownloadModel == null) {
            if (iAdSDKSettingsProvider != null) {
                jSONArrayOptJSONArray = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optJSONArray("special_applink_package_name_white_list");
            } else {
                jSONArrayOptJSONArray = null;
            }
        } else {
            jSONArrayOptJSONArray = getSetting(nativeDownloadModel).optJSONArray("special_applink_package_name_white_list");
        }
        return checkWhiteList(jSONArrayOptJSONArray, str);
    }

    public static boolean enableLandingPageDownloadBugfix(DownloadModel downloadModel, DownloadModel downloadModel2) {
        if ((downloadModel.getDeepLink() == null || TextUtils.isEmpty(downloadModel.getDeepLink().getWebUrl()) || downloadModel2.getDeepLink() == null || !TextUtils.equals(downloadModel.getDeepLink().getWebUrl(), downloadModel2.getDeepLink().getWebUrl())) && getSetting(downloadModel2).optInt("bugfix_landing_page_action_no_model", 1) == 1) {
            return true;
        }
        return false;
    }

    public static boolean checkEnableSegmentDownload(DownloadModel downloadModel, JSONObject jSONObject) throws JSONException {
        boolean z;
        JSONObject taskSettingJson = getTaskSettingJson(downloadModel);
        boolean z2 = false;
        if (taskSettingJson == null) {
            return false;
        }
        if (taskSettingJson.optInt("ad_segment_download_switch", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        ToolUtils.safePut(jSONObject, "ad_segment_download_switch", Boolean.valueOf(z));
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前是否命中分块下载的开关:");
        sb.append(z);
        tTDownloaderLogger.innerLogD(str, "checkEnableSegmentDownload", StringBuilderCache.release(sb));
        if (!z) {
            return false;
        }
        JSONArray jSONArrayOptJSONArray = taskSettingJson.optJSONArray("ad_segment_download_white_list");
        ToolUtils.safePut(jSONObject, "ad_segment_download_white_list", jSONArrayOptJSONArray);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("获取到的分块下载包名白名单为:");
        sb2.append(jSONArrayOptJSONArray);
        tTDownloaderLogger.innerLogD(str, "checkEnableSegmentDownload", StringBuilderCache.release(sb2));
        if (taskSettingJson.optInt("enable_package_name_fuzzy_mapping", 0) == 1) {
            z2 = true;
        }
        return checkWhiteList(jSONArrayOptJSONArray, downloadModel.getPackageName(), z2);
    }

    public static boolean checkPackageDownloadPriority(DownloadModel downloadModel, JSONObject jSONObject) throws JSONException {
        JSONObject taskSettingJson = getTaskSettingJson(downloadModel);
        boolean z = false;
        if (taskSettingJson == null) {
            return false;
        }
        if (taskSettingJson.optInt("ad_package_download_max_priority_switch", 0) == 1) {
            z = true;
        }
        ToolUtils.safePut(jSONObject, "ad_package_download_priority_switch", Boolean.valueOf(z));
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前是否命中提高下载优先级的开关:");
        sb.append(z);
        tTDownloaderLogger.innerLogD(str, "checkPackageDownloadPriority", StringBuilderCache.release(sb));
        if (z) {
            return true;
        }
        JSONArray jSONArrayOptJSONArray = taskSettingJson.optJSONArray("ad_package_download_max_priority_white_list");
        ToolUtils.safePut(jSONObject, "ad_package_download_priority_white_list", jSONArrayOptJSONArray);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("获取到提高下载优先级的白名单为:");
        sb2.append(jSONArrayOptJSONArray);
        tTDownloaderLogger.innerLogD(str, "checkPackageDownloadPriority", StringBuilderCache.release(sb2));
        return checkWhiteList(jSONArrayOptJSONArray, downloadModel.getPackageName());
    }

    public static boolean enableRuntimeAbility(JSONObject jSONObject, String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) == null || jSONObjectOptJSONObject.optInt(str2, 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean checkWhiteList(JSONArray jSONArray, String str, boolean z) {
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (z) {
                    String[] strArrSplit = str.split("\\.");
                    String[] strArrSplit2 = strOptString.split("\\.");
                    int length = strArrSplit.length;
                    int length2 = strArrSplit2.length;
                    if (length == length2) {
                        return TextUtils.equals(str.replaceAll("\\d+$", ""), strOptString);
                    }
                    if (length > length2 && TextUtils.equals(strArrSplit[length - 1], "bytedance")) {
                        return TextUtils.equals(str.substring(0, (length - 9) - 2), strOptString);
                    }
                } else if (TextUtils.equals(strOptString, str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
