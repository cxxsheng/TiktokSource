package com.ss.android.downloadad.api.download;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AppPkgInfo {
    public String appName;
    public String descUrl;
    public String developerName;
    public String iconUrl;
    public String permissionUrl;
    public String policyUrl;
    public String regUrl;
    public String versionName;

    public interface JsonKey {
        public static final String VERSION_NAME = "version_name";
    }

    public String getAppName() {
        return this.appName;
    }

    public String getDescUrl() {
        return this.descUrl;
    }

    public String getDeveloperName() {
        return this.developerName;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getPermissionUrl() {
        return this.permissionUrl;
    }

    public String getPolicyUrl() {
        return this.policyUrl;
    }

    public String getRegUrl() {
        return this.regUrl;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setDescUrl(String str) {
        this.descUrl = str;
    }

    public void setDeveloperName(String str) {
        this.developerName = str;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setPermissionUrl(String str) {
        this.permissionUrl = str;
    }

    public void setPolicyUrl(String str) {
        this.policyUrl = str;
    }

    public void setRegUrl(String str) {
        this.regUrl = str;
    }

    public void setVersionName(String str) {
        this.versionName = str;
    }

    public static boolean checkAppPkgInfoComplete(AppPkgInfo appPkgInfo) {
        if ((appPkgInfo == null || TextUtils.isEmpty(appPkgInfo.appName) || TextUtils.isEmpty(appPkgInfo.developerName) || TextUtils.isEmpty(appPkgInfo.versionName) || TextUtils.isEmpty(appPkgInfo.permissionUrl) || TextUtils.isEmpty(appPkgInfo.policyUrl)) && !TextUtils.isEmpty(appPkgInfo.descUrl)) {
            return false;
        }
        return true;
    }

    public static JSONObject generateAppPkgInfoJson(AppPkgInfo appPkgInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (appPkgInfo != null) {
            try {
                jSONObject.putOpt("app_name", appPkgInfo.appName);
                jSONObject.putOpt("developer_name", appPkgInfo.developerName);
                jSONObject.putOpt("version_name", appPkgInfo.versionName);
                jSONObject.putOpt("permission_url", appPkgInfo.permissionUrl);
                jSONObject.putOpt("policy_url", appPkgInfo.policyUrl);
                jSONObject.putOpt("icon_url", appPkgInfo.iconUrl);
                jSONObject.putOpt("desc_url", appPkgInfo.descUrl);
                jSONObject.putOpt("reg_url", appPkgInfo.regUrl);
                return jSONObject;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.downloadad.api.do.AppPkgInfo", "generateAppPkgInfoJson", "java/lang/Exception", ProfileManager.VERSION);
                GlobalInfo.getTTMonitor().monitorException(e, "AdDownloadEventConfig appPkginfo fromJson");
            }
        }
        return jSONObject;
    }

    public static AppPkgInfo getAppPkgInfoObject(JSONObject jSONObject) {
        AppPkgInfo appPkgInfo = new AppPkgInfo();
        appPkgInfo.setAppName(jSONObject.optString("app_name"));
        appPkgInfo.setDeveloperName(jSONObject.optString("developer_name"));
        appPkgInfo.setVersionName(jSONObject.optString("version_name"));
        appPkgInfo.setPermissionUrl(jSONObject.optString("permission_url"));
        appPkgInfo.setPolicyUrl(jSONObject.optString("policy_url"));
        appPkgInfo.setIconUrl(jSONObject.optString("icon_url"));
        appPkgInfo.setDescUrl(jSONObject.optString("desc_url"));
        appPkgInfo.setRegUrl(jSONObject.optString("reg_url"));
        return appPkgInfo;
    }
}
