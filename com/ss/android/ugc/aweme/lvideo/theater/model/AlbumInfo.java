package com.ss.android.ugc.aweme.lvideo.theater.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes6.dex */
public final class AlbumInfo {

    @SerializedName("album_id")
    public final String albumId;

    @SerializedName("aweme_id")
    public final String awemeId;

    @SerializedName("cover")
    public final UrlModel cover;

    @SerializedName("duration")
    public final long duration;

    @SerializedName("episode_update_at")
    public final int episodeUpdateAt;

    @SerializedName("group_source")
    public final int groupSource;

    @SerializedName("label")
    public final Integer label;

    @SerializedName("score")
    public final String score;

    @SerializedName("seqs_count")
    public final int seqsCount;

    @SerializedName("status")
    public final int status = -1;

    @SerializedName("sub_title")
    public final String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final String getAlbumId() {
        return this.albumId;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getEpisodeUpdateAt() {
        return this.episodeUpdateAt;
    }

    public final int getGroupSource() {
        return this.groupSource;
    }

    public final Integer getLabel() {
        return this.label;
    }

    public final String getScore() {
        return this.score;
    }

    public final int getSeqsCount() {
        return this.seqsCount;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }
}
