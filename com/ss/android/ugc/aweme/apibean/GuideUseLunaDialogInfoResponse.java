package com.ss.android.ugc.aweme.apibean;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes42.dex */
public final class GuideUseLunaDialogInfoResponse extends BaseResponse {

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public List<GuideUseLunaDialogComment> comments;
    public Integer includes;
    public String lunaSongId;

    @SerializedName("lyric_info")
    public LyricInfo lyricInfo;
    public String mediaType;

    @SerializedName("single_song_info")
    public SingleSongInfo singleSongInfo;

    @SerializedName("song_infos")
    public List<SongInfo> songInfos;

    @SerializedName("song_strategy")
    public int songStrategy;

    @SerializedName("user_relation")
    public GuideUseLunaDialogUserRelation userRelationInfo;

    public final List<GuideUseLunaDialogComment> getComments() {
        return this.comments;
    }

    public final Integer getIncludes() {
        return this.includes;
    }

    public final String getLunaSongId() {
        return this.lunaSongId;
    }

    public final LyricInfo getLyricInfo() {
        return this.lyricInfo;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    public final SingleSongInfo getSingleSongInfo() {
        return this.singleSongInfo;
    }

    public final List<SongInfo> getSongInfos() {
        return this.songInfos;
    }

    public final int getSongStrategy() {
        return this.songStrategy;
    }

    public final GuideUseLunaDialogUserRelation getUserRelationInfo() {
        return this.userRelationInfo;
    }

    public final void setComments(List<GuideUseLunaDialogComment> list) {
        this.comments = list;
    }

    public final void setIncludes(Integer num) {
        this.includes = num;
    }

    public final void setLunaSongId(String str) {
        this.lunaSongId = str;
    }

    public final void setLyricInfo(LyricInfo lyricInfo) {
        this.lyricInfo = lyricInfo;
    }

    public final void setMediaType(String str) {
        this.mediaType = str;
    }

    public final void setSingleSongInfo(SingleSongInfo singleSongInfo) {
        this.singleSongInfo = singleSongInfo;
    }

    public final void setSongInfos(List<SongInfo> list) {
        this.songInfos = list;
    }

    public final void setSongStrategy(int i) {
        this.songStrategy = i;
    }

    public final void setUserRelationInfo(GuideUseLunaDialogUserRelation guideUseLunaDialogUserRelation) {
        this.userRelationInfo = guideUseLunaDialogUserRelation;
    }
}
