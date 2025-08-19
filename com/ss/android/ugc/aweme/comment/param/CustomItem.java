package com.ss.android.ugc.aweme.comment.param;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class CustomItem implements Serializable {

    @SerializedName("common_id")
    public String commonId;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("tag")
    public String tag;

    public final String getCommonId() {
        return this.commonId;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getTag() {
        return this.tag;
    }

    public final void setCommonId(String str) {
        this.commonId = str;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setTag(String str) {
        this.tag = str;
    }
}
