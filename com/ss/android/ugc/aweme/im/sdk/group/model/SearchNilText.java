package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class SearchNilText implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("link")
    public String link;

    @SerializedName("url")
    public String url;

    public final String getContent() {
        return this.content;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setLink(String str) {
        this.link = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
