package com.ss.android.ugc.aweme.discover.model;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class DiscoverItemData implements Serializable {
    public static final Companion Companion = new Companion();
    public static final long serialVersionUID = 42;
    public List<? extends Banner> bannerList;
    public CategoryOrAd categoryOrAd;
    public HotSearchListResponse hotSearchResponse;
    public List<? extends HotVideoItem> hotSearchVideos;
    public RankingListCover rankingListCover;
    public int type;

    public static final class Companion implements Serializable {
    }

    public final List<Banner> getBannerList() {
        return this.bannerList;
    }

    public final CategoryOrAd getCategoryOrAd() {
        return this.categoryOrAd;
    }

    public final HotSearchListResponse getHotSearchResponse() {
        return this.hotSearchResponse;
    }

    public final List<HotVideoItem> getHotSearchVideos() {
        return this.hotSearchVideos;
    }

    public final RankingListCover getRankingListCover() {
        return this.rankingListCover;
    }

    public final int getType() {
        return this.type;
    }

    public final void setBannerList(List<? extends Banner> list) {
        this.bannerList = list;
    }

    public final void setCategoryOrAd(CategoryOrAd categoryOrAd) {
        this.categoryOrAd = categoryOrAd;
    }

    public final void setHotSearchResponse(HotSearchListResponse hotSearchListResponse) {
        this.hotSearchResponse = hotSearchListResponse;
    }

    public final void setHotSearchVideos(List<? extends HotVideoItem> list) {
        this.hotSearchVideos = list;
    }

    public final void setRankingListCover(RankingListCover rankingListCover) {
        this.rankingListCover = rankingListCover;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public DiscoverItemData(int i) {
        this.type = i;
    }
}
