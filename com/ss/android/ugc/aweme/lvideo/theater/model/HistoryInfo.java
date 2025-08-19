package com.ss.android.ugc.aweme.lvideo.theater.model;

import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.PayInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes45.dex */
public final class HistoryInfo {

    @SerializedName("album_id")
    public final String albumId;

    @SerializedName("album_item_id")
    public final String albumItemId;

    @SerializedName("cover_url")
    public final String coverUrl;

    @SerializedName("episode_id")
    public final String episodeId;

    @SerializedName("episode_type")
    public final Long episodeType;

    @SerializedName("has_update")
    public final boolean hasUpdate;

    @SerializedName("label")
    public final int label;

    @SerializedName("label_v2")
    public final int labelV2;

    @SerializedName("episode_look_at")
    public final String lookAt;

    @SerializedName("pay_info")
    public final PayInfo payInfo;

    @SerializedName("progress")
    public final int progress;

    @SerializedName("scheme_url")
    public final String schemaUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("updated_episode")
    public final String updateAt;

    public final String getAlbumId() {
        return this.albumId;
    }

    public final String getAlbumItemId() {
        return this.albumItemId;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getEpisodeId() {
        return this.episodeId;
    }

    public final Long getEpisodeType() {
        return this.episodeType;
    }

    public final boolean getHasUpdate() {
        return this.hasUpdate;
    }

    public final int getLabel() {
        return this.label;
    }

    public final int getLabelV2() {
        return this.labelV2;
    }

    public final String getLookAt() {
        return this.lookAt;
    }

    public final PayInfo getPayInfo() {
        return this.payInfo;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpdateAt() {
        return this.updateAt;
    }
}
