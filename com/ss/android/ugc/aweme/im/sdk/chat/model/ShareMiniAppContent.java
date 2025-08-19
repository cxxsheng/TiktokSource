package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ShareMiniAppContent extends BaseContent {

    @SerializedName(Constants.APP_ID)
    public String appId;

    @SerializedName("app_name")
    public String appName;

    @SerializedName("content_type")
    public String contentType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra extra;

    @SerializedName("general_desc")
    public String generalDesc;

    @SerializedName("general_title")
    public String generalTitle;

    @SerializedName("image_url")
    public String imageUrl;

    @SerializedName("is_game")
    public boolean isGame;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName("query")
    public String query;

    @SerializedName("receiver_hint")
    public String receiverHint;

    @SerializedName("sender_hint")
    public String senderHint;

    @SerializedName("tag")
    public String tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("token")
    public String token;

    public static class Extra implements Serializable {

        @SerializedName("aweType")
        public int aweType;

        @SerializedName("bdp_any_params")
        public JSONObject bdpAnyParams;

        @SerializedName("bdp_any_params_str")
        public String bdpAnyParamsStr;

        @SerializedName("bdp_log_params")
        public JSONObject bdpLogParams;

        @SerializedName("bdp_log_params_str")
        public String bdpLogParamsStr;

        @SerializedName("channel")
        public String channel;

        @SerializedName("content_type")
        public String contentType;

        @SerializedName("general_desc")
        public String generalDesc;

        @SerializedName("general_title")
        public String generalTitle;

        @SerializedName("position")
        public String position;

        @SerializedName("receiver_hint")
        public String receiverHint;

        @SerializedName("sender_hint")
        public String senderHint;

        @SerializedName("tag")
        public String tag;

        public String getChannel() {
            return this.channel;
        }

        public JSONObject getBdpAnyParams() {
            JSONObject jSONObjectOptJSONObject;
            if (this.bdpAnyParams == null && this.bdpAnyParamsStr != null) {
                try {
                    this.bdpAnyParams = new JSONObject(this.bdpAnyParamsStr);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sha69", "gbdpany1p", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            JSONObject jSONObject = this.bdpAnyParams;
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("nameValuePairs")) != null) {
                this.bdpAnyParams = jSONObjectOptJSONObject;
            }
            return this.bdpAnyParams;
        }

        public JSONObject getBdpLogParams() {
            JSONObject jSONObjectOptJSONObject;
            if (this.bdpLogParams == null && this.bdpLogParamsStr != null) {
                try {
                    this.bdpLogParams = new JSONObject(this.bdpLogParamsStr);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sha69", "gbdplp", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            JSONObject jSONObject = this.bdpLogParams;
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("nameValuePairs")) != null) {
                this.bdpLogParams = jSONObjectOptJSONObject;
            }
            return this.bdpLogParams;
        }

        public void setChannel(String str) {
            this.channel = str;
        }
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getContentType() {
        return this.contentType;
    }

    public Extra getExtra() {
        return this.extra;
    }

    public String getGeneralDesc() {
        return this.generalDesc;
    }

    public String getGeneralTitle() {
        return this.generalTitle;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getPushDetail() {
        return this.pushDetail;
    }

    public String getQuery() {
        return this.query;
    }

    public String getReceiverHint() {
        return this.receiverHint;
    }

    public String getSenderHint() {
        return this.senderHint;
    }

    public String getTag() {
        return this.tag;
    }

    public String getTitle() {
        return this.title;
    }

    public String getToken() {
        return this.token;
    }

    public boolean isGame() {
        return this.isGame;
    }

    public String getExtraStr() {
        return GsonProtectorUtils.toJson(new Gson(), this.extra);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getAppName());
        sb.append(" ");
        sb.append(getTitle());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public Serializable transformForIntent() {
        JSONObject jSONObject;
        Extra extra = this.extra;
        if (extra != null && (jSONObject = extra.bdpAnyParams) != null) {
            extra.bdpAnyParamsStr = GsonUtil.LJIIJJI(jSONObject);
            this.extra.bdpAnyParams = null;
        }
        return this;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("game");
        builder.LJI(this.title);
        SharePackage sharePackage = new SharePackage(builder);
        Bundle extras = sharePackage.getExtras();
        extras.putString("app_name", this.appName);
        extras.putString("thumb_url", this.imageUrl);
        extras.putBoolean("is_game", this.isGame);
        extras.putString("query", this.query);
        extras.putString(Constants.APP_ID, this.appId);
        extras.putString("token", this.token);
        extras.putString(MiPushMessage.KEY_EXTRA, GsonUtil.LJIIJJI(this.extra));
        return sharePackage;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            if (this.isGame) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114498));
                sb.append(" ");
                sb.append(this.appName);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114494));
            sb2.append(" ");
            sb2.append(this.appName);
            return StringBuilderCache.release(sb2);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            if (this.isGame) {
                return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114498);
            }
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114494);
        }
        if (this.isGame) {
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114497, this.appName);
        }
        return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114493, this.appName);
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setContentType(String str) {
        this.contentType = str;
    }

    public void setExtra(Extra extra) {
        this.extra = extra;
    }

    public void setGame(boolean z) {
        this.isGame = z;
    }

    public void setGeneralDesc(String str) {
        this.generalDesc = str;
    }

    public void setGeneralTitle(String str) {
        this.generalTitle = str;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public void setQuery(String str) {
        this.query = str;
    }

    public void setReceiverHint(String str) {
        this.receiverHint = str;
    }

    public void setSenderHint(String str) {
        this.senderHint = str;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public static ShareMiniAppContent fromSharePackage(SharePackage sharePackage) {
        ShareMiniAppContent shareMiniAppContent = new ShareMiniAppContent();
        shareMiniAppContent.appName = sharePackage.getExtras().getString("app_name");
        shareMiniAppContent.title = sharePackage.getTitle();
        shareMiniAppContent.imageUrl = sharePackage.getExtras().getString("thumb_url");
        shareMiniAppContent.pushDetail = sharePackage.getExtras().getString("app_name");
        shareMiniAppContent.isGame = sharePackage.getExtras().getBoolean("is_game", false);
        shareMiniAppContent.query = sharePackage.getExtras().getString("query");
        shareMiniAppContent.appId = sharePackage.getExtras().getString(Constants.APP_ID);
        shareMiniAppContent.token = sharePackage.getExtras().getString("token");
        if (shareMiniAppContent.isGame) {
            shareMiniAppContent.setType(2401);
            shareMiniAppContent.title = sharePackage.getDescription();
        } else {
            shareMiniAppContent.setType(2402);
        }
        setContentByExtra(shareMiniAppContent, sharePackage);
        return shareMiniAppContent;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) {
        if (i == 1) {
            if (this.isGame) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114498));
                sb.append(" ");
                sb.append(this.appName);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114494));
            sb2.append(" ");
            sb2.append(this.appName);
            return StringBuilderCache.release(sb2);
        }
        if (this.isGame) {
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114498);
        }
        return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114494);
    }

    public static void setContentByExtra(ShareMiniAppContent shareMiniAppContent, SharePackage sharePackage) {
        Extra extra;
        String string = sharePackage.getExtras().getString(MiPushMessage.KEY_EXTRA);
        String string2 = sharePackage.getExtras().getString("position");
        try {
            extra = (Extra) GsonUtil.LJ(Extra.class, string);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.sha146", "secon2bex", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (extra == null) {
            extra = new Extra();
        }
        shareMiniAppContent.extra = extra;
        extra.position = string2;
        extra.bdpAnyParamsStr = sharePackage.getExtras().getString("bdp_any_params");
        shareMiniAppContent.extra.bdpLogParamsStr = sharePackage.getExtras().getString("bdp_log_params");
        int i = extra.aweType;
        if (i == 2403) {
            shareMiniAppContent.type = i;
            shareMiniAppContent.generalTitle = extra.generalTitle;
            shareMiniAppContent.generalDesc = extra.generalDesc;
            shareMiniAppContent.senderHint = extra.senderHint;
            shareMiniAppContent.receiverHint = extra.receiverHint;
            shareMiniAppContent.tag = extra.tag;
            shareMiniAppContent.contentType = extra.contentType;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgSearchContent(Message message, boolean z, boolean z2, String str, int i) {
        return getSearchContent();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        if (getType() == 2403) {
            if (z) {
                return this.receiverHint;
            }
            return this.senderHint;
        }
        return getMsgHint();
    }
}
