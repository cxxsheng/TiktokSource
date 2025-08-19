package com.bytedance.bdp.serviceapi.hostimpl.share;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class BdpShareBaseInfo {
    public String desc;
    public String entryPath;
    public String from;
    public String functionFrom;
    public String imMsgContent;
    public int imMsgType;
    public int imShareType;
    public String imageUrl;
    public String innerChannel;
    public boolean isPictureToken;
    public boolean isShieldSelf;
    public boolean isVideoShare;
    public String linkTitle;
    public String miniImageUrl;
    public String outerShareUrl;
    public String path;
    public String query;
    public String queryString;
    public String screenShotPath;
    public ShareAppInfo shareAppInfo;
    public ShareExtraInfo shareExtra;
    public String shareId;
    public String shareToken;
    public String shareType;
    public JSONArray taskIds;
    public String templateId;
    public String title;

    public static class ShareAppInfo {
        public String anchorExtra;
        public String appIcon;
        public String appId;
        public String appName;
        public String appSummary;
        public String homePath;
        public int orientation;
        public String schema;
        public String snapshotUrl;
        public String token;
        public String ttId;
        public int type;

        public ShareAppInfo() {
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShareAppInfo{appId='");
            sb.append(this.appId);
            sb.append('\'');
            sb.append(", ttId='");
            sb.append(this.ttId);
            sb.append('\'');
            sb.append(", appName='");
            sb.append(this.appName);
            sb.append('\'');
            sb.append(", appIcon='");
            sb.append(this.appIcon);
            sb.append('\'');
            sb.append(", appSummary='");
            sb.append(this.appSummary);
            sb.append('\'');
            sb.append(", type=");
            sb.append(this.type);
            sb.append(", schema='");
            sb.append(this.schema);
            sb.append('\'');
            sb.append(", anchorExtra='");
            sb.append(this.anchorExtra);
            sb.append('\'');
            sb.append(", snapshotUrl='");
            sb.append(this.snapshotUrl);
            sb.append('\'');
            sb.append(", orientation=");
            sb.append(this.orientation);
            sb.append(", token='");
            sb.append(this.token);
            sb.append('\'');
            sb.append(", homePath='");
            sb.append(this.homePath);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public ShareAppInfo(JSONObject jSONObject) {
            this.appId = jSONObject.optString("appId");
            this.ttId = jSONObject.optString("ttid");
            this.appName = jSONObject.optString("appName");
            this.appIcon = jSONObject.optString("appIcon");
            this.appSummary = jSONObject.optString("appSummary");
            this.type = jSONObject.optInt("appType");
            this.schema = jSONObject.optString("schema");
            this.anchorExtra = jSONObject.optString("anchorExtra");
            this.snapshotUrl = jSONObject.optString("snapshotUrl");
            this.orientation = jSONObject.optInt("orientation");
        }
    }

    public static class ShareExtraInfo {
        public JSONObject extraJson;

        public JSONObject toJson() {
            return this.extraJson;
        }

        public String toJsonString() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.extraJson);
        }

        public JSONObject getBdpAnyParam() {
            Object data = getData("bdp_any_params");
            if (data instanceof JSONObject) {
                return (JSONObject) data;
            }
            return new JSONObject();
        }

        public JSONObject getBdpLogParam() {
            Object data = getData("bdp_log_params");
            if (data instanceof JSONObject) {
                return (JSONObject) data;
            }
            return new JSONObject();
        }

        public void replace(JSONObject jSONObject) {
            this.extraJson = jSONObject;
        }

        public <T> T getData(String str) {
            return (T) this.extraJson.opt(str);
        }

        public ShareExtraInfo(JSONObject jSONObject) {
            this.extraJson = jSONObject == null ? new JSONObject() : jSONObject;
        }

        public void updateBdpAnyParam(String str, Object obj) throws JSONException {
            JSONObject bdpAnyParam = getBdpAnyParam();
            try {
                bdpAnyParam.put(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ser2.hos1.sha.bdp35", "ubdpany1par", "org/json/JSONException", ProfileManager.VERSION);
            }
            updateData("bdp_any_params", bdpAnyParam);
        }

        public void updateBdpLogParam(String str, Object obj) throws JSONException {
            JSONObject bdpLogParam = getBdpLogParam();
            try {
                bdpLogParam.put(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ser2.hos1.sha.bdp35", "ubdplpar", "org/json/JSONException", ProfileManager.VERSION);
            }
            updateData("bdp_log_params", bdpLogParam);
        }

        public void updateData(String str, Object obj) throws JSONException {
            try {
                this.extraJson.put(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ser2.hos1.sha.bdp35", "ud", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public BdpShareBaseInfo() {
    }

    public String getExtraString() {
        return this.shareExtra.toJsonString();
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (this.shareAppInfo == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("channel", this.innerChannel);
            jSONObject.put("from", this.from);
            jSONObject.put(MiPushMessage.KEY_TITLE, this.title);
            jSONObject.put("desc", this.desc);
            jSONObject.put("imageUrl", this.imageUrl);
            jSONObject.put("miniImageUrl", this.miniImageUrl);
            jSONObject.put("templateId", this.templateId);
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.path);
            jSONObject.put("query", this.query);
            jSONObject.put("queryString", this.queryString);
            jSONObject.put("entryPath", this.entryPath);
            jSONObject.put("token", this.shareToken);
            jSONObject.put("ugUrl", this.outerShareUrl);
            jSONObject.put("linkTitle", this.linkTitle);
            jSONObject.put("appId", this.shareAppInfo.appId);
            jSONObject.put("ttid", this.shareAppInfo.ttId);
            jSONObject.put("appName", this.shareAppInfo.appName);
            jSONObject.put("appIcon", this.shareAppInfo.appIcon);
            jSONObject.put("appType", this.shareAppInfo.type);
            jSONObject.put("appSummary", this.shareAppInfo.appSummary);
            jSONObject.put("share_id", this.shareId);
            jSONObject.put("schema", this.shareAppInfo.schema);
            jSONObject.put("anchorExtra", this.shareAppInfo.anchorExtra);
            jSONObject.put("snapshotUrl", this.shareAppInfo.snapshotUrl);
            jSONObject.put("orientation", this.shareAppInfo.orientation);
            jSONObject.put(MiPushMessage.KEY_EXTRA, getExtraString());
            jSONObject.put("homePath", this.shareAppInfo.homePath);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ser2.hos1.sha.bdp95", "tj", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpShareBaseInfo{innerChannel='");
        sb.append(this.innerChannel);
        sb.append('\'');
        sb.append(", from='");
        sb.append(this.from);
        sb.append('\'');
        sb.append(", shareType='");
        sb.append(this.shareType);
        sb.append('\'');
        sb.append(", title='");
        sb.append(this.title);
        sb.append('\'');
        sb.append(", desc='");
        sb.append(this.desc);
        sb.append('\'');
        sb.append(", imageUrl='");
        sb.append(this.imageUrl);
        sb.append('\'');
        sb.append(", miniImageUrl='");
        sb.append(this.miniImageUrl);
        sb.append('\'');
        sb.append(", outerShareUrl='");
        sb.append(this.outerShareUrl);
        sb.append('\'');
        sb.append(", templateId='");
        sb.append(this.templateId);
        sb.append('\'');
        sb.append(", path='");
        sb.append(this.path);
        sb.append('\'');
        sb.append(", query='");
        sb.append(this.query);
        sb.append('\'');
        sb.append(", queryString='");
        sb.append(this.queryString);
        sb.append('\'');
        sb.append(", entryPath='");
        sb.append(this.entryPath);
        sb.append('\'');
        sb.append(", linkTitle='");
        sb.append(this.linkTitle);
        sb.append('\'');
        sb.append(", shareExtra=");
        sb.append(this.shareExtra);
        sb.append(", shareAppInfo=");
        sb.append(this.shareAppInfo);
        sb.append(", shareToken='");
        sb.append(this.shareToken);
        sb.append('\'');
        sb.append(", isPictureToken=");
        sb.append(this.isPictureToken);
        sb.append(", isVideoShare=");
        sb.append(this.isVideoShare);
        sb.append(", isShieldSelf=");
        sb.append(this.isShieldSelf);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static BdpShareBaseInfo fromJson(JSONObject jSONObject) {
        return new BdpShareBaseInfo(jSONObject);
    }

    public <T> T getExtraData(String str) {
        return (T) this.shareExtra.getData(str);
    }

    public BdpShareBaseInfo(JSONObject jSONObject) {
        this.innerChannel = jSONObject.optString("channel");
        this.from = jSONObject.optString("from");
        this.title = jSONObject.optString(MiPushMessage.KEY_TITLE);
        this.desc = jSONObject.optString("desc");
        this.imageUrl = jSONObject.optString("imageUrl");
        this.miniImageUrl = jSONObject.optString("miniImageUrl");
        this.templateId = jSONObject.optString("templateId");
        this.path = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        this.query = jSONObject.optString("query");
        this.queryString = jSONObject.optString("queryString");
        this.entryPath = jSONObject.optString("entryPath");
        this.shareToken = jSONObject.optString("token");
        this.outerShareUrl = jSONObject.optString("ugUrl");
        this.linkTitle = jSONObject.optString("linkTitle");
        this.shareId = jSONObject.optString("share_id");
        this.taskIds = jSONObject.optJSONArray("task_ids");
        if (!TextUtils.isEmpty(jSONObject.optString("appId"))) {
            this.shareAppInfo = new ShareAppInfo(jSONObject);
        }
        this.shareExtra = new ShareExtraInfo(jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA));
    }

    public void updateExtraData(String str, Object obj) throws JSONException {
        this.shareExtra.updateData(str, obj);
    }
}
