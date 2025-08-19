package com.ss.android.ugc.aweme.lvideo;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class EntHistoryInfo {

    @SerializedName("has_update")
    public Boolean _hasUpdate;

    @SerializedName("lvideo_label")
    public Integer _lVideoLabel;

    @SerializedName("series_label")
    public Integer _seriesLabel;

    @SerializedName("album_id")
    public String albumId;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("episode_id")
    public String episodeId;

    @SerializedName("progress")
    public Integer progress;

    @SerializedName("series_id")
    public String seriesId;

    @SerializedName("update_text")
    public String updateText;

    @SerializedName("watch_text")
    public String watchText;

    public final String getAlbumId() {
        return this.albumId;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getEpisodeId() {
        return this.episodeId;
    }

    public final Integer getProgress() {
        return this.progress;
    }

    public final String getSeriesId() {
        return this.seriesId;
    }

    public final String getUpdateText() {
        return this.updateText;
    }

    public final String getWatchText() {
        return this.watchText;
    }

    public final Integer getMobLabel() {
        Integer num = this._lVideoLabel;
        if (num == null) {
            return this._seriesLabel;
        }
        return num;
    }

    public final boolean getHasUpdate() {
        return Intrinsics.areEqual(this._hasUpdate, Boolean.TRUE);
    }

    public final int getLVideoLabel() {
        Integer num = this._lVideoLabel;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final int getSeriesLabel() {
        Integer num = this._seriesLabel;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final void setAlbumId(String str) {
        this.albumId = str;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setEpisodeId(String str) {
        this.episodeId = str;
    }

    public final void setProgress(Integer num) {
        this.progress = num;
    }

    public final void setSeriesId(String str) {
        this.seriesId = str;
    }

    public final void setUpdateText(String str) {
        this.updateText = str;
    }

    public final void setWatchText(String str) {
        this.watchText = str;
    }
}
