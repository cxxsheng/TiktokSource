package com.ss.android.ugc.aweme.shortvideo.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes11.dex */
public final class PublishSlidesModel {

    @SerializedName("clips")
    public List<SlidesClipInfo> clips;

    @SerializedName("slides_duration")
    public SlidesDurationInfo durationInfo;

    @SerializedName("fast_import")
    public Integer fastImport;

    @SerializedName("image_album_music_info")
    public String imageAlbumMusicInfo;

    @SerializedName("image_category")
    public Integer imageCategory;

    @SerializedName("is_fast_import_video")
    public Integer isFastImportVideo;

    @SerializedName("is_long_video")
    public Integer isLongVideo2;

    @SerializedName("long_video")
    public Integer longVideo;

    @SerializedName("music_beats")
    public int[] musicBeats;

    public final List<SlidesClipInfo> getClips() {
        return this.clips;
    }

    public final SlidesDurationInfo getDurationInfo() {
        return this.durationInfo;
    }

    public final Integer getFastImport() {
        return this.fastImport;
    }

    public final String getImageAlbumMusicInfo() {
        return this.imageAlbumMusicInfo;
    }

    public final Integer getImageCategory() {
        return this.imageCategory;
    }

    public final Integer getLongVideo() {
        return this.longVideo;
    }

    public final int[] getMusicBeats() {
        return this.musicBeats;
    }

    public final Integer isFastImportVideo() {
        return this.isFastImportVideo;
    }

    public final Integer isLongVideo2() {
        return this.isLongVideo2;
    }

    public final void setClips(List<SlidesClipInfo> list) {
        this.clips = list;
    }

    public final void setDurationInfo(SlidesDurationInfo slidesDurationInfo) {
        this.durationInfo = slidesDurationInfo;
    }

    public final void setFastImport(Integer num) {
        this.fastImport = num;
    }

    public final void setFastImportVideo(Integer num) {
        this.isFastImportVideo = num;
    }

    public final void setImageAlbumMusicInfo(String str) {
        this.imageAlbumMusicInfo = str;
    }

    public final void setImageCategory(Integer num) {
        this.imageCategory = num;
    }

    public final void setLongVideo(Integer num) {
        this.longVideo = num;
    }

    public final void setLongVideo2(Integer num) {
        this.isLongVideo2 = num;
    }

    public final void setMusicBeats(int[] iArr) {
        this.musicBeats = iArr;
    }
}
