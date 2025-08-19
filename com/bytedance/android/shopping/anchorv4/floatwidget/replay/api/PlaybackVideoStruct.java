package com.bytedance.android.shopping.anchorv4.floatwidget.replay.api;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PlaybackVideoStruct implements Serializable {

    @SerializedName("aweme_id")
    public final String awemeId;

    @SerializedName("cover")
    public final String coverUrl;

    @SerializedName("duration")
    public final long duration;

    @SerializedName("height")
    public final long height;

    @SerializedName("play_url")
    public final String playUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("url_key")
    public final String urlKey;

    @SerializedName("vid")
    public final String videoId;

    @SerializedName("width")
    public final long width;

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final long getHeight() {
        return this.height;
    }

    public final String getPlayUrl() {
        return this.playUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrlKey() {
        return this.urlKey;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final long getWidth() {
        return this.width;
    }
}
