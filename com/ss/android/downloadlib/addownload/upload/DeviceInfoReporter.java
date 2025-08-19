package com.ss.android.downloadlib.addownload.upload;

import android.os.Environment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.util.HarmonyUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.xiaomi.clientreport.data.Config;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DeviceInfoReporter {
    public static JSONObject reportWithoutSettings() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        reportSpaceInfoWithoutSettings(jSONObject);
        reportOSInfoWithoutSettings(jSONObject);
        return jSONObject;
    }

    public static JSONObject report() throws JSONException {
        JSONObject tTDownloaderAdSettings;
        JSONObject jSONObject = new JSONObject();
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider != null && (tTDownloaderAdSettings = iAdSDKSettingsProvider.getTTDownloaderAdSettings()) != null && tTDownloaderAdSettings.optInt("report_download_info", 0) == 1) {
            reportSpaceInfo(tTDownloaderAdSettings, jSONObject);
            reportOSInfo(tTDownloaderAdSettings, jSONObject);
        }
        return jSONObject;
    }

    public static JSONObject reportSpaceInfoWithoutSettings(JSONObject jSONObject) throws JSONException {
        long externalAvailableSpaceBytes = ToolUtils.getExternalAvailableSpaceBytes(0L);
        try {
            long reportableSpaceMB = ToolUtils.getReportableSpaceMB(ToolUtils.getTotalSpaceBytes(Environment.getDataDirectory()));
            long reportableSpaceMB2 = ToolUtils.getReportableSpaceMB(externalAvailableSpaceBytes);
            if (reportableSpaceMB != 0) {
                jSONObject.putOpt("su_pct", Double.valueOf(reportableSpaceMB2 / reportableSpaceMB));
            } else {
                jSONObject.putOpt("su_pct", Double.valueOf(0.0d));
            }
            jSONObject.putOpt("su", Long.valueOf(reportableSpaceMB2));
            if (GlobalInfo.getCleanManager() != null) {
                jSONObject.putOpt("sc", Long.valueOf(ToolUtils.getReportableSpaceMB(GlobalInfo.getCleanManager().getLastScanSpaceSize())));
                return jSONObject;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.up.dev15", "reportSpaceInfoWithoutSettings", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    public static void reportOSInfoWithoutSettings(JSONObject jSONObject) {
        int i;
        int i2;
        int i3;
        try {
            int i4 = 1;
            if (RomUtils.isHarmony()) {
                if (HarmonyUtils.checkPureModeEnabled()) {
                    i = 1;
                } else {
                    i = 2;
                }
            } else if (HarmonyUtils.checkPureModeEnabled()) {
                i = 3;
            } else {
                i = 4;
            }
            jSONObject.putOpt("pure_mode_enable", Integer.valueOf(i));
            if (RomUtils.isHarmony()) {
                if (HarmonyUtils.isPureModeOpened(GlobalInfo.getContext())) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
            } else if (HarmonyUtils.isPureModeOpened(GlobalInfo.getContext())) {
                i2 = 3;
            } else {
                i2 = 4;
            }
            jSONObject.putOpt("pure_mode", Integer.valueOf(i2));
            if (RomUtils.isHarmony()) {
                if (HarmonyUtils.checkPureEnhancedModeEnabled()) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
            } else if (HarmonyUtils.checkPureEnhancedModeEnabled()) {
                i3 = 3;
            } else {
                i3 = 4;
            }
            jSONObject.putOpt("pure_enhanced_mode_enable", Integer.valueOf(i3));
            if (RomUtils.isHarmony()) {
                if (!HarmonyUtils.isPureEnhancedModeOpened(GlobalInfo.getContext())) {
                    i4 = 2;
                }
            } else if (HarmonyUtils.isPureEnhancedModeOpened(GlobalInfo.getContext())) {
                i4 = 3;
            } else {
                i4 = 4;
            }
            jSONObject.putOpt("pure_enhanced_mode", Integer.valueOf(i4));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.add1.up.dev15", "reportOSInfoWithoutSettings", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void reportOSInfo(JSONObject jSONObject, JSONObject jSONObject2) {
        int i;
        int i2;
        int i3;
        int i4 = 1;
        if (jSONObject.optInt("report_os_info", 0) != 1) {
            return;
        }
        try {
            if (RomUtils.isHarmony()) {
                if (HarmonyUtils.checkPureModeEnabled()) {
                    i = 1;
                } else {
                    i = 2;
                }
            } else if (HarmonyUtils.checkPureModeEnabled()) {
                i = 3;
            } else {
                i = 4;
            }
            jSONObject2.putOpt("pure_mode_enable", Integer.valueOf(i));
            if (RomUtils.isHarmony()) {
                if (HarmonyUtils.isPureModeOpened(GlobalInfo.getContext())) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
            } else if (HarmonyUtils.isPureModeOpened(GlobalInfo.getContext())) {
                i2 = 3;
            } else {
                i2 = 4;
            }
            jSONObject2.putOpt("pure_mode", Integer.valueOf(i2));
            if (RomUtils.isHarmony()) {
                if (HarmonyUtils.checkPureEnhancedModeEnabled()) {
                    i3 = 1;
                } else {
                    i3 = 2;
                }
            } else if (HarmonyUtils.checkPureEnhancedModeEnabled()) {
                i3 = 3;
            } else {
                i3 = 4;
            }
            jSONObject2.putOpt("pure_enhanced_mode_enable", Integer.valueOf(i3));
            if (RomUtils.isHarmony()) {
                if (!HarmonyUtils.isPureEnhancedModeOpened(GlobalInfo.getContext())) {
                    i4 = 2;
                }
            } else if (HarmonyUtils.isPureEnhancedModeOpened(GlobalInfo.getContext())) {
                i4 = 3;
            } else {
                i4 = 4;
            }
            jSONObject2.putOpt("pure_enhanced_mode", Integer.valueOf(i4));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.add1.up.dev15", "reportOSInfo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void reportSpaceInfo(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject.optInt("report_space_info", 0) != 1) {
            return;
        }
        long externalAvailableSpaceBytes = ToolUtils.getExternalAvailableSpaceBytes(0L);
        long j = externalAvailableSpaceBytes / Config.DEFAULT_MAX_FILE_LENGTH;
        int iOptInt = jSONObject.optInt("report_download_info_min_available_size", 0);
        if (iOptInt > 0 && j >= iOptInt) {
            return;
        }
        try {
            long reportableSpaceMB = ToolUtils.getReportableSpaceMB(ToolUtils.getTotalSpaceBytes(Environment.getDataDirectory()));
            long reportableSpaceMB2 = ToolUtils.getReportableSpaceMB(externalAvailableSpaceBytes);
            jSONObject2.putOpt("su", Long.valueOf(reportableSpaceMB2));
            if (GlobalInfo.getCleanManager() != null) {
                jSONObject2.putOpt("sc", Long.valueOf(ToolUtils.getReportableSpaceMB(GlobalInfo.getCleanManager().getLastScanSpaceSize())));
            }
            if (jSONObject.optInt("report_available_space_ratio", 1) == 1) {
                if (reportableSpaceMB != 0) {
                    jSONObject2.putOpt("su_pct", Double.valueOf(reportableSpaceMB2 / reportableSpaceMB));
                } else {
                    jSONObject2.putOpt("su_pct", Double.valueOf(0.0d));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.up.dev15", "reportSpaceInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
