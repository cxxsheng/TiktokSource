package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes15.dex */
public final class KYAladdinAlbumInfo {

    @SerializedName("cover_height")
    public long coverHeight;

    @SerializedName("cover_width")
    public long coverWidth;

    @SerializedName("item_num")
    public int itemNum;

    @SerializedName("orientation")
    public int orientation;

    @SerializedName("play_count")
    public int playCount;

    @SerializedName("album_id")
    public String albumID = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("cover_url")
    public String coverUrl = "";

    @SerializedName("clip_cover_url")
    public String clipCoverUrl = "";

    public final String LIZ() {
        return this.albumID;
    }

    public final String LIZIZ() {
        return this.coverUrl;
    }

    public final int LIZJ() {
        return this.itemNum;
    }

    public final int LIZLLL() {
        return this.playCount;
    }

    public final String LJ() {
        return this.title;
    }
}
