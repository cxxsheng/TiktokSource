package com.ss.android.ugc.aweme.follow.innerpush;

import X.C1149880fv5;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;

/* loaded from: classes19.dex */
public final class FollowInnerPushContent extends BannerInfo {
    public static final C1149880fv5 Companion = new C1149880fv5();

    @SerializedName("action_word")
    public final String actionWord;
    public String avatarUrl;

    @SerializedName("chat_type")
    public final String chatType;

    @SerializedName("description_prefix")
    public final String descriptionPrefix;

    @SerializedName("ext_tag")
    public String extTag;
    public InnerPushMessage pushMessage;
    public String schema;
    public String title = "";
    public CharSequence text = "";
    public String businessType = "";

    public final String getActionWord() {
        return this.actionWord;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getBusinessType() {
        return this.businessType;
    }

    public final String getChatType() {
        return this.chatType;
    }

    public final String getDescriptionPrefix() {
        return this.descriptionPrefix;
    }

    public final String getExtTag() {
        return this.extTag;
    }

    public final InnerPushMessage getPushMessage() {
        return this.pushMessage;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public final void setBusinessType(String str) {
        this.businessType = str;
    }

    public final void setExtTag(String str) {
        this.extTag = str;
    }

    public final void setPushMessage(InnerPushMessage innerPushMessage) {
        this.pushMessage = innerPushMessage;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setText(CharSequence charSequence) {
        this.text = charSequence;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
