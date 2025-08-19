package com.ss.android.downloadlib.addownload.compliance;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ComplianceResult {
    public long Id;
    public int appstorePermit;
    public AuthInfo authInfo;
    public String backWebUrl;
    public int code;
    public int downloadPermit;
    public int hijackPermit;
    public String hijackUrl;
    public String hwAppId;
    public String marketDeepLink;
    public int marketOnlineStatus = 15;
    public String message;
    public String packageName;
    public long requestDuration;
    public boolean showAuth;
    public Status status;

    public static class AuthInfo {
        public String appName;
        public String descUrl;
        public String developerName;
        public String downloadUrl;
        public String iconUrl;
        public String packageName;
        public String permissionClassifyUrl;
        public List<Permissions> permissions;
        public String policyUrl;
        public String regUrl;
        public long size;
        public long updateTime;
        public String versionName;

        public static class Permissions {
            public String permissionDesc;
            public String permissionName;

            public String getPermissionDesc() {
                return this.permissionDesc;
            }

            public String getPermissionName() {
                return this.permissionName;
            }

            public void setPermissionDesc(String str) {
                this.permissionDesc = str;
            }

            public void setPermissionName(String str) {
                this.permissionName = str;
            }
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

        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public String getIconUrl() {
            return this.iconUrl;
        }

        public String getPackageName() {
            return this.packageName;
        }

        public String getPermissionClassifyUrl() {
            return this.permissionClassifyUrl;
        }

        public List<Permissions> getPermissions() {
            return this.permissions;
        }

        public String getPolicyUrl() {
            return this.policyUrl;
        }

        public String getRegUrl() {
            return this.regUrl;
        }

        public long getSize() {
            return this.size;
        }

        public long getUpdateTime() {
            return this.updateTime;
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

        public void setDownloadUrl(String str) {
            this.downloadUrl = str;
        }

        public void setIconUrl(String str) {
            this.iconUrl = str;
        }

        public void setPackageName(String str) {
            this.packageName = str;
        }

        public void setPermissionUrl(String str) {
            this.permissionClassifyUrl = str;
        }

        public void setPermissions(List<Permissions> list) {
            this.permissions = list;
        }

        public void setPolicyUrl(String str) {
            this.policyUrl = str;
        }

        public void setRegUrl(String str) {
            this.regUrl = str;
        }

        public void setSize(long j) {
            this.size = j;
        }

        public void setUpdateTime(long j) {
            this.updateTime = j;
        }

        public void setVersionName(String str) {
            this.versionName = str;
        }
    }

    public interface JsonKey {
        public static final String VERSION_NAME = "version_name";
    }

    public static class Status {
        public int status;
        public String statusMessage;

        public int getStatus() {
            return this.status;
        }

        public String getStatusMessage() {
            return this.statusMessage;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public void setStatusMessage(String str) {
            this.statusMessage = str;
        }
    }

    public int getAppstorePermit() {
        return this.appstorePermit;
    }

    public AuthInfo getAuthInfo() {
        return this.authInfo;
    }

    public String getBackWebUrl() {
        return this.backWebUrl;
    }

    public int getCode() {
        return this.code;
    }

    public int getDownloadPermit() {
        return this.downloadPermit;
    }

    public int getHijackPermit() {
        return this.hijackPermit;
    }

    public String getHijackUrl() {
        return this.hijackUrl;
    }

    public String getHwAppId() {
        return this.hwAppId;
    }

    public long getId() {
        return this.Id;
    }

    public String getMarketDeepLink() {
        return this.marketDeepLink;
    }

    public int getMarketOnlineStatus() {
        return this.marketOnlineStatus;
    }

    public String getMessage() {
        return this.message;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public long getRequestDuration() {
        return this.requestDuration;
    }

    public boolean getShowAuth() {
        return this.showAuth;
    }

    public Status getStatus() {
        return this.status;
    }

    public boolean isShowAuth() {
        return this.showAuth;
    }

    public String toString() {
        return toJson(this);
    }

    public JSONObject generateComplianceResultReport() throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.showAuth) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.putOpt("show_auth", Integer.valueOf(i));
            jSONObject.putOpt("download_permit", Integer.valueOf(this.downloadPermit));
            jSONObject.putOpt("appstore_permit", Integer.valueOf(this.appstorePermit));
            jSONObject.putOpt("market_online_status", Integer.valueOf(this.marketOnlineStatus));
            jSONObject.putOpt("hijack_permit", Integer.valueOf(this.hijackPermit));
            jSONObject.putOpt("hijack_url", this.hijackUrl);
            jSONObject.putOpt("request_duration", Long.valueOf(this.requestDuration));
            jSONObject.putOpt("back_web_url", this.backWebUrl);
            if (getAuthInfo() != null) {
                jSONObject.putOpt("app_name", getAuthInfo().appName);
                jSONObject.putOpt("version_name", getAuthInfo().versionName);
                jSONObject.putOpt("developer_name", getAuthInfo().developerName);
            }
            if (getStatus() != null) {
                jSONObject.putOpt("message", getStatus().statusMessage);
            }
            if (!TextUtils.isEmpty(this.hwAppId)) {
                jSONObject.putOpt("hw_app_id", this.hwAppId);
            }
            if (!TextUtils.isEmpty(this.marketDeepLink)) {
                jSONObject.putOpt("deep_link", this.marketDeepLink);
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.ComplianceResult", "generateComplianceResultReport", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e, "generateComplianceResultReport");
        }
        return jSONObject;
    }

    public void setAppstorePermit(int i) {
        this.appstorePermit = i;
    }

    public void setAuthInfo(AuthInfo authInfo) {
        this.authInfo = authInfo;
    }

    public void setBackWebUrl(String str) {
        this.backWebUrl = str;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setDownloadPermit(int i) {
        this.downloadPermit = i;
    }

    public void setHijackPermit(int i) {
        this.hijackPermit = i;
    }

    public void setHijackUrl(String str) {
        this.hijackUrl = str;
    }

    public void setHwAppId(String str) {
        this.hwAppId = str;
    }

    public void setId(long j) {
        this.Id = j;
    }

    public void setMarketDeepLink(String str) {
        this.marketDeepLink = str;
    }

    public void setMarketOnlineStatus(int i) {
        this.marketOnlineStatus = i;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setRequestDuration(long j) {
        this.requestDuration = j;
    }

    public void setShowAuth(boolean z) {
        this.showAuth = z;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public static JSONObject generateStatus(Status status) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (status != null) {
            jSONObject.putOpt("status", Integer.valueOf(status.status));
            jSONObject.putOpt("message", status.statusMessage);
        }
        return jSONObject;
    }

    public static JSONArray generatePermissionJsonArray(AuthInfo authInfo) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        List<AuthInfo.Permissions> list = authInfo.permissions;
        if (list != null && list.size() > 0) {
            for (AuthInfo.Permissions permissions : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("permission_name", permissions.permissionName);
                jSONObject.putOpt("permission_desc", permissions.permissionDesc);
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    public static Status getStatus(JSONObject jSONObject) {
        Status status = new Status();
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("status");
            if (jSONObjectOptJSONObject != null) {
                status.setStatus(jSONObjectOptJSONObject.optInt("status"));
                status.setStatusMessage(jSONObjectOptJSONObject.optString("message"));
                return status;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.ComplianceResult", "gsta", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e, "ComplianceResult getStatus");
        }
        return status;
    }

    public static JSONObject generateAuthInfoJson(AuthInfo authInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (authInfo != null) {
            jSONObject.putOpt("app_name", authInfo.appName);
            jSONObject.putOpt("version_name", authInfo.versionName);
            jSONObject.putOpt("update_time", Long.valueOf(authInfo.updateTime));
            jSONObject.putOpt("size", Long.valueOf(authInfo.size));
            jSONObject.putOpt("developer_name", authInfo.developerName);
            jSONObject.putOpt("policy_url", authInfo.policyUrl);
            jSONObject.putOpt("icon_url", authInfo.iconUrl);
            jSONObject.putOpt("download_url", authInfo.downloadUrl);
            jSONObject.putOpt("permissions", generatePermissionJsonArray(authInfo));
            jSONObject.putOpt("permission_classify_url", authInfo.permissionClassifyUrl);
            jSONObject.putOpt("desc_url", authInfo.descUrl);
        }
        return jSONObject;
    }

    public static ComplianceResult fromJson(String str) {
        ComplianceResult complianceResult = new ComplianceResult();
        try {
            JSONObject jSONObject = new JSONObject(str);
            AuthInfo authInfo = getAuthInfo(jSONObject);
            Status status = getStatus(jSONObject);
            complianceResult.setAuthInfo(authInfo);
            complianceResult.setStatus(status);
            boolean z = false;
            if (jSONObject.optInt("show_auth", 0) == 1) {
                z = true;
            }
            complianceResult.setShowAuth(z);
            complianceResult.setDownloadPermit(jSONObject.optInt("download_permit"));
            complianceResult.setAppstorePermit(jSONObject.optInt("appstore_permit"));
            complianceResult.setMarketOnlineStatus(jSONObject.optInt("market_online_status", 15));
            complianceResult.setHijackPermit(jSONObject.optInt("hijack_permit"));
            complianceResult.setPackageName(jSONObject.optString(Constants.PACKAGE_NAME));
            complianceResult.setHijackUrl(jSONObject.optString("hijack_url"));
            complianceResult.setCode(jSONObject.optInt("code"));
            complianceResult.setMessage(jSONObject.optString("message"));
            complianceResult.setRequestDuration(jSONObject.optLong("request_duration", 0L));
            complianceResult.setBackWebUrl(jSONObject.optString("back_web_url"));
            complianceResult.setHwAppId(jSONObject.optString("hw_app_id"));
            complianceResult.setMarketDeepLink(jSONObject.optString("deep_link"));
            return complianceResult;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.ComplianceResult", "fj", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e, "ComplianceResult fromJson");
            return complianceResult;
        }
    }

    public static AuthInfo getAuthInfo(JSONObject jSONObject) {
        AuthInfo authInfo = new AuthInfo();
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("auth_info");
            if (jSONObjectOptJSONObject != null) {
                authInfo.setAppName(jSONObjectOptJSONObject.optString("app_name"));
                authInfo.setVersionName(jSONObjectOptJSONObject.optString("version_name"));
                authInfo.setUpdateTime(ToolUtils.optLong(jSONObjectOptJSONObject, "update_time"));
                authInfo.setSize(ToolUtils.optLong(jSONObjectOptJSONObject, "size"));
                authInfo.setDeveloperName(jSONObjectOptJSONObject.optString("developer_name"));
                authInfo.setPackageName(jSONObjectOptJSONObject.optString(Constants.PACKAGE_NAME));
                authInfo.setRegUrl(jSONObjectOptJSONObject.optString("reg_url"));
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("permissions");
                if (jSONArrayOptJSONArray != null) {
                    ArrayList arrayList = new ArrayList();
                    parsePermissionJsonArray(jSONArrayOptJSONArray, arrayList);
                    authInfo.setPermissions(arrayList);
                }
                authInfo.setPermissionUrl(jSONObjectOptJSONObject.optString("permission_classify_url"));
                authInfo.setPolicyUrl(jSONObjectOptJSONObject.optString("policy_url"));
                authInfo.setIconUrl(jSONObjectOptJSONObject.optString("icon_url"));
                authInfo.setDownloadUrl(jSONObjectOptJSONObject.optString("download_url"));
                authInfo.setDescUrl(jSONObjectOptJSONObject.optString("desc_url"));
                return authInfo;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.ComplianceResult", "getAuthInfo", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e, "ComplianceResult getAuthInfo");
        }
        return authInfo;
    }

    public static String toJson(ComplianceResult complianceResult) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            if (complianceResult.showAuth) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.putOpt("show_auth", Integer.valueOf(i));
            jSONObject.putOpt("download_permit", Integer.valueOf(complianceResult.downloadPermit));
            jSONObject.putOpt("appstore_permit", Integer.valueOf(complianceResult.appstorePermit));
            jSONObject.putOpt("market_online_status", Integer.valueOf(complianceResult.marketOnlineStatus));
            jSONObject.putOpt("hijack_permit", Integer.valueOf(complianceResult.hijackPermit));
            jSONObject.putOpt(Constants.PACKAGE_NAME, complianceResult.packageName);
            jSONObject.putOpt("hijack_url", complianceResult.hijackUrl);
            jSONObject.putOpt("code", Integer.valueOf(complianceResult.code));
            jSONObject.putOpt("message", complianceResult.message);
            jSONObject.putOpt("request_duration", Long.valueOf(complianceResult.requestDuration));
            jSONObject.putOpt("auth_info", generateAuthInfoJson(complianceResult.authInfo));
            jSONObject.putOpt("status", generateStatus(complianceResult.status));
            jSONObject.putOpt("back_web_url", complianceResult.backWebUrl);
            jSONObject.putOpt("hw_app_id", complianceResult.hwAppId);
            jSONObject.putOpt("deep_link", complianceResult.marketDeepLink);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.com6.ComplianceResult", "tj", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e, "ComplianceResult toJson");
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static void parsePermissionJsonArray(JSONArray jSONArray, List<AuthInfo.Permissions> list) {
        if (jSONArray != null && list != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    AuthInfo.Permissions permissions = new AuthInfo.Permissions();
                    permissions.setPermissionName(jSONObjectOptJSONObject.optString("permission_name"));
                    permissions.setPermissionDesc(jSONObjectOptJSONObject.optString("permission_desc"));
                    list.add(permissions);
                }
            }
        }
    }
}
