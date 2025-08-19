package com.bytedance.bdp.appbase.service.protocol.download;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class DownloadModel {
    public String appName;
    public JSONArray backupUrls;
    public int caller;
    public String downloadUrl;
    public JSONObject extra;
    public String guid;
    public String icon;
    public long id;
    public String operation;
    public JSONObject originJson;
    public String pkgName;
    public int targetVersion = -1;
    public boolean downloadInMainProcess = true;

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = this.originJson;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("guid", this.guid);
            jSONObject2.put("id", this.id);
            jSONObject2.put("app_name", this.appName);
            jSONObject2.put("pkg_name", this.pkgName);
            jSONObject2.put("target_version", this.targetVersion);
            jSONObject2.put("icon", this.icon);
            jSONObject2.put("download_url", this.downloadUrl);
            jSONObject2.put("backup_urls", this.backupUrls);
            jSONObject2.put(MiPushMessage.KEY_EXTRA, this.extra);
            jSONObject2.put("operation", this.operation);
            jSONObject2.put("requestCaller", this.caller);
            return jSONObject2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.se.pro12.do.DownloadModel", "tj", "org/json/JSONException", ProfileManager.VERSION);
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("DownloadModel", e);
            }
            return jSONObject2;
        }
    }

    public static DownloadModel fromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        DownloadModel downloadModel = new DownloadModel();
        downloadModel.originJson = jSONObject;
        downloadModel.guid = jSONObject.optString("guid");
        downloadModel.id = jSONObject.optLong("id");
        downloadModel.appName = jSONObject.optString("app_name");
        downloadModel.pkgName = jSONObject.optString("pkg_name");
        downloadModel.targetVersion = jSONObject.optInt("target_version");
        downloadModel.icon = jSONObject.optString("icon");
        downloadModel.downloadUrl = jSONObject.optString("download_url");
        downloadModel.backupUrls = jSONObject.optJSONArray("backup_urls");
        downloadModel.extra = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        downloadModel.operation = jSONObject.optString("operation");
        downloadModel.caller = jSONObject.optInt("requestCaller", 0);
        return downloadModel;
    }
}
