package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes15.dex */
public final class ScoreTags implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("color")
    public final String color;

    @SerializedName("dark_url")
    public final String darkUrl;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> extra;

    @SerializedName("extra_text")
    public final String extraText;

    @SerializedName("extra_url_list")
    public final List<String> extraUrlList;

    @SerializedName("height")
    public final int height;

    @SerializedName("text")
    public final String text;

    @SerializedName("type")
    public final int type;

    @SerializedName("url_list")
    public final List<String> urlList;

    @SerializedName("width")
    public final int width;

    public static final class Companion {
    }

    public final String getColor() {
        return this.color;
    }

    public final String getDarkUrl() {
        return this.darkUrl;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final String getExtraText() {
        return this.extraText;
    }

    public final List<String> getExtraUrlList() {
        return this.extraUrlList;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final int getWidth() {
        return this.width;
    }
}
