package com.ss.android.ugc.aweme.im.sdk.chatprofile.model;

import X.C1446705eg;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes23.dex */
public final class ChooseMemberLimitData implements Serializable {

    @SerializedName("already_create_count")
    public String alreadyCreateCnt;

    @SerializedName("is_default_show")
    public boolean defaultShow;

    @SerializedName("group_type")
    public String groupType;

    @SerializedName("is_enable")
    public boolean isEnable = true;

    @SerializedName("rules")
    public List<C1446705eg> rules;

    @SerializedName("tips")
    public String tips;

    @SerializedName("tips_warning")
    public boolean tipsWarning;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getAlreadyCreateCnt() {
        return this.alreadyCreateCnt;
    }

    public final boolean getDefaultShow() {
        return this.defaultShow;
    }

    public final String getGroupType() {
        return this.groupType;
    }

    public final List<C1446705eg> getRules() {
        return this.rules;
    }

    public final String getTips() {
        return this.tips;
    }

    public final boolean getTipsWarning() {
        return this.tipsWarning;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    public final void setAlreadyCreateCnt(String str) {
        this.alreadyCreateCnt = str;
    }

    public final void setDefaultShow(boolean z) {
        this.defaultShow = z;
    }

    public final void setEnable(boolean z) {
        this.isEnable = z;
    }

    public final void setGroupType(String str) {
        this.groupType = str;
    }

    public final void setRules(List<C1446705eg> list) {
        this.rules = list;
    }

    public final void setTips(String str) {
        this.tips = str;
    }

    public final void setTipsWarning(boolean z) {
        this.tipsWarning = z;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
