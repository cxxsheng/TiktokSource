package com.bytedance.bdp.serviceapi.hostimpl.ad.entity;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdSiteDxppModel {
    public String appName;
    public int autoOpen;
    public long cid;
    public String currentMicroAppId;
    public int downloadMode;
    public int downloadToken;
    public String downloadUrl;
    public String eventTag;
    public JSONObject extra;
    public String logExtra;
    public String microAppUrl;
    public String openUrl;
    public JSONObject originalJson;
    public String packageName;
    public String quickAppUrl;
    public String sourceAvatar;
    public String webTitle;
    public String webUrl;

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = this.originalJson;
            if (jSONObject2 != null) {
                jSONObject.put("__original_json__", jSONObject2);
            }
            jSONObject.put("cid", this.cid);
            jSONObject.put("app_name", this.appName);
            jSONObject.put(Constants.PACKAGE_NAME, this.packageName);
            jSONObject.put("source_avatar", this.sourceAvatar);
            jSONObject.put("download_url", this.downloadUrl);
            jSONObject.put("open_url", this.openUrl);
            jSONObject.put("quick_app_url", this.quickAppUrl);
            jSONObject.put("micro_app_url", this.microAppUrl);
            jSONObject.put("web_url", this.webUrl);
            jSONObject.put("web_title", this.webTitle);
            jSONObject.put("auto_open", this.autoOpen);
            jSONObject.put("download_mode", this.downloadMode);
            jSONObject.put("log_extra", this.logExtra);
            jSONObject.put("event_tag", this.eventTag);
            jSONObject.put(MiPushMessage.KEY_EXTRA, this.extra);
            jSONObject.put("download_token", this.downloadToken);
            jSONObject.put("__current_micro_app_id__", this.currentMicroAppId);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ser2.hos1.ad.ent1.ads21", "tj", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static ParamCheckModel checkParams(JSONObject jSONObject) {
        return checkParams(jSONObject, true);
    }

    public static AdSiteDxppModel fromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        AdSiteDxppModel adSiteDxppModel = new AdSiteDxppModel();
        if (jSONObject.has("__original_json__")) {
            adSiteDxppModel.originalJson = jSONObject.optJSONObject("__original_json__");
        } else {
            adSiteDxppModel.originalJson = jSONObject;
        }
        adSiteDxppModel.cid = jSONObject.optLong("cid");
        adSiteDxppModel.appName = jSONObject.optString("app_name");
        adSiteDxppModel.packageName = jSONObject.optString(Constants.PACKAGE_NAME);
        adSiteDxppModel.sourceAvatar = jSONObject.optString("source_avatar");
        adSiteDxppModel.downloadUrl = jSONObject.optString("download_url");
        adSiteDxppModel.openUrl = jSONObject.optString("open_url");
        adSiteDxppModel.quickAppUrl = jSONObject.optString("quick_app_url");
        adSiteDxppModel.microAppUrl = jSONObject.optString("micro_app_url");
        adSiteDxppModel.webUrl = jSONObject.optString("web_url");
        adSiteDxppModel.webTitle = jSONObject.optString("web_title");
        adSiteDxppModel.autoOpen = jSONObject.optInt("auto_open");
        adSiteDxppModel.downloadMode = jSONObject.optInt("download_mode");
        adSiteDxppModel.logExtra = jSONObject.optString("log_extra");
        adSiteDxppModel.eventTag = jSONObject.optString("event_tag");
        adSiteDxppModel.extra = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        adSiteDxppModel.downloadToken = jSONObject.optInt("download_token");
        adSiteDxppModel.currentMicroAppId = jSONObject.optString("__current_micro_app_id__");
        return adSiteDxppModel;
    }

    public static ParamCheckModel checkParams(JSONObject jSONObject, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ParamCheckModel("cid", Number.class, z));
        arrayList.add(new ParamCheckModel("app_name", String.class, z));
        arrayList.add(new ParamCheckModel(Constants.PACKAGE_NAME, String.class, z));
        arrayList.add(new ParamCheckModel("source_avatar", String.class, false));
        arrayList.add(new ParamCheckModel("download_url", String.class, z));
        arrayList.add(new ParamCheckModel("open_url", String.class, false));
        arrayList.add(new ParamCheckModel("quick_app_url", String.class, false));
        arrayList.add(new ParamCheckModel("micro_app_url", String.class, false));
        arrayList.add(new ParamCheckModel("web_url", String.class, false));
        arrayList.add(new ParamCheckModel("web_title", String.class, false));
        arrayList.add(new ParamCheckModel("auto_open", Number.class, false));
        arrayList.add(new ParamCheckModel("download_mode", Number.class, false));
        arrayList.add(new ParamCheckModel("log_extra", JSONObject.class, false));
        arrayList.add(new ParamCheckModel("event_tag", String.class, false));
        arrayList.add(new ParamCheckModel(MiPushMessage.KEY_EXTRA, JSONObject.class, false));
        arrayList.add(new ParamCheckModel("download_token", Number.class, false));
        return ParamCheckModel.checkParams(jSONObject, arrayList);
    }
}
