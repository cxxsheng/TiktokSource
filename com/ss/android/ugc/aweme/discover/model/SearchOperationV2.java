package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchOperationV2 {

    @SerializedName("banner_info")
    public BannerInfo bannerInfo;

    @SerializedName("doc_id")
    public String docId;

    @SerializedName("nav_info")
    public NavInfo navInfo;

    @SerializedName("stats_title")
    public List<String> statTitles;

    @SerializedName("stats_info")
    public List<Stat> stats;

    @SerializedName("tag_info")
    public List<Tag> tags;

    @SerializedName("update_time")
    public String updateTime;

    @SerializedName("stats_view_more")
    public ViewMoreStat viewMore;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchOperationV2)) {
            return false;
        }
        SearchOperationV2 searchOperationV2 = (SearchOperationV2) obj;
        return Intrinsics.areEqual(this.bannerInfo, searchOperationV2.bannerInfo) && Intrinsics.areEqual(this.navInfo, searchOperationV2.navInfo) && Intrinsics.areEqual(this.tags, searchOperationV2.tags) && Intrinsics.areEqual(this.stats, searchOperationV2.stats) && Intrinsics.areEqual(this.statTitles, searchOperationV2.statTitles) && Intrinsics.areEqual(this.viewMore, searchOperationV2.viewMore) && Intrinsics.areEqual(this.updateTime, searchOperationV2.updateTime) && Intrinsics.areEqual(this.docId, searchOperationV2.docId);
    }

    public final int hashCode() {
        BannerInfo bannerInfo = this.bannerInfo;
        int iHashCode = (bannerInfo == null ? 0 : bannerInfo.hashCode()) * 31;
        NavInfo navInfo = this.navInfo;
        int iHashCode2 = (iHashCode + (navInfo == null ? 0 : navInfo.hashCode())) * 31;
        List<Tag> list = this.tags;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Stat> list2 = this.stats;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.statTitles;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        ViewMoreStat viewMoreStat = this.viewMore;
        int iHashCode6 = (iHashCode5 + (viewMoreStat == null ? 0 : viewMoreStat.hashCode())) * 31;
        String str = this.updateTime;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.docId;
        return iHashCode7 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchOperationV2(bannerInfo=");
        sb.append(this.bannerInfo);
        sb.append(", navInfo=");
        sb.append(this.navInfo);
        sb.append(", tags=");
        sb.append(this.tags);
        sb.append(", stats=");
        sb.append(this.stats);
        sb.append(", statTitles=");
        sb.append(this.statTitles);
        sb.append(", viewMore=");
        sb.append(this.viewMore);
        sb.append(", updateTime=");
        sb.append(this.updateTime);
        sb.append(", docId=");
        sb.append(this.docId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public SearchOperationV2() {
        this(null, null, new ArrayList(), null, null, null, null, null);
    }

    public SearchOperationV2(BannerInfo bannerInfo, NavInfo navInfo, List<Tag> list, List<Stat> list2, List<String> list3, ViewMoreStat viewMoreStat, String str, String str2) {
        this.bannerInfo = bannerInfo;
        this.navInfo = navInfo;
        this.tags = list;
        this.stats = list2;
        this.statTitles = list3;
        this.viewMore = viewMoreStat;
        this.updateTime = str;
        this.docId = str2;
    }
}
