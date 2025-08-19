package com.ss.android.ugc.aweme.miniapp_api.model;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ShareInfoResp {
    public Data data;
    public int errNo = -1;
    public String message;

    public static class AppInfo {
        public String icon;
        public String name;
        public int type;
    }

    public static class Data {
        public AppInfo appInfo;
        public ShareInfo shareInfo;
    }

    public static class ShareInfo {
        public String appId;
        public String did;
        public int hostId;
        public String imageUrl;
        public String query;
        public String title;
        public String uid;
    }

    public static ShareInfoResp parse(String str) {
        ShareInfoResp shareInfoResp = new ShareInfoResp();
        try {
            JSONObject jSONObject = new JSONObject(str);
            shareInfoResp.errNo = jSONObject.optInt("err_no");
            shareInfoResp.message = jSONObject.optString("message");
            Data data = new Data();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            ShareInfo shareInfo = new ShareInfo();
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("share_info");
            shareInfo.hostId = jSONObjectOptJSONObject2.optInt("host_id");
            shareInfo.appId = jSONObjectOptJSONObject2.optString(Constants.APP_ID);
            shareInfo.title = jSONObjectOptJSONObject2.optString(MiPushMessage.KEY_TITLE);
            shareInfo.imageUrl = jSONObjectOptJSONObject2.optString("image_url");
            shareInfo.query = jSONObjectOptJSONObject2.optString("query");
            shareInfo.uid = jSONObjectOptJSONObject2.optString("uid");
            shareInfo.did = jSONObjectOptJSONObject2.optString("did");
            AppInfo appInfo = new AppInfo();
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("app_info");
            appInfo.name = jSONObjectOptJSONObject3.optString("name");
            appInfo.icon = jSONObjectOptJSONObject3.optString("icon");
            appInfo.type = jSONObjectOptJSONObject3.optInt("type");
            data.shareInfo = shareInfo;
            data.appInfo = appInfo;
            shareInfoResp.data = data;
            return shareInfoResp;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min2.mo.sha182", "pa", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return shareInfoResp;
        }
    }
}
