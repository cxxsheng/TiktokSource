package com.ss.android.ugc.aweme.services.share_story.cloud;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.SortedGsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes11.dex */
public final class CloudCacheKey {

    @SerializedName("authorName")
    public String authorName;

    @SerializedName("caption")
    public String caption;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("titleInfo")
    public String titleInfo;

    @SerializedName("type")
    public String type;

    @SerializedName("version")
    public String version;

    public final String getAuthorName() {
        return this.authorName;
    }

    public final String getCaption() {
        return this.caption;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getTitleInfo() {
        return this.titleInfo;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String toSortedJson() {
        return SortedGsonUtil.toJson(this);
    }

    public final void setAuthorName(String str) {
        this.authorName = str;
    }

    public final void setCaption(String str) {
        this.caption = str;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setTitleInfo(String str) {
        this.titleInfo = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }
}
