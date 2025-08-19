package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CommentHintInfo implements Serializable {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public CommentHintBarExtra extra;

    @SerializedName("icon_url_dark")
    public String iconUrlDark;

    @SerializedName("icon_url_light")
    public String iconUrlLight;

    @SerializedName("name")
    public String name;

    @SerializedName("red_point")
    public Integer redPoint;

    @SerializedName("schema_text")
    public String schemaText;

    @SerializedName("schema_url")
    public String schemaUrl;

    @SerializedName("type")
    public Integer type;

    public final CommentHintBarExtra getExtra() {
        return this.extra;
    }

    public final String getIconUrlDark() {
        return this.iconUrlDark;
    }

    public final String getIconUrlLight() {
        return this.iconUrlLight;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getRedPoint() {
        return this.redPoint;
    }

    public final String getSchemaText() {
        return this.schemaText;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public final Integer getType() {
        return this.type;
    }

    public final void setExtra(CommentHintBarExtra commentHintBarExtra) {
        this.extra = commentHintBarExtra;
    }

    public final void setIconUrlDark(String str) {
        this.iconUrlDark = str;
    }

    public final void setIconUrlLight(String str) {
        this.iconUrlLight = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setRedPoint(Integer num) {
        this.redPoint = num;
    }

    public final void setSchemaText(String str) {
        this.schemaText = str;
    }

    public final void setSchemaUrl(String str) {
        this.schemaUrl = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }
}
