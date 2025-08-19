package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.commodity.api.AladdinStruct;
import com.ss.android.ugc.aweme.discover.commodity.api.KiwiStruct;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class OuterCardLayer implements Serializable {

    @SerializedName("aladdin_info")
    public AladdinStruct aladdinInfo;

    @SerializedName("banner_data")
    public BannerData bannerData;

    @SerializedName("box_detection")
    public List<String> boxDetection;

    @SerializedName("sections")
    public List<FeedSection> feedSections;

    @SerializedName("kiwi_info")
    public KiwiStruct kiwiInfo;

    @SerializedName("tab_info")
    public List<ResultSectionConfig> tabInfo;

    @SerializedName("multi_image_query_list")
    public List<VideoQueryData> videoQueryData;

    public final AladdinStruct getAladdinInfo() {
        return this.aladdinInfo;
    }

    public final BannerData getBannerData() {
        return this.bannerData;
    }

    public final List<String> getBoxDetection() {
        return this.boxDetection;
    }

    public final List<FeedSection> getFeedSections() {
        return this.feedSections;
    }

    public final KiwiStruct getKiwiInfo() {
        return this.kiwiInfo;
    }

    public final List<ResultSectionConfig> getTabInfo() {
        return this.tabInfo;
    }

    public final List<VideoQueryData> getVideoQueryData() {
        return this.videoQueryData;
    }

    public final void setAladdinInfo(AladdinStruct aladdinStruct) {
        this.aladdinInfo = aladdinStruct;
    }

    public final void setBannerData(BannerData bannerData) {
        this.bannerData = bannerData;
    }

    public final void setBoxDetection(List<String> list) {
        this.boxDetection = list;
    }

    public final void setFeedSections(List<FeedSection> list) {
        this.feedSections = list;
    }

    public final void setKiwiInfo(KiwiStruct kiwiStruct) {
        this.kiwiInfo = kiwiStruct;
    }

    public final void setTabInfo(List<ResultSectionConfig> list) {
        this.tabInfo = list;
    }

    public final void setVideoQueryData(List<VideoQueryData> list) {
        this.videoQueryData = list;
    }
}
