package com.ss.android.ugc.aweme.music.new_model;

import X.C2259071DNm;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ChartItem {

    @SerializedName("background_color")
    public Long chartBgColor;

    @SerializedName("head_cover")
    public UrlModel chartHeadCover;

    @SerializedName("music_collection")
    public C2259071DNm chartInfo;

    @SerializedName("music_list")
    public List<? extends Music> chartMusicList;

    @SerializedName("rank_number_color")
    public Long chartRankingColor;

    public final ChartItem copy(C2259071DNm c2259071DNm, List<? extends Music> list, Long l, Long l2, UrlModel urlModel) {
        return new ChartItem(c2259071DNm, list, l, l2, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartItem)) {
            return false;
        }
        ChartItem chartItem = (ChartItem) obj;
        return Intrinsics.areEqual(this.chartInfo, chartItem.chartInfo) && Intrinsics.areEqual(this.chartMusicList, chartItem.chartMusicList) && Intrinsics.areEqual(this.chartBgColor, chartItem.chartBgColor) && Intrinsics.areEqual(this.chartRankingColor, chartItem.chartRankingColor) && Intrinsics.areEqual(this.chartHeadCover, chartItem.chartHeadCover);
    }

    public int hashCode() {
        C2259071DNm c2259071DNm = this.chartInfo;
        int iHashCode = (c2259071DNm == null ? 0 : c2259071DNm.hashCode()) * 31;
        List<? extends Music> list = this.chartMusicList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.chartBgColor;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.chartRankingColor;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        UrlModel urlModel = this.chartHeadCover;
        return iHashCode4 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChartItem(chartInfo=");
        sb.append(this.chartInfo);
        sb.append(", chartMusicList=");
        sb.append(this.chartMusicList);
        sb.append(", chartBgColor=");
        sb.append(this.chartBgColor);
        sb.append(", chartRankingColor=");
        sb.append(this.chartRankingColor);
        sb.append(", chartHeadCover=");
        sb.append(this.chartHeadCover);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getChartBgColor() {
        return this.chartBgColor;
    }

    public final UrlModel getChartHeadCover() {
        return this.chartHeadCover;
    }

    public final C2259071DNm getChartInfo() {
        return this.chartInfo;
    }

    public final List<Music> getChartMusicList() {
        return this.chartMusicList;
    }

    public final Long getChartRankingColor() {
        return this.chartRankingColor;
    }

    public ChartItem() {
        this(null, null, null, null, null);
    }

    public final void setChartBgColor(Long l) {
        this.chartBgColor = l;
    }

    public final void setChartHeadCover(UrlModel urlModel) {
        this.chartHeadCover = urlModel;
    }

    public final void setChartInfo(C2259071DNm c2259071DNm) {
        this.chartInfo = c2259071DNm;
    }

    public final void setChartMusicList(List<? extends Music> list) {
        this.chartMusicList = list;
    }

    public final void setChartRankingColor(Long l) {
        this.chartRankingColor = l;
    }

    public ChartItem(C2259071DNm c2259071DNm, List<? extends Music> list, Long l, Long l2, UrlModel urlModel) {
        this.chartInfo = c2259071DNm;
        this.chartMusicList = list;
        this.chartBgColor = l;
        this.chartRankingColor = l2;
        this.chartHeadCover = urlModel;
    }
}
