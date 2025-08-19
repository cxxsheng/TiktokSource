package com.ss.android.ugc.aweme.miniapp_api.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class AdParamsModel {
    public String adLpStyle;
    public String appName;
    public int autoOpen;
    public long cid;
    public int downloadMode;
    public String downloadUrl;
    public String eventTag;
    public JSONObject extra;
    public String interceptFlag;
    public String logExtra;
    public String microAppUrl;
    public String openUrl;
    public String packageName;
    public String quickAppUrl;
    public String sourceAvatar;
    public String webTitle;
    public String webUrl;

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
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
            jSONObject.put("ad_lp_style", this.adLpStyle);
            jSONObject.put("intercept_flag", this.interceptFlag);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.mo.adp5", "tj", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static AdParamsModel fromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        AdParamsModel adParamsModel = new AdParamsModel();
        adParamsModel.cid = jSONObject.optLong("cid");
        adParamsModel.appName = jSONObject.optString("app_name");
        adParamsModel.packageName = jSONObject.optString(Constants.PACKAGE_NAME);
        adParamsModel.sourceAvatar = jSONObject.optString("source_avatar");
        adParamsModel.downloadUrl = jSONObject.optString("download_url");
        adParamsModel.openUrl = jSONObject.optString("open_url");
        adParamsModel.quickAppUrl = jSONObject.optString("quick_app_url");
        adParamsModel.microAppUrl = jSONObject.optString("micro_app_url");
        adParamsModel.webUrl = jSONObject.optString("web_url");
        adParamsModel.webTitle = jSONObject.optString("web_title");
        adParamsModel.autoOpen = jSONObject.optInt("auto_open");
        adParamsModel.downloadMode = jSONObject.optInt("download_mode");
        adParamsModel.logExtra = jSONObject.optString("log_extra");
        adParamsModel.eventTag = jSONObject.optString("event_tag");
        adParamsModel.extra = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        adParamsModel.interceptFlag = jSONObject.optString("intercept_flag");
        adParamsModel.adLpStyle = jSONObject.optString("ad_lp_style");
        return adParamsModel;
    }
}
