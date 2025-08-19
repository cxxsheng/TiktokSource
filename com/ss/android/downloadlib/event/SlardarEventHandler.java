package com.ss.android.downloadlib.event;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.download.api.runtime.IAdSDKMonitorProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadAdRuntimeInitializer;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.compliance.OriginUrlCache;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.optimize.DownloadOptimizationManager;
import com.ss.android.downloadlib.downloader.NotificationPermissionHelperKt;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.util.HarmonyUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.network.NetTrafficManager;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class SlardarEventHandler {

    public static class SingleTonHolder {
        public static SlardarEventHandler INSTANCE = new SlardarEventHandler();
    }

    public SlardarEventHandler() {
    }

    public static SlardarEventHandler getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public void sendSlardarDownloadNotificationClick(NativeDownloadModel nativeDownloadModel) {
        sendEvent("download_notification_click", null, null, nativeDownloadModel);
    }

    public void sendSlardarDownloadNotificationContinue(NativeDownloadModel nativeDownloadModel) {
        sendEvent("download_notification_continue", null, null, nativeDownloadModel);
    }

    public void sendSlardarDownloadNotificationPause(NativeDownloadModel nativeDownloadModel) {
        sendEvent("download_notification_pause", null, null, nativeDownloadModel);
    }

    public static void appendMetricHarmonyOsInfo(JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.putOpt("harmony_api_version", HarmonyUtils.getHarmonyApiVersion());
            jSONObject.putOpt("harmony_release_type", HarmonyUtils.getHarmonyReleaseType());
            jSONObject.putOpt("harmony_build_version", HarmonyUtils.getHarmonyBuildVersion());
            jSONObject.putOpt("harmony_version", HarmonyUtils.getHarmonyVersion());
            jSONObject.putOpt("harmony_display_version", HarmonyUtils.getHarmonyDisplayVersion());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "appendMetricHarmonyOsInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void sendSlardarStorageDenyEvent(NativeDownloadModel nativeDownloadModel) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (nativeDownloadModel.getDownloadScene() == 0) {
            sendEvent("storage_deny", jSONObject, jSONObject2, nativeDownloadModel);
        } else {
            if (nativeDownloadModel.getDownloadScene() != 1) {
                return;
            }
            sendEvent("storage_deny_detail", jSONObject, jSONObject2, nativeDownloadModel);
        }
    }

    public static void appendCategoryHarmonyOsInfo(JSONObject jSONObject) throws JSONException {
        int i;
        int i2;
        int i3;
        try {
            int i4 = 1;
            if (HarmonyUtils.isPureEnhancedModeOpened(GlobalInfo.getContext())) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.putOpt("harmony_pure_mode", Integer.valueOf(i));
            if (HarmonyUtils.checkPureModeEnabled()) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject.putOpt("harmony_pure_mode_enable", Integer.valueOf(i2));
            if (HarmonyUtils.isPureEnhancedModeOpened(GlobalInfo.getContext())) {
                i3 = 1;
            } else {
                i3 = 2;
            }
            jSONObject.putOpt("harmony_pure_enhanced_mode", Integer.valueOf(i3));
            if (!HarmonyUtils.checkPureEnhancedModeEnabled()) {
                i4 = 2;
            }
            jSONObject.putOpt("harmony_pure_enhanced_mode_enable", Integer.valueOf(i4));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "appendCategoryHarmonyOsInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private JSONObject getBaseMetricJson(NativeDownloadModel nativeDownloadModel) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("download_url", nativeDownloadModel.getDownloadUrl());
            jSONObject.putOpt(Constants.PACKAGE_NAME, nativeDownloadModel.getPackageName());
            jSONObject.putOpt("rom_name", RomUtils.getName());
            jSONObject.putOpt("rom_version", RomUtils.getVersion());
            if (nativeDownloadModel.getComplianceItem() != null) {
                jSONObject.putOpt("id", Long.valueOf(nativeDownloadModel.getId()));
                String originUrl = OriginUrlCache.getInstance().getOriginUrl(nativeDownloadModel.getDownloadUrl());
                if (!TextUtils.isEmpty(originUrl)) {
                    jSONObject.putOpt("origin_url", originUrl);
                }
            }
            if (RomUtils.isHarmony()) {
                appendMetricHarmonyOsInfo(jSONObject);
                return jSONObject;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "getBaseMetricJson", "java/lang/Exception", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(e, "getBaseMetricJson");
        }
        return jSONObject;
    }

    private JSONObject getClickCommonCategoryJson(DownloadInfo downloadInfo) throws JSONException {
        int i;
        int i2;
        JSONObject jSONObject = new JSONObject();
        if (downloadInfo != null) {
            try {
                jSONObject.putOpt("network_quality", downloadInfo.getNetworkQuality());
                jSONObject.putOpt("download_status", Integer.valueOf(downloadInfo.getRealStatus()));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "getClickCommonCategoryJson", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return jSONObject;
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
        jSONObject.putOpt("download_click_type", Integer.valueOf(i2));
        if (!DownloadUtils.isWifi(GlobalInfo.getContext())) {
            i3 = 2;
        }
        jSONObject.putOpt("network_is_wifi", Integer.valueOf(i3));
        return jSONObject;
    }

    private JSONObject getClickCommonMetricJson(DownloadInfo downloadInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (downloadInfo != null) {
            try {
                jSONObject.putOpt("total_bytes", Long.valueOf(downloadInfo.getTotalBytes()));
                jSONObject.putOpt("cur_bytes", Long.valueOf(downloadInfo.getCurBytes()));
                jSONObject.putOpt("app_name", downloadInfo.getTitle());
                jSONObject.putOpt("save_path", downloadInfo.getSavePath());
                jSONObject.putOpt("file_name", downloadInfo.getName());
                NativeDownloadModel nativeModelByInfoId = ModelManager.getInstance().getNativeModelByInfoId(downloadInfo.getId());
                if (nativeModelByInfoId != null) {
                    jSONObject.putOpt("click_download_time", Long.valueOf(nativeModelByInfoId.getClickDownloadTime()));
                    jSONObject.putOpt("click_download_size", Long.valueOf(nativeModelByInfoId.getClickDownloadSize()));
                    return jSONObject;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "getClickCommonMetricJson", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    private JSONObject getBaseCategoryJson(NativeDownloadModel nativeDownloadModel) throws JSONException {
        int i;
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        JSONObject jSONObject = new JSONObject();
        try {
            ToolUtils.copyJson(nativeDownloadModel.getExtra(), jSONObject);
            ToolUtils.copyJson(nativeDownloadModel.getEventExtra(), jSONObject);
            jSONObject.putOpt("android_int", Integer.valueOf(Build.VERSION.SDK_INT));
            jSONObject.putOpt("funnel_type", Integer.valueOf(ToolUtils.getRealFunnelType(nativeDownloadModel)));
            jSONObject.putOpt("os", RomUtils.getOs());
            jSONObject.putOpt("call_scene", Integer.valueOf(nativeDownloadModel.getCallScene()));
            jSONObject.putOpt("download_scene", Integer.valueOf(nativeDownloadModel.getDownloadScene()));
            jSONObject.putOpt("download_mode", Integer.valueOf(nativeDownloadModel.getDownloadMode()));
            if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().length() > 0) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.putOpt("settings_enable", Integer.valueOf(i));
            jSONObject.putOpt("enable_ad_runtime", Boolean.valueOf(DownloadAdRuntimeInitializer.INSTANCE.getEnableRuntimeForSlardarEvent().get()));
            if (nativeDownloadModel.getComplianceItem() != null) {
                jSONObject.putOpt("biz_type", nativeDownloadModel.getComplianceItem().getBizType());
                jSONObject.putOpt("appstore_permit", Integer.valueOf(nativeDownloadModel.getComplianceItem().getAppStorePermit()));
                jSONObject.putOpt("download_uniform", Integer.valueOf(nativeDownloadModel.getComplianceItem().getDownloadUniform()));
            }
            if (RomUtils.isHarmony()) {
                appendCategoryHarmonyOsInfo(jSONObject);
                return jSONObject;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "getBaseCategoryJson", "java/lang/Exception", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(e, "getBaseCategoryJson");
        }
        return jSONObject;
    }

    private JSONObject getDownloadCommonCategoryJson(DownloadInfo downloadInfo) {
        int i;
        int i2;
        int i3;
        int i4;
        JSONObject jSONObject = new JSONObject();
        if (downloadInfo == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("network_quality", downloadInfo.getNetworkQuality());
            jSONObject.put("current_network_quality", NetTrafficManager.getInstance().getCurrentNetworkQuality().name());
            int i5 = 0;
            int i6 = 1;
            if (downloadInfo.isOnlyWifi()) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("network_is_wifi", i);
            if (downloadInfo.isNeedHttpsToHttpRetry()) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("need_https_degrade", i2);
            if (downloadInfo.isHttpsToHttpRetryUsed()) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.put("https_degrade_retry_used", i3);
            if (downloadInfo.isBackUpUrlUsed()) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            jSONObject.put("backup_url_used", i4);
            if (downloadInfo.isNeedIndependentProcess()) {
                i5 = 1;
            }
            jSONObject.put("need_independent_process", i5);
            jSONObject.put("mime_type", downloadInfo.getMimeType());
            if (!DownloadUtils.isNetworkConnected(GlobalInfo.getContext())) {
                i6 = 2;
            }
            jSONObject.put("network_quality", i6);
            jSONObject.put("status_code", downloadInfo.getHttpStatusCode());
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.ev.SlardarEventHandler", "getDownloadCommonCategoryJson", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jSONObject;
        }
    }

    private JSONObject getDownloadCommonMetricJson(DownloadInfo downloadInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (downloadInfo == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("download_id", downloadInfo.getId());
            jSONObject.put("name", downloadInfo.getName());
            jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
            jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
            jSONObject.put("retry_count", downloadInfo.getRetryCount());
            jSONObject.put("cur_retry_time", downloadInfo.getCurRetryTime());
            jSONObject.put("total_retry_count", downloadInfo.getTotalRetryCount());
            jSONObject.put("cur_retry_time_in_total", downloadInfo.getCurRetryTimeInTotal());
            jSONObject.put("clear_space_restart_times", DownloadOptimizationManager.getInstance().getRestartTaskTimes(downloadInfo.getUrl()));
            jSONObject.put("real_download_time", downloadInfo.getRealDownloadTime());
            jSONObject.put("first_speed_time", downloadInfo.getFirstSpeedTime());
            jSONObject.put("all_connect_time", downloadInfo.getAllConnectTime());
            jSONObject.put("download_prepare_time", downloadInfo.getDownloadPrepareTime());
            jSONObject.put("download_time", downloadInfo.getRealDownloadTime() + downloadInfo.getAllConnectTime() + downloadInfo.getDownloadPrepareTime());
            jSONObject.put("failed_resume_count", downloadInfo.getFailedResumeCount());
            jSONObject.put("expect_file_length", downloadInfo.getExpectFileLength());
            jSONObject.put("retry_schedule_count", downloadInfo.getRetryScheduleCount());
            double curBytes = downloadInfo.getCurBytes() / 1048576.0d;
            double realDownloadTime = downloadInfo.getRealDownloadTime() / 1000.0d;
            if (curBytes > 0.0d && realDownloadTime > 0.0d) {
                double d = curBytes / realDownloadTime;
                try {
                    jSONObject.put("download_speed", d);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "getDownloadCommonMetricJson", "java/lang/Exception", ProfileManager.VERSION);
                }
                Logger.d("ToolUtils", "download speed : " + d + "MB/s");
            }
            long externalAvailableSpaceBytes = ToolUtils.getExternalAvailableSpaceBytes(0L);
            jSONObject.put("available_space", ToolUtils.getReportableSpaceMB(externalAvailableSpaceBytes));
            long totalBytes = downloadInfo.getTotalBytes();
            double d2 = totalBytes;
            jSONObject.put("apk_size", d2 / 1048576.0d);
            if (externalAvailableSpaceBytes > 0 && totalBytes > 0) {
                jSONObject.put("available_space_ratio", externalAvailableSpaceBytes / d2);
                return jSONObject;
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dow1.ev.SlardarEventHandler", "getDownloadCommonMetricJson", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        return jSONObject;
    }

    public void sendSlardarDelayInstallEvent(String str, long j) {
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel != null) {
            sendEvent(str, null, null, nativeDownloadModel);
        }
    }

    public void sendSlardarClickContinueEvent(NativeDownloadModel nativeDownloadModel, DownloadInfo downloadInfo) {
        JSONObject clickCommonCategoryJson = getClickCommonCategoryJson(downloadInfo);
        JSONObject clickCommonMetricJson = getClickCommonMetricJson(downloadInfo);
        if (nativeDownloadModel.getDownloadScene() == 0) {
            sendEvent("click_continue", clickCommonCategoryJson, clickCommonMetricJson, nativeDownloadModel);
        } else {
            if (nativeDownloadModel.getDownloadScene() != 1) {
                return;
            }
            sendEvent("click_continue_detail", clickCommonCategoryJson, clickCommonMetricJson, nativeDownloadModel);
        }
    }

    public void sendSlardarDeepLinkAppOpenEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject != null) {
            try {
                jSONObject2.putOpt("applink_source", JSONObjectProtectorUtils.getString(jSONObject, "applink_source"));
                jSONObject3.putOpt("open_url", JSONObjectProtectorUtils.getString(jSONObject, "open_url"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "sendSlardarDeepLinkAppOpenEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        sendEvent("deeplink_app_open", jSONObject2, jSONObject3, nativeDownloadModel);
    }

    public void sendSlardarDeepLinkUrlOpenEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject != null) {
            try {
                jSONObject2.putOpt("applink_source", JSONObjectProtectorUtils.getString(jSONObject, "applink_source"));
                jSONObject3.putOpt("open_url", JSONObjectProtectorUtils.getString(jSONObject, "open_url"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "sendSlardarDeepLinkUrlOpenEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        sendEvent("deeplink_url_open", jSONObject2, jSONObject3, nativeDownloadModel);
    }

    public void sendSlardarMarketClickOpenEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            try {
                jSONObject2.putOpt("market_url", JSONObjectProtectorUtils.getString(jSONObject, "market_url"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "sendSlardarMarketClickOpenEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        sendEvent("market_click_open", null, jSONObject2, nativeDownloadModel);
    }

    public void sendSlardarMarketOpenFailed(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject != null) {
            try {
                jSONObject2.putOpt("error_code", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "error_code")));
                jSONObject3.putOpt("market_url", JSONObjectProtectorUtils.getString(jSONObject, "market_url"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "sendSlardarMarketOpenFailed", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        sendEvent("market_open_failed", jSONObject2, jSONObject3, nativeDownloadModel);
    }

    public void sendSlardarMarketOpenSuccessEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            try {
                jSONObject2.putOpt("applink_source", JSONObjectProtectorUtils.getString(jSONObject, "applink_source"));
                jSONObject2.putOpt("ttdownloader_type", JSONObjectProtectorUtils.getString(jSONObject, "ttdownloader_type"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "sendSlardarMarketOpenSuccessEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        sendEvent("market_open_success", jSONObject2, null, nativeDownloadModel);
    }

    public void sendSlardarClickEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            try {
                jSONObject2.putOpt("permission_notification", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "permission_notification")));
                jSONObject2.putOpt("download_click_type", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "download_click_type")));
                jSONObject2.putOpt("network_available", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "network_available")));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "sendSlardarClickEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        sendEvent("click", jSONObject2, null, nativeDownloadModel);
    }

    public void sendSlardarClickInstallEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject != null) {
            try {
                jSONObject2.putOpt("is_unknown_source_enabled", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_unknown_source_enabled")));
                jSONObject3.putOpt("available_space", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "available_space")));
                jSONObject3.putOpt("download_apk_size", Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "apk_size")));
                jSONObject3.putOpt("available_space_ratio", Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "available_space_ratio")));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "sendSlardarClickInstallEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (nativeDownloadModel.getDownloadScene() == 0) {
            sendEvent("click_install", jSONObject2, jSONObject3, nativeDownloadModel);
        } else {
            if (nativeDownloadModel.getDownloadScene() != 1) {
                return;
            }
            sendEvent("click_install_detail", jSONObject2, jSONObject3, nativeDownloadModel);
        }
    }

    public void sendSlardarDownloadNotificationInstall(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            try {
                jSONObject2.putOpt("available_space", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "available_space")));
                jSONObject2.putOpt("download_apk_size", Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "apk_size")));
                jSONObject2.putOpt("available_space_ratio", Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "available_space_ratio")));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "sendSlardarDownloadNotificationInstall", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        sendEvent("download_notification_install", null, jSONObject2, nativeDownloadModel);
    }

    public void sendSlardarClickStartEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, DownloadInfo downloadInfo) {
        JSONObject clickCommonCategoryJson = getClickCommonCategoryJson(downloadInfo);
        JSONObject clickCommonMetricJson = getClickCommonMetricJson(downloadInfo);
        if (jSONObject != null) {
            try {
                clickCommonCategoryJson.putOpt("is_update_download", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_update_download")));
                clickCommonCategoryJson.putOpt("is_patch_apply_handled", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_patch_apply_handled")));
                clickCommonCategoryJson.putOpt("origin_mime_type", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "origin_mime_type")));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "sendSlardarClickStartEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (nativeDownloadModel.getDownloadScene() == 0) {
            sendEvent("click_start", clickCommonCategoryJson, clickCommonMetricJson, nativeDownloadModel);
        } else {
            if (nativeDownloadModel.getDownloadScene() != 1) {
                return;
            }
            sendEvent("click_start_detail", clickCommonCategoryJson, clickCommonMetricJson, nativeDownloadModel);
        }
    }

    public void sendSlardarDownloadFailedFinallyEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, DownloadInfo downloadInfo) {
        JSONObject downloadCommonCategoryJson = getDownloadCommonCategoryJson(downloadInfo);
        JSONObject downloadCommonMetricJson = getDownloadCommonMetricJson(downloadInfo);
        if (jSONObject != null) {
            try {
                downloadCommonCategoryJson.putOpt("download_status", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "download_status")));
                downloadCommonCategoryJson.putOpt("fail_status", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "fail_status")));
                downloadCommonCategoryJson.putOpt("is_update_download", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_update_download")));
                downloadCommonMetricJson.putOpt("fail_msg", JSONObjectProtectorUtils.getString(jSONObject, "fail_msg"));
                downloadCommonMetricJson.putOpt("download_failed_times", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "download_failed_times")));
                downloadCommonMetricJson.putOpt("download_percent", Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "download_percent")));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "sendSlardarDownloadFailedFinallyEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        sendEvent("download_failed_finally", downloadCommonCategoryJson, downloadCommonMetricJson, nativeDownloadModel);
    }

    public void sendSlardarClickPauseEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, DownloadInfo downloadInfo) {
        JSONObject clickCommonCategoryJson = getClickCommonCategoryJson(downloadInfo);
        JSONObject clickCommonMetricJson = getClickCommonMetricJson(downloadInfo);
        if (jSONObject != null) {
            try {
                clickCommonCategoryJson.putOpt("fail_status", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "fail_status")));
                clickCommonCategoryJson.putOpt("can_show_notification", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "can_show_notification")));
                clickCommonMetricJson.putOpt("time_after_click", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "time_after_click")));
                clickCommonMetricJson.putOpt("download_length", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "download_length")));
                clickCommonMetricJson.putOpt("download_apk_size", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "download_apk_size")));
                clickCommonMetricJson.putOpt("click_pause_times", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "click_pause_times")));
                clickCommonMetricJson.putOpt("download_percent", Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "download_percent")));
                clickCommonMetricJson.putOpt("time_from_start_download", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "time_from_start_download")));
                clickCommonMetricJson.putOpt("time_from_download_resume", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "time_from_download_resume")));
                clickCommonMetricJson.putOpt("download_failed_times", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "download_failed_times")));
                clickCommonMetricJson.putOpt("first_speed_time", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "first_speed_time")));
                clickCommonMetricJson.putOpt("all_connect_time", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "all_connect_time")));
                clickCommonMetricJson.putOpt("download_prepare_time", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "download_prepare_time")));
                clickCommonMetricJson.putOpt("download_time", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "download_time")));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "sendSlardarClickPauseEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (nativeDownloadModel.getDownloadScene() == 0) {
            sendEvent("click_pause", clickCommonCategoryJson, clickCommonMetricJson, nativeDownloadModel);
        } else {
            if (nativeDownloadModel.getDownloadScene() != 1) {
                return;
            }
            sendEvent("click_pause_detail", clickCommonCategoryJson, clickCommonMetricJson, nativeDownloadModel);
        }
    }

    public void sendSlardarDownloadCancelEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, DownloadInfo downloadInfo) {
        JSONObject downloadCommonCategoryJson = getDownloadCommonCategoryJson(downloadInfo);
        JSONObject downloadCommonMetricJson = getDownloadCommonMetricJson(downloadInfo);
        if (jSONObject != null) {
            try {
                downloadCommonCategoryJson.putOpt("fail_status", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "fail_status")));
                downloadCommonCategoryJson.putOpt("is_update_download", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_update_download")));
                downloadCommonCategoryJson.putOpt("can_show_notification", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "can_show_notification")));
                downloadCommonCategoryJson.putOpt("has_send_download_failed_finally", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "has_send_download_failed_finally")));
                downloadCommonMetricJson.putOpt("download_failed_times", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "download_failed_times")));
                downloadCommonMetricJson.putOpt("download_percent", Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "download_percent")));
                downloadCommonMetricJson.putOpt("time_from_start_download", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "time_from_start_download")));
                downloadCommonMetricJson.putOpt("time_from_download_resume", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "time_from_download_resume")));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "sendSlardarDownloadCancelEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        sendEvent("download_cancel", downloadCommonCategoryJson, downloadCommonMetricJson, nativeDownloadModel);
    }

    public void sendSlardarDownloadFailedEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, DownloadInfo downloadInfo) {
        JSONObject downloadCommonCategoryJson = getDownloadCommonCategoryJson(downloadInfo);
        JSONObject downloadCommonMetricJson = getDownloadCommonMetricJson(downloadInfo);
        if (jSONObject != null) {
            try {
                downloadCommonCategoryJson.putOpt("permission_notification", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "permission_notification")));
                downloadCommonCategoryJson.putOpt("network_is_wifi", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "network_is_wifi")));
                downloadCommonCategoryJson.putOpt("fail_status", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "fail_status")));
                downloadCommonCategoryJson.putOpt("has_send_download_failed_finally", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "has_send_download_failed_finally")));
                downloadCommonCategoryJson.putOpt("is_patch_apply_handled", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_patch_apply_handled")));
                downloadCommonCategoryJson.putOpt("origin_mime_type", JSONObjectProtectorUtils.getString(jSONObject, "origin_mime_type"));
                downloadCommonCategoryJson.putOpt("is_update_download", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_update_download")));
                downloadCommonMetricJson.putOpt("app_name", JSONObjectProtectorUtils.getString(jSONObject, "app_name"));
                downloadCommonMetricJson.putOpt("save_path", JSONObjectProtectorUtils.getString(jSONObject, "save_path"));
                downloadCommonMetricJson.putOpt("file_name", JSONObjectProtectorUtils.getString(jSONObject, "file_name"));
                downloadCommonMetricJson.putOpt("click_download_time", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "click_download_time")));
                downloadCommonMetricJson.putOpt("click_download_size", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "click_download_size")));
                downloadCommonMetricJson.putOpt("fail_msg", JSONObjectProtectorUtils.getString(jSONObject, "fail_msg"));
                downloadCommonMetricJson.putOpt("download_failed_times", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "download_failed_times")));
                downloadCommonMetricJson.putOpt("download_percent", Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "download_percent")));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "sendSlardarDownloadFailedEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        sendEvent("download_failed", downloadCommonCategoryJson, downloadCommonMetricJson, nativeDownloadModel);
    }

    public void sendSlardarDownloadFinishEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, DownloadInfo downloadInfo) {
        JSONObject downloadCommonCategoryJson = getDownloadCommonCategoryJson(downloadInfo);
        JSONObject downloadCommonMetricJson = getDownloadCommonMetricJson(downloadInfo);
        if (jSONObject != null) {
            try {
                downloadCommonCategoryJson.putOpt("finish_reason", JSONObjectProtectorUtils.getString(jSONObject, "finish_reason"));
                downloadCommonCategoryJson.putOpt("finish_from_reserve_wifi", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "finish_from_reserve_wifi")));
                downloadCommonCategoryJson.putOpt("is_unknown_source_enabled", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_unknown_source_enabled")));
                downloadCommonCategoryJson.putOpt("can_show_notification", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "can_show_notification")));
                downloadCommonCategoryJson.putOpt("ttmd5_status", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "ttmd5_status")));
                downloadCommonCategoryJson.putOpt("has_send_download_failed_finally", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "has_send_download_failed_finally")));
                downloadCommonCategoryJson.putOpt("is_update_download", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_update_download")));
                downloadCommonCategoryJson.putOpt("is_patch_apply_handled", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_patch_apply_handled")));
                downloadCommonCategoryJson.putOpt("origin_mime_type", JSONObjectProtectorUtils.getString(jSONObject, "origin_mime_type"));
                downloadCommonMetricJson.putOpt("download_failed_times", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "download_failed_times")));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "sendSlardarDownloadFinishEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        sendEvent("download_finish", downloadCommonCategoryJson, downloadCommonMetricJson, nativeDownloadModel);
    }

    public void sendSlardarInstallFinishEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, DownloadInfo downloadInfo) {
        JSONObject downloadCommonCategoryJson = getDownloadCommonCategoryJson(downloadInfo);
        JSONObject clickCommonMetricJson = getClickCommonMetricJson(downloadInfo);
        if (jSONObject != null) {
            try {
                downloadCommonCategoryJson.putOpt(Scene.SCENE_SERVICE, Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, Scene.SCENE_SERVICE)));
                downloadCommonCategoryJson.putOpt("is_unknown_source_enabled", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_unknown_source_enabled")));
                downloadCommonCategoryJson.putOpt("is_patch_apply_handled", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_patch_apply_handled")));
                downloadCommonCategoryJson.putOpt("origin_mime_type", JSONObjectProtectorUtils.getString(jSONObject, "origin_mime_type"));
                downloadCommonCategoryJson.putOpt("is_update_download", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_update_download")));
                downloadCommonCategoryJson.putOpt("install_after_back_app", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "install_after_back_app")));
                downloadCommonCategoryJson.putOpt("clean_space_install_params", JSONObjectProtectorUtils.getString(jSONObject, "clean_space_install_params"));
                downloadCommonCategoryJson.putOpt("fail_status", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "fail_status")));
                clickCommonMetricJson.putOpt("installed_app_name", JSONObjectProtectorUtils.getString(jSONObject, "installed_app_name"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.SlardarEventHandler", "sendSlardarInstallFinishEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        sendEvent("install_finish", downloadCommonCategoryJson, clickCommonMetricJson, nativeDownloadModel);
    }

    private void onSlardarEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        IAdSDKMonitorProvider iAdSDKMonitorProvider = (IAdSDKMonitorProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKMonitorProvider.class);
        if (iAdSDKMonitorProvider == null) {
            return;
        }
        iAdSDKMonitorProvider.ttMonitorEvent(str, jSONObject, jSONObject2, jSONObject3);
    }

    public void sendEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, NativeDownloadModel nativeDownloadModel) {
        onSlardarEvent(str, ToolUtils.mergeJson(jSONObject, getBaseCategoryJson(nativeDownloadModel)), ToolUtils.mergeJson(jSONObject2, getBaseMetricJson(nativeDownloadModel)), null);
    }
}
