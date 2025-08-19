package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes54.dex */
public class DynamicNoticeContent extends BaseContent {

    @SerializedName("icon")
    public String icon = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("cover_url")
    public String coverUrl = "";

    @SerializedName("desc")
    public String desc = "";

    @SerializedName("jump_schema")
    public String jumpSchema = "";

    @SerializedName("hint")
    public String hint = "";

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getHint() {
        return this.hint;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String str = this.hint;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setHint(String str) {
        this.hint = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setJumpSchema(String str) {
        this.jumpSchema = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
