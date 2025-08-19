package com.ss.android.ugc.aweme.discover.model.suggest;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PopularRecommendRequestData {
    public final String adId;
    public final Integer adStyleType;
    public final String alaSrc;
    public final String businessId;
    public final String cardId;
    public final String categoryName;
    public final String columnType;
    public final Integer docType;
    public final String fromGroupId;
    public final String fusionCardId;
    public final boolean isAd;
    public final boolean isFusionCard;
    public final boolean isLastFusionCard;
    public final String pd;
    public final Map<String, String> penetrateParams;
    public final int position;
    public final String query;
    public final String searchPosition;
    public final String srcTitle;
    public final String trendingSource;
    public final AwemeVideoType videoType;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopularRecommendRequestData)) {
            return false;
        }
        PopularRecommendRequestData popularRecommendRequestData = (PopularRecommendRequestData) obj;
        return this.position == popularRecommendRequestData.position && Intrinsics.areEqual(this.fromGroupId, popularRecommendRequestData.fromGroupId) && Intrinsics.areEqual(this.query, popularRecommendRequestData.query) && Intrinsics.areEqual(this.pd, popularRecommendRequestData.pd) && Intrinsics.areEqual(this.categoryName, popularRecommendRequestData.categoryName) && Intrinsics.areEqual(this.businessId, popularRecommendRequestData.businessId) && Intrinsics.areEqual(this.adId, popularRecommendRequestData.adId) && Intrinsics.areEqual(this.srcTitle, popularRecommendRequestData.srcTitle) && Intrinsics.areEqual(this.penetrateParams, popularRecommendRequestData.penetrateParams) && Intrinsics.areEqual(this.trendingSource, popularRecommendRequestData.trendingSource) && Intrinsics.areEqual(this.searchPosition, popularRecommendRequestData.searchPosition) && Intrinsics.areEqual(this.columnType, popularRecommendRequestData.columnType) && Intrinsics.areEqual(this.cardId, popularRecommendRequestData.cardId) && Intrinsics.areEqual(this.docType, popularRecommendRequestData.docType) && Intrinsics.areEqual(this.alaSrc, popularRecommendRequestData.alaSrc) && Intrinsics.areEqual(this.adStyleType, popularRecommendRequestData.adStyleType) && this.videoType == popularRecommendRequestData.videoType && this.isAd == popularRecommendRequestData.isAd && Intrinsics.areEqual(this.fusionCardId, popularRecommendRequestData.fusionCardId) && this.isLastFusionCard == popularRecommendRequestData.isLastFusionCard && this.isFusionCard == popularRecommendRequestData.isFusionCard;
    }

    public final int hashCode() {
        int i = this.position * 31;
        String str = this.fromGroupId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.query;
        int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.pd.hashCode()) * 31) + this.categoryName.hashCode()) * 31) + this.businessId.hashCode()) * 31;
        String str3 = this.adId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.srcTitle;
        int iHashCode4 = (((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.penetrateParams.hashCode()) * 31) + this.trendingSource.hashCode()) * 31) + this.searchPosition.hashCode()) * 31;
        String str5 = this.columnType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.cardId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.docType;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.alaSrc;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num2 = this.adStyleType;
        int iHashCode9 = (((((iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.videoType.hashCode()) * 31) + (this.isAd ? 1231 : 1237)) * 31;
        String str8 = this.fusionCardId;
        return ((((iHashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31) + (this.isLastFusionCard ? 1231 : 1237)) * 31) + (this.isFusionCard ? 1231 : 1237);
    }

    public final String toString() {
        return "PopularRecommendRequestData(position=" + this.position + ", fromGroupId=" + this.fromGroupId + ", query=" + this.query + ", pd=" + this.pd + ", categoryName=" + this.categoryName + ", businessId=" + this.businessId + ", adId=" + this.adId + ", srcTitle=" + this.srcTitle + ", penetrateParams=" + this.penetrateParams + ", trendingSource=" + this.trendingSource + ", searchPosition=" + this.searchPosition + ", columnType=" + this.columnType + ", cardId=" + this.cardId + ", docType=" + this.docType + ", alaSrc=" + this.alaSrc + ", adStyleType=" + this.adStyleType + ", videoType=" + this.videoType + ", isAd=" + this.isAd + ", fusionCardId=" + this.fusionCardId + ", isLastFusionCard=" + this.isLastFusionCard + ", isFusionCard=" + this.isFusionCard + ')';
    }

    public final String LIZ() {
        return this.adId;
    }

    public final Integer LIZIZ() {
        return this.adStyleType;
    }

    public final String LIZJ() {
        return this.alaSrc;
    }

    public final String LIZLLL() {
        return this.businessId;
    }

    public final String LJ() {
        return this.cardId;
    }

    public final String LJFF() {
        return this.categoryName;
    }

    public final String LJI() {
        return this.columnType;
    }

    public final Integer LJII() {
        return this.docType;
    }

    public final String LJIIIIZZ() {
        return this.fromGroupId;
    }

    public final String LJIIIZ() {
        return this.fusionCardId;
    }

    public final String LJIIJ() {
        return this.pd;
    }

    public final Map<String, String> LJIIJJI() {
        return this.penetrateParams;
    }

    public final String LJIIL() {
        return this.query;
    }

    public final String LJIILIIL() {
        return this.searchPosition;
    }

    public final String LJIILJJIL() {
        return this.srcTitle;
    }

    public final String LJIILL() {
        return this.trendingSource;
    }

    public final AwemeVideoType LJIILLIIL() {
        return this.videoType;
    }

    public final boolean LJIIZILJ() {
        return this.isAd;
    }

    public final boolean LJIJ() {
        return this.isFusionCard;
    }

    public PopularRecommendRequestData(int i, String str, String str2, String pd, String categoryName, String businessId, String str3, String str4, Map<String, String> penetrateParams, String trendingSource, String searchPosition, String str5, String str6, Integer num, String str7, Integer num2, AwemeVideoType videoType, boolean z, String str8, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(pd, "pd");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(penetrateParams, "penetrateParams");
        Intrinsics.checkNotNullParameter(trendingSource, "trendingSource");
        Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        this.position = i;
        this.fromGroupId = str;
        this.query = str2;
        this.pd = pd;
        this.categoryName = categoryName;
        this.businessId = businessId;
        this.adId = str3;
        this.srcTitle = str4;
        this.penetrateParams = penetrateParams;
        this.trendingSource = trendingSource;
        this.searchPosition = searchPosition;
        this.columnType = str5;
        this.cardId = str6;
        this.docType = num;
        this.alaSrc = str7;
        this.adStyleType = num2;
        this.videoType = videoType;
        this.isAd = z;
        this.fusionCardId = str8;
        this.isLastFusionCard = z2;
        this.isFusionCard = z3;
    }
}
