package com.ss.android.ugc.aweme.share.command;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes22.dex */
public class Schema implements Serializable {

    @SerializedName("activity_info")
    public String activityInfo;

    @SerializedName("confirm_button_text")
    public String buttonText;

    @SerializedName(MiPushCommandMessage.KEY_COMMAND)
    public String command;

    @SerializedName("share_user_did")
    public long did;

    @SerializedName("command_gen_scene")
    public String extra;

    @SerializedName("hide_popup")
    public boolean hidePopup;

    @SerializedName("share_user_iid")
    public long iid;

    @SerializedName("invalid_command")
    public int invalidCommand;

    @SerializedName("link_info")
    public String linkInfo;

    @SerializedName("log_pb")
    public LogPbBean logPbBean;

    @SerializedName("sec_uid")
    public String mSecUid;

    @SerializedName("popup_cover")
    public String popupCover;

    @SerializedName("reflow_fail_toast")
    public String reflowFailToast;

    @SerializedName("schema_type")
    public int schemaType;

    @SerializedName("schema_detail")
    public SchemaDetail schemeDetail;

    @SerializedName("extra_info")
    public ShareExtraInfo shareExtraInfo;

    @SerializedName("share_scene")
    public String shareScene;

    @SerializedName("share_user_avatar")
    public UrlModel shareUserAvatar;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName("subhead_template")
    public String subheadTemplate;

    @SerializedName("schema")
    public String schema = "";

    @SerializedName("share_user_id")
    public String shareUserId = "";

    @SerializedName("share_user_name")
    public String shareUserName = "";

    @SerializedName("rid")
    public String rid = "";

    @SerializedName("relation_from")
    public String relationFrom = "";

    @SerializedName("share_sdk")
    public String shareSdk = "";
    public String relationTag = "";
    public HashMap<String, String> commonMobParams = new HashMap<>();

    public String getActivityInfo() {
        return this.activityInfo;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public HashMap<String, String> getCommonMobParams() {
        return this.commonMobParams;
    }

    public long getDid() {
        return this.did;
    }

    public String getExtra() {
        return this.extra;
    }

    public long getIid() {
        return this.iid;
    }

    public int getInvalidCommand() {
        return this.invalidCommand;
    }

    public String getLinkInfo() {
        return this.linkInfo;
    }

    public LogPbBean getLogPbBean() {
        return this.logPbBean;
    }

    public String getPopupCover() {
        return this.popupCover;
    }

    public String getReflowFailToast() {
        return this.reflowFailToast;
    }

    public String getRelationFrom() {
        return this.relationFrom;
    }

    public String getRelationTag() {
        return this.relationTag;
    }

    public String getRid() {
        return this.rid;
    }

    public String getSchema() {
        return this.schema;
    }

    public int getSchemaType() {
        return this.schemaType;
    }

    public SchemaDetail getSchemeDetail() {
        return this.schemeDetail;
    }

    public String getSecUid() {
        return this.mSecUid;
    }

    public ShareExtraInfo getShareExtraInfo() {
        return this.shareExtraInfo;
    }

    public String getShareScene() {
        return this.shareScene;
    }

    public String getShareSdk() {
        return this.shareSdk;
    }

    public UrlModel getShareUserAvatar() {
        return this.shareUserAvatar;
    }

    public String getShareUserId() {
        return this.shareUserId;
    }

    public String getShareUserName() {
        return this.shareUserName;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMsg() {
        return this.statusMsg;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public String getSubheadTemplate() {
        return this.subheadTemplate;
    }

    public boolean isHidePopup() {
        return this.hidePopup;
    }

    public String getLogPbImprId() {
        LogPbBean logPbBean = this.logPbBean;
        if (logPbBean != null) {
            return logPbBean.getImprId();
        }
        return "";
    }

    public int getFollowStatus() {
        SchemaDetail schemaDetail = this.schemeDetail;
        if (schemaDetail != null && schemaDetail.getChatInfo() != null) {
            return this.schemeDetail.getChatInfo().getFollowStatus();
        }
        return 0;
    }

    public boolean getIsCanShowChat() {
        SchemaDetail schemaDetail = this.schemeDetail;
        if (schemaDetail != null && schemaDetail.getChatInfo() != null) {
            return this.schemeDetail.getChatInfo().isCanShowChat();
        }
        return false;
    }

    public void setActivityInfo(String str) {
        this.activityInfo = str;
    }

    public void setButtonText(String str) {
        this.buttonText = str;
    }

    public void setCommonMobParams(HashMap<String, String> map) {
        this.commonMobParams = map;
    }

    public void setDid(long j) {
        this.did = j;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setHidePopup(boolean z) {
        this.hidePopup = z;
    }

    public void setIid(long j) {
        this.iid = j;
    }

    public void setPopupCover(String str) {
        this.popupCover = str;
    }

    public void setRelationFrom(String str) {
        this.relationFrom = str;
    }

    public void setRelationTag(String str) {
        this.relationTag = str;
    }

    public void setRid(String str) {
        this.rid = str;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public void setSchemaType(int i) {
        this.schemaType = i;
    }

    public void setSchemeDetail(SchemaDetail schemaDetail) {
        this.schemeDetail = schemaDetail;
    }

    public void setSecUid(String str) {
        this.mSecUid = str;
    }

    public void setShareScene(String str) {
        this.shareScene = str;
    }

    public void setShareSdk(String str) {
        this.shareSdk = str;
    }

    public void setShareUserAvatar(UrlModel urlModel) {
        this.shareUserAvatar = urlModel;
    }

    public void setShareUserId(String str) {
        this.shareUserId = str;
    }

    public void setShareUserName(String str) {
        this.shareUserName = str;
    }

    public void setStatusCode(int i) {
        this.statusCode = i;
    }

    public void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }
}
