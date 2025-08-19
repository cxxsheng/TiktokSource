package com.ss.android.ugc.aweme.musicdsp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes42.dex */
public final class MusicPermission implements Serializable {

    @SerializedName("collect_available")
    public Boolean collectAvailable;

    @SerializedName("download_available")
    public Boolean downloadavailable;

    @SerializedName("playlist_available")
    public Boolean playlistAvailable;

    @SerializedName("share_enable")
    public Boolean shareEnable;

    @SerializedName("story_share")
    public Boolean storyEnable;

    public final Boolean getCollectAvailable() {
        return this.collectAvailable;
    }

    public final Boolean getDownloadavailable() {
        return this.downloadavailable;
    }

    public final Boolean getPlaylistAvailable() {
        return this.playlistAvailable;
    }

    public final Boolean getShareEnable() {
        return this.shareEnable;
    }

    public final Boolean getStoryEnable() {
        return this.storyEnable;
    }

    public MusicPermission() {
        Boolean bool = Boolean.FALSE;
        this.shareEnable = bool;
        this.storyEnable = bool;
        this.playlistAvailable = bool;
        this.collectAvailable = bool;
        this.downloadavailable = bool;
    }

    public final void setCollectAvailable(Boolean bool) {
        this.collectAvailable = bool;
    }

    public final void setDownloadavailable(Boolean bool) {
        this.downloadavailable = bool;
    }

    public final void setPlaylistAvailable(Boolean bool) {
        this.playlistAvailable = bool;
    }

    public final void setShareEnable(Boolean bool) {
        this.shareEnable = bool;
    }

    public final void setStoryEnable(Boolean bool) {
        this.storyEnable = bool;
    }
}
