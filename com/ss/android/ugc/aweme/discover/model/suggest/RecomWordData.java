package com.ss.android.ugc.aweme.discover.model.suggest;

import X.C886340Yj7;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class RecomWordData {
    public final Integer adStyleType;
    public final String alaSrc;
    public final String cardId;
    public final int columnNum;
    public int displayingIndex;
    public final Integer docType;
    public final String gid;
    public final Boolean isAd;
    public boolean performDelete;
    public final PopularRecommendData popularRecommendData;
    public final String query;
    public final String realLogId;
    public C886340Yj7<TypeWords> result;
    public final String searchPosition;
    public final TrendingSource trendingSource;
    public final AwemeVideoType videoType;
    public final String videoTypeStr;

    public RecomWordData() {
        this(0, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, 131071);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecomWordData)) {
            return false;
        }
        RecomWordData recomWordData = (RecomWordData) obj;
        return this.displayingIndex == recomWordData.displayingIndex && Intrinsics.areEqual(this.gid, recomWordData.gid) && Intrinsics.areEqual(this.query, recomWordData.query) && this.trendingSource == recomWordData.trendingSource && Intrinsics.areEqual(this.result, recomWordData.result) && this.videoType == recomWordData.videoType && this.columnNum == recomWordData.columnNum && Intrinsics.areEqual(this.videoTypeStr, recomWordData.videoTypeStr) && Intrinsics.areEqual(this.searchPosition, recomWordData.searchPosition) && Intrinsics.areEqual(this.docType, recomWordData.docType) && Intrinsics.areEqual(this.alaSrc, recomWordData.alaSrc) && Intrinsics.areEqual(this.adStyleType, recomWordData.adStyleType) && Intrinsics.areEqual(this.isAd, recomWordData.isAd) && this.performDelete == recomWordData.performDelete && Intrinsics.areEqual(this.cardId, recomWordData.cardId) && Intrinsics.areEqual(this.realLogId, recomWordData.realLogId) && Intrinsics.areEqual(this.popularRecommendData, recomWordData.popularRecommendData);
    }

    public final int hashCode() {
        int i = this.displayingIndex * 31;
        String str = this.gid;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.query;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.trendingSource.hashCode()) * 31;
        C886340Yj7<TypeWords> c886340Yj7 = this.result;
        int iHashCode3 = (iHashCode2 + (c886340Yj7 == null ? 0 : c886340Yj7.hashCode())) * 31;
        AwemeVideoType awemeVideoType = this.videoType;
        int iHashCode4 = (((iHashCode3 + (awemeVideoType == null ? 0 : awemeVideoType.hashCode())) * 31) + this.columnNum) * 31;
        String str3 = this.videoTypeStr;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.searchPosition;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.docType;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.alaSrc;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.adStyleType;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.isAd;
        int iHashCode10 = (((iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31) + (this.performDelete ? 1231 : 1237)) * 31;
        String str6 = this.cardId;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.realLogId;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        PopularRecommendData popularRecommendData = this.popularRecommendData;
        return iHashCode12 + (popularRecommendData != null ? popularRecommendData.hashCode() : 0);
    }

    public final String toString() {
        return "RecomWordData(displayingIndex=" + this.displayingIndex + ", gid=" + this.gid + ", query=" + this.query + ", trendingSource=" + this.trendingSource + ", result=" + this.result + ", videoType=" + this.videoType + ", columnNum=" + this.columnNum + ", videoTypeStr=" + this.videoTypeStr + ", searchPosition=" + this.searchPosition + ", docType=" + this.docType + ", alaSrc=" + this.alaSrc + ", adStyleType=" + this.adStyleType + ", isAd=" + this.isAd + ", performDelete=" + this.performDelete + ", cardId=" + this.cardId + ", realLogId=" + this.realLogId + ", popularRecommendData=" + this.popularRecommendData + ')';
    }

    public final String LIZ() {
        return this.cardId;
    }

    public final int LIZIZ() {
        return this.columnNum;
    }

    public final int LIZJ() {
        return this.displayingIndex;
    }

    public final String LIZLLL() {
        return this.gid;
    }

    public final String LJ() {
        return this.query;
    }

    public final String LJFF() {
        return this.realLogId;
    }

    public final C886340Yj7<TypeWords> LJI() {
        return this.result;
    }

    public final String LJII() {
        return this.searchPosition;
    }

    public final TrendingSource LJIIIIZZ() {
        return this.trendingSource;
    }

    public final AwemeVideoType LJIIIZ() {
        return this.videoType;
    }

    public final String LJIIJ() {
        return this.videoTypeStr;
    }

    public final Integer getAdStyleType() {
        return this.adStyleType;
    }

    public final String getAlaSrc() {
        return this.alaSrc;
    }

    public final Integer getDocType() {
        return this.docType;
    }

    public final boolean getPerformDelete() {
        return this.performDelete;
    }

    public final Boolean isAd() {
        return this.isAd;
    }

    public final void setDisplayingIndex(int i) {
        this.displayingIndex = i;
    }

    public final void setPerformDelete(boolean z) {
        this.performDelete = z;
    }

    public RecomWordData(int i, String str, String str2, TrendingSource trendingSource, C886340Yj7 c886340Yj7, AwemeVideoType awemeVideoType, int i2, String str3, String str4, Integer num, String str5, Integer num2, Boolean bool, String str6, String str7, PopularRecommendData popularRecommendData, int i3) {
        String str8 = str;
        C886340Yj7 c886340Yj72 = c886340Yj7;
        TrendingSource trendingSource2 = trendingSource;
        String str9 = str2;
        String str10 = str3;
        int i4 = i2;
        AwemeVideoType awemeVideoType2 = awemeVideoType;
        String str11 = str5;
        Integer num3 = num;
        String str12 = str4;
        String str13 = str6;
        Boolean bool2 = bool;
        Integer num4 = num2;
        PopularRecommendData popularRecommendData2 = popularRecommendData;
        String str14 = str7;
        int i5 = (i3 & 1) != 0 ? -1 : i;
        str8 = (i3 & 2) != 0 ? null : str8;
        str9 = (i3 & 4) != 0 ? null : str9;
        trendingSource2 = (i3 & 8) != 0 ? TrendingSource.CLICK_VIDEO_BACK : trendingSource2;
        c886340Yj72 = (i3 & 16) != 0 ? null : c886340Yj72;
        awemeVideoType2 = (i3 & 32) != 0 ? null : awemeVideoType2;
        i4 = (i3 & 64) != 0 ? 1 : i4;
        str10 = (i3 & 128) != 0 ? null : str10;
        str12 = (i3 & 256) != 0 ? null : str12;
        num3 = (i3 & 512) != 0 ? null : num3;
        str11 = (i3 & 1024) != 0 ? null : str11;
        num4 = (i3 & 2048) != 0 ? null : num4;
        bool2 = (i3 & 4096) != 0 ? Boolean.FALSE : bool2;
        str13 = (i3 & 16384) != 0 ? null : str13;
        str14 = (32768 & i3) != 0 ? null : str14;
        popularRecommendData2 = (i3 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0 ? null : popularRecommendData2;
        Intrinsics.checkNotNullParameter(trendingSource2, "trendingSource");
        this.displayingIndex = i5;
        this.gid = str8;
        this.query = str9;
        this.trendingSource = trendingSource2;
        this.result = c886340Yj72;
        this.videoType = awemeVideoType2;
        this.columnNum = i4;
        this.videoTypeStr = str10;
        this.searchPosition = str12;
        this.docType = num3;
        this.alaSrc = str11;
        this.adStyleType = num4;
        this.isAd = bool2;
        this.performDelete = false;
        this.cardId = str13;
        this.realLogId = str14;
        this.popularRecommendData = popularRecommendData2;
    }
}
