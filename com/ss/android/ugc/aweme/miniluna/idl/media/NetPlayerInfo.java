package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes42.dex */
public final class NetPlayerInfo {

    @SerializedName("expire_at")
    public long expireAt;

    @SerializedName("media_id")
    public String mediaId = "";

    @SerializedName("url_player_info")
    public String urlPlayerInfo = "";

    @SerializedName("video_model")
    public String videoModelString = "";

    @SerializedName("video_model_type")
    public Integer videoModelType;

    public final long getExpireAt() {
        return this.expireAt;
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final String getUrlPlayerInfo() {
        return this.urlPlayerInfo;
    }

    public final String getVideoModelString() {
        return this.videoModelString;
    }

    public final Integer getVideoModelType() {
        return this.videoModelType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetPlayerInfo(vid='");
        sb.append(this.mediaId);
        sb.append("', urlPlayerInfo='");
        sb.append(this.urlPlayerInfo);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final void setExpireAt(long j) {
        this.expireAt = j;
    }

    public final void setMediaId(String str) {
        this.mediaId = str;
    }

    public final void setUrlPlayerInfo(String str) {
        this.urlPlayerInfo = str;
    }

    public final void setVideoModelString(String str) {
        this.videoModelString = str;
    }

    public final void setVideoModelType(Integer num) {
        this.videoModelType = num;
    }
}
