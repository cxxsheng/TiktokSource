package com.ss.android.ugc.aweme.poi.model.feed;

import X.C16D0;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiRankFeedResStruct implements Serializable {
    public static final int RANK_TYPE_DATA = 0;

    @SerializedName("detail_rank")
    public final String detailRank;

    @SerializedName("ip_name")
    public final String ipName;

    @SerializedName("ip_theme")
    public final String ipTheme;

    @SerializedName("rank_bar_icon_height")
    public final int rankBarIconHeight;

    @SerializedName("rank_bar_icon_url")
    public final UrlModel rankBarIconUrl;

    @SerializedName("rank_bar_icon_width")
    public final int rankBarIconWidth;

    @SerializedName("rank_config")
    public final RankConfig rankConfig;

    @SerializedName("rank_float_icon_height")
    public final int rankFloatIconHeight;

    @SerializedName("rank_float_icon_url")
    public final UrlModel rankFloatIconUrl;

    @SerializedName("rank_float_icon_width")
    public final int rankFloatIconWidth;

    @SerializedName("rank_genre")
    public final String rankGenre;

    @SerializedName("rank_poi_district")
    public final String rankPoiDistrict;

    @SerializedName("rank_tab")
    public final String rankTab;

    @SerializedName("rank_title")
    public final String rankTitle;

    @SerializedName("rank_type")
    public final int rankType;

    @SerializedName("rank_url_bottom")
    public final String rankUrlBottom;

    @SerializedName("rank_url_top")
    public final String rankUrlTop;

    @SerializedName("rank_pois")
    public final List<PoiRankFeedPoiStruct> rank_pois;
    public static final C16D0 Companion = new C16D0();
    public static final int RANK_TYPE_IP_SCENE = 1;
    public static final int RANK_TYPE_IP_BRAND = 2;

    public final PoiRankFeedResStruct copy(List<PoiRankFeedPoiStruct> list, String str, UrlModel urlModel, UrlModel urlModel2, String str2, String str3, String str4, String str5, String str6, RankConfig rankConfig, int i, String str7, String str8, int i2, int i3, int i4, int i5, String str9) {
        return new PoiRankFeedResStruct(list, str, urlModel, urlModel2, str2, str3, str4, str5, str6, rankConfig, i, str7, str8, i2, i3, i4, i5, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiRankFeedResStruct)) {
            return false;
        }
        PoiRankFeedResStruct poiRankFeedResStruct = (PoiRankFeedResStruct) obj;
        return Intrinsics.areEqual(this.rank_pois, poiRankFeedResStruct.rank_pois) && Intrinsics.areEqual(this.rankTitle, poiRankFeedResStruct.rankTitle) && Intrinsics.areEqual(this.rankBarIconUrl, poiRankFeedResStruct.rankBarIconUrl) && Intrinsics.areEqual(this.rankFloatIconUrl, poiRankFeedResStruct.rankFloatIconUrl) && Intrinsics.areEqual(this.rankGenre, poiRankFeedResStruct.rankGenre) && Intrinsics.areEqual(this.rankTab, poiRankFeedResStruct.rankTab) && Intrinsics.areEqual(this.detailRank, poiRankFeedResStruct.detailRank) && Intrinsics.areEqual(this.rankUrlTop, poiRankFeedResStruct.rankUrlTop) && Intrinsics.areEqual(this.rankUrlBottom, poiRankFeedResStruct.rankUrlBottom) && Intrinsics.areEqual(this.rankConfig, poiRankFeedResStruct.rankConfig) && this.rankType == poiRankFeedResStruct.rankType && Intrinsics.areEqual(this.ipName, poiRankFeedResStruct.ipName) && Intrinsics.areEqual(this.ipTheme, poiRankFeedResStruct.ipTheme) && this.rankFloatIconWidth == poiRankFeedResStruct.rankFloatIconWidth && this.rankFloatIconHeight == poiRankFeedResStruct.rankFloatIconHeight && this.rankBarIconWidth == poiRankFeedResStruct.rankBarIconWidth && this.rankBarIconHeight == poiRankFeedResStruct.rankBarIconHeight && Intrinsics.areEqual(this.rankPoiDistrict, poiRankFeedResStruct.rankPoiDistrict);
    }

    public int hashCode() {
        List<PoiRankFeedPoiStruct> list = this.rank_pois;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.rankTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel = this.rankBarIconUrl;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.rankFloatIconUrl;
        int iHashCode4 = (iHashCode3 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        String str2 = this.rankGenre;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rankTab;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.detailRank;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.rankUrlTop;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.rankUrlBottom;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        RankConfig rankConfig = this.rankConfig;
        int iHashCode10 = (((iHashCode9 + (rankConfig == null ? 0 : rankConfig.hashCode())) * 31) + this.rankType) * 31;
        String str7 = this.ipName;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.ipTheme;
        int iHashCode12 = (((((((((iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.rankFloatIconWidth) * 31) + this.rankFloatIconHeight) * 31) + this.rankBarIconWidth) * 31) + this.rankBarIconHeight) * 31;
        String str9 = this.rankPoiDistrict;
        return iHashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "PoiRankFeedResStruct(rank_pois=" + this.rank_pois + ", rankTitle=" + this.rankTitle + ", rankBarIconUrl=" + this.rankBarIconUrl + ", rankFloatIconUrl=" + this.rankFloatIconUrl + ", rankGenre=" + this.rankGenre + ", rankTab=" + this.rankTab + ", detailRank=" + this.detailRank + ", rankUrlTop=" + this.rankUrlTop + ", rankUrlBottom=" + this.rankUrlBottom + ", rankConfig=" + this.rankConfig + ", rankType=" + this.rankType + ", ipName=" + this.ipName + ", ipTheme=" + this.ipTheme + ", rankFloatIconWidth=" + this.rankFloatIconWidth + ", rankFloatIconHeight=" + this.rankFloatIconHeight + ", rankBarIconWidth=" + this.rankBarIconWidth + ", rankBarIconHeight=" + this.rankBarIconHeight + ", rankPoiDistrict=" + this.rankPoiDistrict + ')';
    }

    public final String getDetailRank() {
        return this.detailRank;
    }

    public final String getIpName() {
        return this.ipName;
    }

    public final String getIpTheme() {
        return this.ipTheme;
    }

    public final int getRankBarIconHeight() {
        return this.rankBarIconHeight;
    }

    public final UrlModel getRankBarIconUrl() {
        return this.rankBarIconUrl;
    }

    public final int getRankBarIconWidth() {
        return this.rankBarIconWidth;
    }

    public final RankConfig getRankConfig() {
        return this.rankConfig;
    }

    public final int getRankFloatIconHeight() {
        return this.rankFloatIconHeight;
    }

    public final UrlModel getRankFloatIconUrl() {
        return this.rankFloatIconUrl;
    }

    public final int getRankFloatIconWidth() {
        return this.rankFloatIconWidth;
    }

    public final String getRankGenre() {
        return this.rankGenre;
    }

    public final String getRankPoiDistrict() {
        return this.rankPoiDistrict;
    }

    public final String getRankTab() {
        return this.rankTab;
    }

    public final String getRankTitle() {
        return this.rankTitle;
    }

    public final int getRankType() {
        return this.rankType;
    }

    public final String getRankUrlBottom() {
        return this.rankUrlBottom;
    }

    public final String getRankUrlTop() {
        return this.rankUrlTop;
    }

    public final List<PoiRankFeedPoiStruct> getRank_pois() {
        return this.rank_pois;
    }

    public final boolean isOnlyShowTop() {
        int innerStoreListTheme;
        RankConfig rankConfig = this.rankConfig;
        if (rankConfig != null) {
            innerStoreListTheme = rankConfig.getInnerStoreListTheme();
        } else {
            RankConfig.Companion.getClass();
            innerStoreListTheme = RankConfig.INNER_STORE_LIST_THEME_DEFAULT;
        }
        RankConfig.Companion.getClass();
        if (innerStoreListTheme == RankConfig.INNER_STORE_LIST_THEME_NEW_ONLY_TOP && this.rankType == RANK_TYPE_DATA) {
            return true;
        }
        return false;
    }

    public PoiRankFeedResStruct() {
        this(null, null, null, null, null, null, null, null, null, new RankConfig(RankConfig.INNER_STORE_LIST_THEME_DEFAULT), RANK_TYPE_DATA, null, null, 101, 15, 99, 20, null);
    }

    public PoiRankFeedResStruct(List<PoiRankFeedPoiStruct> list, String str, UrlModel urlModel, UrlModel urlModel2, String str2, String str3, String str4, String str5, String str6, RankConfig rankConfig, int i, String str7, String str8, int i2, int i3, int i4, int i5, String str9) {
        this.rank_pois = list;
        this.rankTitle = str;
        this.rankBarIconUrl = urlModel;
        this.rankFloatIconUrl = urlModel2;
        this.rankGenre = str2;
        this.rankTab = str3;
        this.detailRank = str4;
        this.rankUrlTop = str5;
        this.rankUrlBottom = str6;
        this.rankConfig = rankConfig;
        this.rankType = i;
        this.ipName = str7;
        this.ipTheme = str8;
        this.rankFloatIconWidth = i2;
        this.rankFloatIconHeight = i3;
        this.rankBarIconWidth = i4;
        this.rankBarIconHeight = i5;
        this.rankPoiDistrict = str9;
    }
}
