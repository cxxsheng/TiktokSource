package com.ss.android.ugc.aweme.lvideo;

import X.AnonymousClass0946;
import X.C2384121IEl;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import java.util.List;

/* loaded from: classes14.dex */
public final class MetaInfo2 extends BaseResponse {

    @SerializedName("album_info")
    public C2384121IEl albumInfo;

    @SerializedName("episode_list_info")
    public EpisodeInfoList episodeInfoList;

    @SerializedName("episode_page_type")
    public int episodePageType;

    @SerializedName("lbmember_info")
    public AnonymousClass0946 lbmemberInfo;

    @SerializedName("album_list_series")
    public List<EpisodeInfoStructNew> seriesList;

    public final C2384121IEl getAlbumInfo() {
        return this.albumInfo;
    }

    public final EpisodeInfoList getEpisodeInfoList() {
        return this.episodeInfoList;
    }

    public final int getEpisodePageType() {
        return this.episodePageType;
    }

    public final AnonymousClass0946 getLbmemberInfo() {
        return this.lbmemberInfo;
    }

    public final List<EpisodeInfoStructNew> getSeriesList() {
        return this.seriesList;
    }

    public final void setAlbumInfo(C2384121IEl c2384121IEl) {
        this.albumInfo = c2384121IEl;
    }

    public final void setEpisodeInfoList(EpisodeInfoList episodeInfoList) {
        this.episodeInfoList = episodeInfoList;
    }

    public final void setEpisodePageType(int i) {
        this.episodePageType = i;
    }

    public final void setLbmemberInfo(AnonymousClass0946 anonymousClass0946) {
        this.lbmemberInfo = anonymousClass0946;
    }

    public final void setSeriesList(List<EpisodeInfoStructNew> list) {
        this.seriesList = list;
    }
}
