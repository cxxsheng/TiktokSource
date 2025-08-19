package com.ss.android.downloadlib.utils;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.AppInfo;
import com.ss.android.download.api.runtime.IAdUserInfoProvider;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl;
import com.ss.android.downloadlib.DownloadAdRuntimeInitializer;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadTaskQueueManagementManager;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.compliance.OriginUrlCache;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.downloadlib.downloader.NotificationPermissionHelperKt;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.socialbase.appdownloader.AppUtils;
import com.ss.android.socialbase.appdownloader.util.AnUtils;
import com.ss.android.socialbase.appdownloader.util.HarmonyUtils;
import com.ss.android.socialbase.appdownloader.util.MIUIUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class EventAppendUtils {
    public static final String TAG = "EventAppendUtils";

    public static void appendDownloadSdkBasicInfo(JSONObject jSONObject) {
        try {
            jSONObject.putOpt("sdk_name", "download_ad");
            jSONObject.putOpt("sdk_version", "5.2.0");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendDownloadSdkBasicInfo", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendDownloadSdkBasicInfo", e.getMessage());
        }
    }

    public static void appendMIUIPureModeInfo(JSONObject jSONObject) {
        int i;
        try {
            int pureModeState = MIUIUtils.readPureModeState(GlobalInfo.getContext());
            int i2 = 2;
            if (pureModeState == 1) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.putOpt("pure_mode", Integer.valueOf(i));
            if (pureModeState != -1) {
                i2 = 1;
            }
            jSONObject.putOpt("pure_mode_enable", Integer.valueOf(i2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendMIUIPureModeInfo", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendMIUIPureModeInfo", e.getMessage());
        }
    }

    public static void appendAppInfoForUserEvents(JSONObject jSONObject) throws JSONException {
        AppInfo appUserInfo;
        IAdUserInfoProvider iAdUserInfoProvider = (IAdUserInfoProvider) DownloadAdRuntimeProvider.getInnerService(IAdUserInfoProvider.class);
        if (iAdUserInfoProvider != null && (appUserInfo = iAdUserInfoProvider.getAppUserInfo()) != null) {
            try {
                jSONObject.putOpt("ttdownloader_app_name", appUserInfo.getAppName());
                jSONObject.putOpt("ttdownloader_app_id", appUserInfo.getAppId());
                jSONObject.putOpt("ttdownloader_app_channel", appUserInfo.getChannel());
                jSONObject.putOpt("ttdownloader_app_version", appUserInfo.getAppVersion());
                jSONObject.putOpt("ttdownloader_app_version_code", appUserInfo.getVersionCode());
                jSONObject.putOpt("ttdownloader_app_package_name", GlobalInfo.getContext().getPackageName());
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendAppInfoForUserEvents", "org/json/JSONException", ProfileManager.VERSION);
                TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendAppInfoForUserEvents", e.getMessage());
                return;
            }
        }
        TTDownloaderMonitor.inst().monitorDataError(false, "未获取到用户信息,无法进行相应的信息上报");
    }

    public static void appendDownloadTaskManagerInfo(JSONObject jSONObject) {
        try {
            jSONObject.putOpt("downloading_num", Integer.valueOf(DownloadTaskQueueManagementManager.getDownloadingTaskNum()));
            jSONObject.putOpt("waiting_num", Integer.valueOf(DownloadTaskQueueManagementManager.getWaitingTaskNum()));
            jSONObject.putOpt("failed_num", Integer.valueOf(DownloadTaskQueueManagementManager.getFailedTaskSize()));
            jSONObject.putOpt("manual_paused_num", Integer.valueOf(DownloadTaskQueueManagementManager.getManualTaskSize()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendDownloadTaskManagerInfo", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendDownloadTaskManagerInfo", e.getMessage());
        }
    }

    public static void appendExtraUserInfo(JSONObject jSONObject) {
        String userId;
        String secUid;
        String uniqueId;
        IAdUserInfoProvider iAdUserInfoProvider = (IAdUserInfoProvider) DownloadAdRuntimeProvider.getInnerService(IAdUserInfoProvider.class);
        boolean z = false;
        if (iAdUserInfoProvider == null) {
            TTDownloaderMonitor.inst().monitorDataError(false, "未获取到宿主注入的用户相关信息,相关属性无法上报");
            return;
        }
        AppInfo appUserInfo = iAdUserInfoProvider.getAppUserInfo();
        String deviceId = "0";
        if (appUserInfo == null) {
            userId = "0";
        } else {
            try {
                userId = appUserInfo.getUserId();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendExtraUserInfo", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        jSONObject.putOpt("user_id", userId);
        if (appUserInfo == null) {
            secUid = "0";
        } else {
            secUid = appUserInfo.getSecUid();
        }
        jSONObject.putOpt("sec_user_id", secUid);
        if (appUserInfo == null) {
            uniqueId = "0";
        } else {
            uniqueId = appUserInfo.getUniqueId();
        }
        jSONObject.putOpt("unique_user_id", uniqueId);
        if (appUserInfo != null) {
            deviceId = appUserInfo.getDeviceId();
        }
        jSONObject.putOpt("device_id", deviceId);
        if (appUserInfo != null && appUserInfo.hasBoundPhone()) {
            z = true;
        }
        jSONObject.putOpt("has_bound_phone", Boolean.valueOf(z));
        jSONObject.putOpt("has_login", Boolean.valueOf(iAdUserInfoProvider.hasLogin()));
    }

    public static void appendPureModeSupportInfo(JSONObject jSONObject) {
        try {
            if (!RomUtils.isMiui()) {
                jSONObject.putOpt("pure_mode", 4);
                jSONObject.putOpt("pure_mode_enable", 4);
            }
            jSONObject.putOpt("pure_enhanced_mode", 4);
            jSONObject.putOpt("pure_enhanced_mode_enable", 4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendPureModeSupportInfo", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendPureModeSupportInfo", e.getMessage());
        }
    }

    public static void appendHarmonyOsInfo(JSONObject jSONObject) {
        int i;
        int i2;
        int i3;
        try {
            jSONObject.putOpt("harmony_api_version", HarmonyUtils.getHarmonyApiVersion());
            jSONObject.putOpt("harmony_release_type", HarmonyUtils.getHarmonyReleaseType());
            jSONObject.putOpt("harmony_build_version", HarmonyUtils.getHarmonyBuildVersion());
            int i4 = 1;
            if (HarmonyUtils.isPureModeOpened(GlobalInfo.getContext())) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.putOpt("pure_mode", Integer.valueOf(i));
            if (HarmonyUtils.checkPureModeEnabled()) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject.putOpt("pure_mode_enable", Integer.valueOf(i2));
            jSONObject.putOpt("harmony_version", HarmonyUtils.getHarmonyVersion());
            if (HarmonyUtils.isPureEnhancedModeOpened(GlobalInfo.getContext())) {
                i3 = 1;
            } else {
                i3 = 2;
            }
            jSONObject.putOpt("pure_enhanced_mode", Integer.valueOf(i3));
            if (!HarmonyUtils.checkPureEnhancedModeEnabled()) {
                i4 = 2;
            }
            jSONObject.putOpt("pure_enhanced_mode_enable", Integer.valueOf(i4));
            jSONObject.putOpt("harmony_display_version", HarmonyUtils.getHarmonyDisplayVersion());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendHarmonyOsInfo", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendHarmonyOsInfo", e.getMessage());
        }
    }

    public static void appendDownloadWebUrl(String str, JSONObject jSONObject) {
        try {
            jSONObject.put("download_web_url", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendDownloadWebUrl", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendDownloadWebUrl", e.getMessage());
        }
    }

    public static JSONObject appendAppLinkParams(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        NativeDownloadModel nativeDownloadModel2 = ModelManager.getInstance().getNativeDownloadModel(nativeDownloadModel.getId());
        if (nativeDownloadModel2 != null) {
            nativeDownloadModel2.setApplinkEventSendCount(nativeDownloadModel2.getApplinkEventSendCount() + 1);
            ToolUtils.safePut(jSONObject, "applink_event_send_count", Integer.valueOf(nativeDownloadModel2.getApplinkEventSendCount()));
        }
        ToolUtils.safePut(jSONObject, "open_url", ToolUtils.getNotEmptyStr(nativeDownloadModel.getOpenUrl(), "open_url_not_exist"));
        return jSONObject;
    }

    public static void appendFeedPkgInfo(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) {
        int i;
        try {
            if (nativeDownloadModel.hasShowPkgInfo()) {
                if (nativeDownloadModel.getAppPkgInfo() == null) {
                    i = 1;
                } else {
                    i = 2;
                }
            } else if (nativeDownloadModel.getAppPkgInfo() == null) {
                i = 3;
            } else {
                i = 4;
            }
            jSONObject.putOpt("show_pkg_info_type", Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendFeedPkgInfo", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendFeedPkgInfo", e.getMessage());
        }
    }

    public static void appendAhExtraInfo(JSONObject jSONObject, int i) {
        int i2;
        if (jSONObject == null) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = DownloadSetting.obtain(i).optJSONArray("ah_report_config");
        if (jSONArrayOptJSONArray != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                try {
                    String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i3);
                    AppUtils.AppInfo appInfoQueryPackageInfo = AnUtils.queryPackageInfo(string);
                    if (appInfoQueryPackageInfo != null) {
                        jSONObject.put(string.replaceAll("\\.", "_"), appInfoQueryPackageInfo.getVersionCode() + "_" + appInfoQueryPackageInfo.getVersionName());
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.dow1.ut.EventAppendUtils", "appendAhExtraInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
        try {
            if (AhUtils.isUnknownSourceEnabled(DownloadComponentManager.getAppContext())) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject.put("is_unknown_source_enabled", i2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.dow1.ut.EventAppendUtils", "appendAhExtraInfo", "java/lang/Throwable", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendAhExtraInfo", th2.getMessage());
        }
    }

    public static void appendComplianceInfo(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) {
        try {
            jSONObject.putOpt("id", Long.valueOf(nativeDownloadModel.getId()));
            jSONObject.putOpt("biz_type", nativeDownloadModel.getComplianceItem().getBizType());
            jSONObject.putOpt("appstore_permit", Integer.valueOf(nativeDownloadModel.getComplianceItem().getAppStorePermit()));
            jSONObject.putOpt("download_uniform", Integer.valueOf(nativeDownloadModel.getComplianceItem().getDownloadUniform()));
            String originUrl = OriginUrlCache.getInstance().getOriginUrl(nativeDownloadModel.getDownloadUrl());
            if (!TextUtils.isEmpty(originUrl)) {
                jSONObject.putOpt("origin_url", originUrl);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendComplianceInfo", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendComplianceInfo", e.getMessage());
        }
    }

    public static void appendDownloadKeyStrategyInfo(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) {
        int i;
        int i2;
        try {
            int i3 = 1;
            if (DownloadAdRuntimeInitializer.INSTANCE.getEnableRuntimeForAdEvent().get()) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.putOpt("enable_ad_runtime_event", Integer.valueOf(i));
            if (nativeDownloadModel.enableSegmentDownload()) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject.putOpt("ad_segment_download_switch", Integer.valueOf(i2));
            if (!nativeDownloadModel.enableDownloadProcessChainOpt()) {
                i3 = 2;
            }
            jSONObject.putOpt("enable_download_chain_process_opt", Integer.valueOf(i3));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendDownloadKeyStrategyInfo", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendDownloadKeyStrategyInfo", e.getMessage());
        }
    }

    public static void appendExtraInfoForUserEvents(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        try {
            if (nativeDownloadModel.getModel().getExtra() != null) {
                jSONObject.putOpt("ttdownloader_extra", nativeDownloadModel.getModel().getExtra());
            }
            if (!TextUtils.isEmpty(nativeDownloadModel.getModel().getLogExtra())) {
                jSONObject.putOpt("ttdownloader_log_extra", new JSONObject(nativeDownloadModel.getModel().getLogExtra()));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendExtraInfoForUserEvents", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendExtraInfoForUserEvents", e.getMessage());
        }
    }

    public static JSONObject appendMarketParams(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(RomUtils.getMarketPackageName().replaceAll("\\.", "_"));
        sb.append("_versionCode");
        ToolUtils.safePut(jSONObject, StringBuilderCache.release(sb), Integer.valueOf(ToolUtils.getVersionCode(GlobalInfo.getContext(), RomUtils.getMarketPackageName())));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(RomUtils.getMarketPackageName().replaceAll("\\.", "_"));
        sb2.append("_versionName");
        ToolUtils.safePut(jSONObject, StringBuilderCache.release(sb2), ToolUtils.getVersionName(GlobalInfo.getContext(), RomUtils.getMarketPackageName()));
        return jSONObject;
    }

    public static void appendOrderDownloadInfo(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) {
        try {
            if (nativeDownloadModel.getModel() != null) {
                AdDownloadModel model = nativeDownloadModel.getModel();
                jSONObject.putOpt("is_order_download", Integer.valueOf(model.getIsOrderDownload()));
                jSONObject.putOpt("is_order_and_shelved", Boolean.valueOf(model.isOrderAndShelved()));
                if (model.getIsOrderDownload() == 1 && !TextUtils.isEmpty(model.getOrderId())) {
                    jSONObject.putOpt("order_id", model.getOrderId());
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendOrderDownloadInfo", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendOrderDownloadInfo", e.getMessage());
        }
    }

    public static void appendPatchApplyArgJson(NativeDownloadModel nativeDownloadModel, JSONObject jSONObject) {
        int i;
        if (jSONObject == null || nativeDownloadModel == null) {
            return;
        }
        try {
            if (nativeDownloadModel.isPatchApplyHandled()) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_patch_apply_handled", i);
            jSONObject.putOpt("download_mode", Integer.valueOf(nativeDownloadModel.getDownloadMode()));
            jSONObject.put("origin_mime_type", nativeDownloadModel.getMimeType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.ut.EventAppendUtils", "appendPatchApplyArgJson", "java/lang/Throwable", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendPatchApplyArgJson", th.getMessage());
        }
    }

    public static void appendRollbackPackageDownloadInfo(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel != null) {
            try {
                jSONObject.putOpt("is_package_download_from_rollback", Boolean.valueOf(nativeDownloadModel.isPackageDownloadFromRollback()));
                jSONObject.putOpt("package_download_rollback_scene", Integer.valueOf(nativeDownloadModel.getPackageDownloadRollbackScene()));
                jSONObject.putOpt("jump_rollback_landing_page_result", Boolean.valueOf(nativeDownloadModel.isJumpRollbackLandingPageResult()));
                jSONObject.putOpt("market_download_off_shelf", Boolean.valueOf(nativeDownloadModel.isMarketDownloadOffShelf()));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendRollbackPackageDownloadInfo", "org/json/JSONException", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorException(e, "补充兜底渠道包下载场景信息时，json解析异常");
            }
        }
    }

    public static void appendInfoJson(DownloadInfo downloadInfo, JSONObject jSONObject) {
        int i;
        int i2;
        if (downloadInfo != null) {
            try {
                jSONObject.putOpt("total_bytes", Long.valueOf(downloadInfo.getTotalBytes()));
                jSONObject.putOpt("cur_bytes", Long.valueOf(downloadInfo.getCurBytes()));
                jSONObject.putOpt("app_name", downloadInfo.getTitle());
                jSONObject.putOpt("network_quality", downloadInfo.getNetworkQuality());
                jSONObject.putOpt("save_path", downloadInfo.getSavePath());
                jSONObject.putOpt("file_name", downloadInfo.getName());
                jSONObject.putOpt("download_status", Integer.valueOf(downloadInfo.getRealStatus()));
                NativeDownloadModel nativeModelByInfoId = ModelManager.getInstance().getNativeModelByInfoId(downloadInfo.getId());
                if (nativeModelByInfoId != null) {
                    jSONObject.putOpt("click_download_time", Long.valueOf(nativeModelByInfoId.getClickDownloadTime()));
                    jSONObject.putOpt("click_download_size", Long.valueOf(nativeModelByInfoId.getClickDownloadSize()));
                }
                jSONObject.putOpt("redirect_partial_url", downloadInfo.getRedirectPartialUrlResults());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendInfoJson", "java/lang/Exception", ProfileManager.VERSION);
                TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendInfoJson", e.getMessage());
                return;
            }
        }
        int i3 = 1;
        if (NotificationPermissionHelperKt.isNotificationEnabled()) {
            i = 1;
        } else {
            i = 2;
        }
        jSONObject.putOpt("permission_notification", Integer.valueOf(i));
        if (DownloadUtils.isNetworkConnected(GlobalInfo.getContext())) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        jSONObject.putOpt("network_available", Integer.valueOf(i2));
        if (!DownloadUtils.isWifi(GlobalInfo.getContext())) {
            i3 = 2;
        }
        jSONObject.putOpt("network_is_wifi", Integer.valueOf(i3));
    }

    public static void appendClickPauseInfo(DownloadInfo downloadInfo, JSONObject jSONObject) {
        NativeDownloadModel nativeModelByInfo;
        double d;
        int i;
        if (jSONObject == null || (nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo)) == null) {
            return;
        }
        try {
            appendInfoJson(downloadInfo, jSONObject);
            jSONObject.putOpt("time_after_click", Long.valueOf(System.currentTimeMillis() - nativeModelByInfo.getClickDownloadTime()));
            jSONObject.putOpt("click_download_size", Long.valueOf(nativeModelByInfo.getClickDownloadSize()));
            jSONObject.putOpt("download_length", Long.valueOf(downloadInfo.getCurBytes()));
            jSONObject.putOpt("download_apk_size", Long.valueOf(downloadInfo.getTotalBytes()));
            nativeModelByInfo.increaseClickPauseTimes();
            SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeModelByInfo);
            jSONObject.put("click_pause_times", nativeModelByInfo.getClickPauseTimes());
            long totalBytes = downloadInfo.getTotalBytes();
            long curBytes = downloadInfo.getCurBytes();
            if (curBytes >= 0 && totalBytes > 0) {
                d = curBytes / totalBytes;
            } else {
                d = 0.0d;
            }
            jSONObject.put("download_percent", d);
            jSONObject.put("download_status", downloadInfo.getRealStatus());
            long jCurrentTimeMillis = System.currentTimeMillis();
            long timeStamp = nativeModelByInfo.getTimeStamp();
            if (timeStamp > 0) {
                jSONObject.put("time_from_start_download", jCurrentTimeMillis - timeStamp);
            }
            long recentDownloadResumeTime = nativeModelByInfo.getRecentDownloadResumeTime();
            if (recentDownloadResumeTime > 0) {
                jSONObject.put("time_from_download_resume", jCurrentTimeMillis - recentDownloadResumeTime);
            }
            jSONObject.putOpt("fail_status", Integer.valueOf(nativeModelByInfo.getLastFailedErrCode()));
            jSONObject.putOpt("fail_msg", nativeModelByInfo.getLastFailedErrMsg());
            jSONObject.put("download_failed_times", nativeModelByInfo.getDownloadFailedTimes());
            int i2 = 1;
            if (NotificationPermissionHelperKt.isNotificationEnabled()) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.put("can_show_notification", i);
            jSONObject.put("first_speed_time", downloadInfo.getFirstSpeedTime());
            jSONObject.put("all_connect_time", downloadInfo.getAllConnectTime());
            jSONObject.put("download_prepare_time", downloadInfo.getDownloadPrepareTime());
            jSONObject.put("download_time", downloadInfo.getRealDownloadTime() + downloadInfo.getAllConnectTime() + downloadInfo.getDownloadPrepareTime());
            if (!nativeModelByInfo.isUpdateDownload()) {
                i2 = 2;
            }
            jSONObject.put("is_update_download", i2);
            appendPatchApplyArgJson(nativeModelByInfo, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.ut.EventAppendUtils", "appendClickPauseInfo", "java/lang/Throwable", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendClickPauseInfo", th.getMessage());
        }
    }

    public static void appendClickContinueInfo(DownloadInfo downloadInfo, JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) {
        int i;
        if (jSONObject == null) {
            return;
        }
        try {
            if (nativeDownloadModel.isUpdateDownload()) {
                i = 1;
            } else {
                i = 2;
            }
            ToolUtils.safePut(jSONObject, "is_update_download", Integer.valueOf(i));
            appendInfoJson(downloadInfo, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendClickContinueInfo", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendClickContinueInfo", e.getMessage());
        }
    }

    public static void appendClickInstallInfo(DownloadInfo downloadInfo, JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) {
        int i;
        if (jSONObject != null && downloadInfo != null) {
            if (nativeDownloadModel != null) {
                try {
                    if (nativeDownloadModel.isUpdateDownload()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    ToolUtils.safePut(jSONObject, "is_update_download", Integer.valueOf(i));
                    appendDownloadWebUrl(nativeDownloadModel.getWebUrl(), jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.EventAppendUtils", "appendClickInstallInfo", "java/lang/Exception", ProfileManager.VERSION);
                    TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendClickInstallInfo", e.getMessage());
                    return;
                }
            }
            appendAhExtraInfo(jSONObject, downloadInfo.getId());
            AdDownloadCompletedEventHandlerImpl.appendSpaceExtraInfo(jSONObject, downloadInfo);
        }
    }

    public static void appendClickStartInfo(DownloadInfo downloadInfo, JSONObject jSONObject, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        try {
            appendInfoJson(downloadInfo, jSONObject);
            NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
            if (nativeModelByInfo == null) {
                return;
            }
            int i6 = 1;
            if (nativeModelByInfo.getIgnoreIntercept()) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.put("ignore_intercept", i);
            if (downloadInfo.getFailedException() == null) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject.put("has_send_download_failed_finally", i2);
            if (nativeModelByInfo.getController().enableShowComplianceDialog()) {
                i3 = 1;
            } else {
                i3 = 2;
            }
            jSONObject.put("enable_show_compliance", i3);
            if (nativeModelByInfo.isUpdateDownload()) {
                i4 = 1;
            } else {
                i4 = 2;
            }
            jSONObject.put("is_update_download", i4);
            jSONObject.put("redirect_partial_url", downloadInfo.getRedirectPartialUrlResults());
            if (downloadInfo.isOnlyWifi()) {
                i5 = 1;
            } else {
                i5 = 2;
            }
            jSONObject.put("whether_only_wifi", i5);
            if (!z) {
                i6 = 2;
            }
            jSONObject.put("whether_no_wifi_when_only_wifi", i6);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.ut.EventAppendUtils", "appendClickStartInfo", "java/lang/Throwable", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "appendClickStartInfo", th.getMessage());
        }
    }
}
