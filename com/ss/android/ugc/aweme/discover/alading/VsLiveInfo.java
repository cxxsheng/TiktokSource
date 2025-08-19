package com.ss.android.ugc.aweme.discover.alading;

import X.C21643419gL;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class VsLiveInfo implements Serializable {
    public static final C21643419gL Companion = new Object() { // from class: X.19gL
    };

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("episode_extra")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public Episode episodeExtra;

    @SerializedName("live_type")
    public int liveType = -1;

    @SerializedName("poster_url")
    public UrlModel posterUrl;

    @SerializedName("room_id")
    public String roomId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("video_stage")
    public String videoStage;

    @SerializedName("video_title")
    public String videoTitle;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final Episode getEpisodeExtra() {
        return this.episodeExtra;
    }

    public final int getLiveType() {
        return this.liveType;
    }

    public final UrlModel getPosterUrl() {
        return this.posterUrl;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVideoStage() {
        return this.videoStage;
    }

    public final String getVideoTitle() {
        return this.videoTitle;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setEpisodeExtra(Episode episode) {
        this.episodeExtra = episode;
    }

    public final void setLiveType(int i) {
        this.liveType = i;
    }

    public final void setPosterUrl(UrlModel urlModel) {
        this.posterUrl = urlModel;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVideoStage(String str) {
        this.videoStage = str;
    }

    public final void setVideoTitle(String str) {
        this.videoTitle = str;
    }
}
