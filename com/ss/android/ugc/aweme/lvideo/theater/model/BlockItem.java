package com.ss.android.ugc.aweme.lvideo.theater.model;

import X.InterfaceC2383809Fp;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.longvideo.TheaterGuide;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes45.dex */
public final class BlockItem implements InterfaceC2383809Fp {

    @SerializedName("action")
    public final ActionInfo action;

    @SerializedName("album_id")
    public final String albumId;

    @SerializedName("album_info")
    public final AlbumInfoStruct albumInfo;

    @SerializedName("block_id")
    public final String blockId;

    @SerializedName("episode_history")
    public final HistoryInfo episodeHistory;

    @SerializedName("episode_info")
    public final EpisodeInfoStructNew episodeInfoStruct;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("item_size")
    public final int itemSize;

    @SerializedName("item_type")
    public final int itemType;

    @SerializedName("sub_title")
    public final String subTitle;

    @SerializedName("theater_guide")
    public final TheaterGuide theaterGuide;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("video_info")
    public final SimpleVideoInfo videoInfo;

    public final ActionInfo getAction() {
        return this.action;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final AlbumInfoStruct getAlbumInfo() {
        return this.albumInfo;
    }

    public final String getBlockId() {
        return this.blockId;
    }

    public final HistoryInfo getEpisodeHistory() {
        return this.episodeHistory;
    }

    public final EpisodeInfoStructNew getEpisodeInfoStruct() {
        return this.episodeInfoStruct;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final int getItemSize() {
        return this.itemSize;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final TheaterGuide getTheaterGuide() {
        return this.theaterGuide;
    }

    public final String getTitle() {
        return this.title;
    }

    public final SimpleVideoInfo getVideoInfo() {
        return this.videoInfo;
    }
}
