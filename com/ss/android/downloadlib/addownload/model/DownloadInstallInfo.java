package com.ss.android.downloadlib.addownload.model;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class DownloadInstallInfo {
    public static int DOWNLOAD_INSTALL_DEFAULT = 0;
    public static int DOWNLOAD_INSTALL_NORMAL = 1;
    public static int DOWNLOAD_INSTALL_UPGRADE = 2;
    public JSONObject mDownloadExtraObject;
    public long mDownloadTaskId;
    public int mVersionCode;
    public int mInstallStatus = DOWNLOAD_INSTALL_DEFAULT;
    public String mVersionName = "";
    public String mAppPackageName = "";

    public String getAppPackageName() {
        return this.mAppPackageName;
    }

    public int getInstallStatus() {
        return this.mInstallStatus;
    }

    public int getVersionCode() {
        return this.mVersionCode;
    }

    public String getVersionName() {
        return this.mVersionName;
    }

    public JSONObject getmDownloadExtraObject() {
        return this.mDownloadExtraObject;
    }

    public long getmDownloadTaskId() {
        return this.mDownloadTaskId;
    }

    public boolean isInstall() {
        if (this.mInstallStatus == DOWNLOAD_INSTALL_NORMAL) {
            return true;
        }
        return false;
    }

    public boolean isNeedUpgrade() {
        if (this.mInstallStatus == DOWNLOAD_INSTALL_UPGRADE) {
            return true;
        }
        return false;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mInstallStatus", this.mInstallStatus);
            jSONObject.put("mDownloadTaskId", this.mDownloadTaskId);
            jSONObject.put("mDownloadExtraObject", this.mDownloadExtraObject);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.mo.DownloadInstallInfo", "tj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public DownloadInstallInfo setAppPackageName(String str) {
        this.mAppPackageName = str;
        return this;
    }

    public DownloadInstallInfo setDownloadExtraObject(JSONObject jSONObject) {
        this.mDownloadExtraObject = jSONObject;
        return this;
    }

    public DownloadInstallInfo setDownloadTaskId(long j) {
        this.mDownloadTaskId = j;
        return this;
    }

    public DownloadInstallInfo setInstallStatus(int i) {
        this.mInstallStatus = i;
        return this;
    }

    public DownloadInstallInfo setVersionCode(int i) {
        this.mVersionCode = i;
        return this;
    }

    public DownloadInstallInfo setVersionName(String str) {
        this.mVersionName = str;
        return this;
    }
}
