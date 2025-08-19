package com.ss.android.ugc.aweme.lvideo;

import X.C09IZ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.LVideoBriefStruct;

/* loaded from: classes45.dex */
public final class EntItemStruct {

    @SerializedName("aweme_info")
    public Aweme aweme;

    @SerializedName("base_info")
    public EntItemBaseInfo baseInfo;

    @SerializedName("history_info")
    public EntHistoryInfo historyInfo;

    @SerializedName("is_auto_play")
    public Boolean isAutoPlay;

    @SerializedName("item_type")
    public Integer itemType;

    @SerializedName("lvideo_info")
    public LVideoBriefStruct lVideoBriefStruct;

    @SerializedName("series_info")
    public C09IZ seriesStruct;

    @SerializedName("webcast_info")
    public EntWebcastInfo webcastSpInfo;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final EntItemBaseInfo getBaseInfo() {
        return this.baseInfo;
    }

    public final EntHistoryInfo getHistoryInfo() {
        return this.historyInfo;
    }

    public final Integer getItemType() {
        return this.itemType;
    }

    public final LVideoBriefStruct getLVideoBriefStruct() {
        return this.lVideoBriefStruct;
    }

    public final C09IZ getSeriesStruct() {
        return this.seriesStruct;
    }

    public final EntWebcastInfo getWebcastSpInfo() {
        return this.webcastSpInfo;
    }

    public final Boolean isAutoPlay() {
        return this.isAutoPlay;
    }

    public final void setAutoPlay(Boolean bool) {
        this.isAutoPlay = bool;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setBaseInfo(EntItemBaseInfo entItemBaseInfo) {
        this.baseInfo = entItemBaseInfo;
    }

    public final void setHistoryInfo(EntHistoryInfo entHistoryInfo) {
        this.historyInfo = entHistoryInfo;
    }

    public final void setItemType(Integer num) {
        this.itemType = num;
    }

    public final void setLVideoBriefStruct(LVideoBriefStruct lVideoBriefStruct) {
        this.lVideoBriefStruct = lVideoBriefStruct;
    }

    public final void setSeriesStruct(C09IZ c09iz) {
        this.seriesStruct = c09iz;
    }

    public final void setWebcastSpInfo(EntWebcastInfo entWebcastInfo) {
        this.webcastSpInfo = entWebcastInfo;
    }
}
