package com.ss.android.downloadlib.utils;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.IDownloadSlardarMonitor;
import com.ss.android.download.api.config.IDownloaderMonitor;
import com.ss.android.download.api.model.AppInfo;
import com.ss.android.download.api.runtime.IAdUserInfoProvider;
import com.ss.android.downloadad.api.constant.AdBaseConstants;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class TTSlardarMonitor implements IDownloadSlardarMonitor, IDownloaderMonitor {
    public static final String TAG = "TTSlardarMonitor";
    public static volatile TTSlardarMonitor instance = null;
    public static volatile boolean ttInitialized = false;

    public static TTSlardarMonitor getInstance() {
        if (instance == null) {
            synchronized (TTSlardarMonitor.class) {
                if (instance == null) {
                    instance = new TTSlardarMonitor();
                }
            }
        }
        return instance;
    }

    public void checkInit() {
        if (!ttInitialized) {
            synchronized (TTSlardarMonitor.class) {
                if (!ttInitialized) {
                    init();
                }
            }
        }
    }

    private JSONObject generateSlardarHeader() throws JSONException {
        String deviceId;
        String channel;
        String appId;
        String appVersion;
        String versionCode;
        AppInfo appUserInfo;
        JSONObject jSONObject = new JSONObject();
        String packageName = GlobalInfo.getContext().getPackageName();
        IAdUserInfoProvider iAdUserInfoProvider = (IAdUserInfoProvider) DownloadAdRuntimeProvider.getInnerService(IAdUserInfoProvider.class);
        if (iAdUserInfoProvider != null && (appUserInfo = iAdUserInfoProvider.getAppUserInfo()) != null) {
            deviceId = appUserInfo.getDeviceId();
            appId = appUserInfo.getAppId();
            appVersion = appUserInfo.getAppVersion();
            versionCode = appUserInfo.getVersionCode();
            channel = appUserInfo.getChannel();
        } else {
            deviceId = "0";
            channel = "0";
            appId = "0";
            appVersion = "0";
            versionCode = "0";
        }
        try {
            jSONObject.putOpt("device_id", deviceId);
            jSONObject.putOpt("host_aid", appId);
            jSONObject.putOpt("sdk_version", "5.2.0");
            jSONObject.putOpt(Constants.EXTRA_KEY_APP_VERSION, appVersion);
            jSONObject.putOpt("update_version_code", versionCode);
            jSONObject.putOpt(Constants.PACKAGE_NAME, packageName);
            jSONObject.putOpt("channel", channel);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.TTSlardarMonitor", "generateSlardarHeader", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "generateSlardarHeader", e.getMessage());
            return jSONObject;
        }
    }

    private SDKMonitor init() {
        if (GlobalInfo.getContext() == null) {
            TTDownloaderMonitor.inst().monitorDataError(false, "no context found for init slardar");
        }
        IAdUserInfoProvider iAdUserInfoProvider = (IAdUserInfoProvider) DownloadAdRuntimeProvider.getInnerService(IAdUserInfoProvider.class);
        if (iAdUserInfoProvider == null || iAdUserInfoProvider.getAppUserInfo() == null || TextUtils.isEmpty(iAdUserInfoProvider.getAppUserInfo().getAppId())) {
            TTDownloaderMonitor.inst().monitorDataError(false, "no host appId or invalid appId");
        }
        SDKMonitorUtils.setConfigUrl("6103", AdBaseConstants.SlardarMonitorUrls.SLARDAR_DEFAULT_CONFIG_URLS);
        SDKMonitorUtils.setDefaultReportUrl("6103", AdBaseConstants.SlardarMonitorUrls.SLARDAR_DEFAULT_REPORT_URLS);
        SDKMonitorUtils.initMonitor(GlobalInfo.getContext(), "6103", generateSlardarHeader(), new SDKMonitor.IGetExtendParams() { // from class: com.ss.android.downloadlib.utils.TTSlardarMonitor.1
            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public Map<String, String> getCommonParams() {
                return null;
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public String getSessionId() {
                return null;
            }
        });
        ttInitialized = true;
        return SDKMonitorUtils.getInstance("6103");
    }

    @Override // com.ss.android.download.api.config.IDownloaderMonitor
    public void monitorStatusRate(String str, int i, JSONObject jSONObject) {
        SDKMonitorUtils.getInstance("6103").monitorStatusRate(str, i, jSONObject);
    }

    @Override // com.ss.android.download.api.config.IDownloaderMonitor
    public void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        SDKMonitorUtils.getInstance("6103").monitorDuration(str, jSONObject, jSONObject2);
    }

    public void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        if (z) {
            checkInit();
        }
        monitorDuration(str, jSONObject, jSONObject2);
    }

    @Override // com.ss.android.download.api.config.IDownloaderMonitor
    public void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        SDKMonitorUtils.getInstance("6103").monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
    }

    public void monitorStatusRate(String str, int i, JSONObject jSONObject, boolean z) {
        if (z) {
            try {
                checkInit();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.TTSlardarMonitor", "monitorStatusRate", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        monitorStatusRate(str, i, jSONObject);
    }

    public void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        if (z) {
            try {
                checkInit();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.TTSlardarMonitor", "mostaanddu", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
    }

    @Override // com.ss.android.download.api.config.IDownloadSlardarMonitor
    public void ttMonitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, boolean z) {
        if (z) {
            try {
                checkInit();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.TTSlardarMonitor", "ttMonitorEvent", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        SDKMonitorUtils.getInstance("6103").monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
    }
}
