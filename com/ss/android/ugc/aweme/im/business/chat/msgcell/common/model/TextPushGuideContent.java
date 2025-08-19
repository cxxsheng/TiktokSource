package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model;

import X.C581150Mk2;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;

/* loaded from: classes29.dex */
public final class TextPushGuideContent extends BaseContent {

    @SerializedName("extra_str")
    public String extraStr;

    @SerializedName("group_id")
    public Double groupId;

    @SerializedName("notice_url_v2")
    public String noticeUrlV2;

    @SerializedName("push_action_v2")
    public String pushActionV2;

    @SerializedName("push_content")
    public String pushContent;

    @SerializedName("push_content_v2")
    public String pushContentV2;

    @SerializedName("push_key")
    public String pushKey;

    @SerializedName("push_title_v2")
    public String pushTitleV2;

    @SerializedName("push_ui_compat_content_v2")
    public String pushUiCompatContent;

    @SerializedName("rule_id")
    public String ruleId;

    public final String getExtraStr() {
        return this.extraStr;
    }

    public final Double getGroupId() {
        return this.groupId;
    }

    public final String getNoticeUrlV2() {
        return this.noticeUrlV2;
    }

    public final String getPushActionV2() {
        return this.pushActionV2;
    }

    public final String getPushContent() {
        return this.pushContent;
    }

    public final String getPushContentV2() {
        return this.pushContentV2;
    }

    public final String getPushKey() {
        return this.pushKey;
    }

    public final String getPushTitleV2() {
        return this.pushTitleV2;
    }

    public final String getPushUiCompatContent() {
        return this.pushUiCompatContent;
    }

    public final String getRuleId() {
        return this.ruleId;
    }

    public TextPushGuideContent() {
        String str;
        String str2;
        boolean z = C581150Mk2.LIZ;
        boolean z2 = C581150Mk2.LIZ;
        if (z2) {
            str = "开启消息通知，及时接收对方消息 去开启";
        } else {
            str = "想及时收到对方的回复，快去打开消息推送设置吧。";
        }
        this.pushContent = str;
        if (z2) {
            str2 = "去开启";
        } else {
            str2 = "打开消息推送设置";
        }
        this.pushKey = str2;
        this.groupId = Double.valueOf(0.0d);
        this.ruleId = "";
        this.extraStr = "";
    }

    public final void setExtraStr(String str) {
        this.extraStr = str;
    }

    public final void setGroupId(Double d) {
        this.groupId = d;
    }

    public final void setNoticeUrlV2(String str) {
        this.noticeUrlV2 = str;
    }

    public final void setPushActionV2(String str) {
        this.pushActionV2 = str;
    }

    public final void setPushContent(String str) {
        this.pushContent = str;
    }

    public final void setPushContentV2(String str) {
        this.pushContentV2 = str;
    }

    public final void setPushKey(String str) {
        this.pushKey = str;
    }

    public final void setPushTitleV2(String str) {
        this.pushTitleV2 = str;
    }

    public final void setPushUiCompatContent(String str) {
        this.pushUiCompatContent = str;
    }

    public final void setRuleId(String str) {
        this.ruleId = str;
    }
}
