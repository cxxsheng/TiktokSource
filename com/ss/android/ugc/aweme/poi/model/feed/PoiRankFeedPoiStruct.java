package com.ss.android.ugc.aweme.poi.model.feed;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PoiServiceButtonStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeAwemeListDouItemStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiRankFeedPoiStruct implements Serializable {
    public Aweme aweme;

    @SerializedName("highlight_video_reviews")
    public List<HighlightVideoReviewStruct> highlightVideoReviews;

    @SerializedName("item_ids")
    public final List<String> itemIds;

    @SerializedName("other_ranked_brand_poi_struct")
    public List<? extends PoiStruct> otherRankedBrandPoi;

    @SerializedName("poi_info")
    public final SimplePoiInfoStruct poiInfo;

    @SerializedName("poi_service_button")
    public final PoiServiceButtonStruct poiServiceButton;

    @SerializedName("poi_struct")
    public PoiStruct poiStruct;

    @SerializedName("rank_style")
    public PoiRankFeedStyle rankFeedStyle;

    @SerializedName("rank_index")
    public final String rankIndex;

    @SerializedName("rank_item_card")
    public PoiTradeAwemeListDouItemStruct rankItemCard;

    @SerializedName("rank_short_desc")
    public final String rankShortDesc;

    @SerializedName("rank_url")
    public final String rankUrl;

    @SerializedName("rate_count")
    public final Integer rateCount;

    @SerializedName("rate_count_string")
    public final String rateCountString;

    @SerializedName("recommend_reason")
    public String recommendReason;

    @SerializedName("selected_item_id")
    public final String selectedItemId;

    @SerializedName("spu_info")
    public PoiSpuStruct spuInfo;

    public final PoiRankFeedPoiStruct copy(SimplePoiInfoStruct simplePoiInfoStruct, PoiServiceButtonStruct poiServiceButtonStruct, String str, String str2, List<String> list, String str3, PoiRankFeedStyle poiRankFeedStyle, Integer num, String str4, PoiStruct poiStruct, List<? extends PoiStruct> list2, List<HighlightVideoReviewStruct> list3, PoiSpuStruct poiSpuStruct, String str5, PoiTradeAwemeListDouItemStruct poiTradeAwemeListDouItemStruct, String str6) {
        return new PoiRankFeedPoiStruct(simplePoiInfoStruct, poiServiceButtonStruct, str, str2, list, str3, poiRankFeedStyle, num, str4, poiStruct, list2, list3, poiSpuStruct, str5, poiTradeAwemeListDouItemStruct, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiRankFeedPoiStruct)) {
            return false;
        }
        PoiRankFeedPoiStruct poiRankFeedPoiStruct = (PoiRankFeedPoiStruct) obj;
        return Intrinsics.areEqual(this.poiInfo, poiRankFeedPoiStruct.poiInfo) && Intrinsics.areEqual(this.poiServiceButton, poiRankFeedPoiStruct.poiServiceButton) && Intrinsics.areEqual(this.rankUrl, poiRankFeedPoiStruct.rankUrl) && Intrinsics.areEqual(this.rankIndex, poiRankFeedPoiStruct.rankIndex) && Intrinsics.areEqual(this.itemIds, poiRankFeedPoiStruct.itemIds) && Intrinsics.areEqual(this.rankShortDesc, poiRankFeedPoiStruct.rankShortDesc) && Intrinsics.areEqual(this.rankFeedStyle, poiRankFeedPoiStruct.rankFeedStyle) && Intrinsics.areEqual(this.rateCount, poiRankFeedPoiStruct.rateCount) && Intrinsics.areEqual(this.rateCountString, poiRankFeedPoiStruct.rateCountString) && Intrinsics.areEqual(this.poiStruct, poiRankFeedPoiStruct.poiStruct) && Intrinsics.areEqual(this.otherRankedBrandPoi, poiRankFeedPoiStruct.otherRankedBrandPoi) && Intrinsics.areEqual(this.highlightVideoReviews, poiRankFeedPoiStruct.highlightVideoReviews) && Intrinsics.areEqual(this.spuInfo, poiRankFeedPoiStruct.spuInfo) && Intrinsics.areEqual(this.selectedItemId, poiRankFeedPoiStruct.selectedItemId) && Intrinsics.areEqual(this.rankItemCard, poiRankFeedPoiStruct.rankItemCard) && Intrinsics.areEqual(this.recommendReason, poiRankFeedPoiStruct.recommendReason);
    }

    public int hashCode() {
        SimplePoiInfoStruct simplePoiInfoStruct = this.poiInfo;
        int iHashCode = (simplePoiInfoStruct == null ? 0 : simplePoiInfoStruct.hashCode()) * 31;
        PoiServiceButtonStruct poiServiceButtonStruct = this.poiServiceButton;
        int iHashCode2 = (iHashCode + (poiServiceButtonStruct == null ? 0 : poiServiceButtonStruct.hashCode())) * 31;
        String str = this.rankUrl;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.rankIndex;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.itemIds;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.rankShortDesc;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PoiRankFeedStyle poiRankFeedStyle = this.rankFeedStyle;
        int iHashCode7 = (iHashCode6 + (poiRankFeedStyle == null ? 0 : poiRankFeedStyle.hashCode())) * 31;
        Integer num = this.rateCount;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.rateCountString;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        PoiStruct poiStruct = this.poiStruct;
        int iHashCode10 = (iHashCode9 + (poiStruct == null ? 0 : poiStruct.hashCode())) * 31;
        List<? extends PoiStruct> list2 = this.otherRankedBrandPoi;
        int iHashCode11 = (iHashCode10 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<HighlightVideoReviewStruct> list3 = this.highlightVideoReviews;
        int iHashCode12 = (iHashCode11 + (list3 == null ? 0 : list3.hashCode())) * 31;
        PoiSpuStruct poiSpuStruct = this.spuInfo;
        int iHashCode13 = (iHashCode12 + (poiSpuStruct == null ? 0 : poiSpuStruct.hashCode())) * 31;
        String str5 = this.selectedItemId;
        int iHashCode14 = (iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
        PoiTradeAwemeListDouItemStruct poiTradeAwemeListDouItemStruct = this.rankItemCard;
        int iHashCode15 = (iHashCode14 + (poiTradeAwemeListDouItemStruct == null ? 0 : poiTradeAwemeListDouItemStruct.hashCode())) * 31;
        String str6 = this.recommendReason;
        return iHashCode15 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "PoiRankFeedPoiStruct(poiInfo=" + this.poiInfo + ", poiServiceButton=" + this.poiServiceButton + ", rankUrl=" + this.rankUrl + ", rankIndex=" + this.rankIndex + ", itemIds=" + this.itemIds + ", rankShortDesc=" + this.rankShortDesc + ", rankFeedStyle=" + this.rankFeedStyle + ", rateCount=" + this.rateCount + ", rateCountString=" + this.rateCountString + ", poiStruct=" + this.poiStruct + ", otherRankedBrandPoi=" + this.otherRankedBrandPoi + ", highlightVideoReviews=" + this.highlightVideoReviews + ", spuInfo=" + this.spuInfo + ", selectedItemId=" + this.selectedItemId + ", rankItemCard=" + this.rankItemCard + ", recommendReason=" + this.recommendReason + ')';
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final List<HighlightVideoReviewStruct> getHighlightVideoReviews() {
        return this.highlightVideoReviews;
    }

    public final List<String> getItemIds() {
        return this.itemIds;
    }

    public final List<PoiStruct> getOtherRankedBrandPoi() {
        return this.otherRankedBrandPoi;
    }

    public final SimplePoiInfoStruct getPoiInfo() {
        return this.poiInfo;
    }

    public final PoiServiceButtonStruct getPoiServiceButton() {
        return this.poiServiceButton;
    }

    public final PoiStruct getPoiStruct() {
        return this.poiStruct;
    }

    public final PoiRankFeedStyle getRankFeedStyle() {
        return this.rankFeedStyle;
    }

    public final String getRankIndex() {
        return this.rankIndex;
    }

    public final PoiTradeAwemeListDouItemStruct getRankItemCard() {
        return this.rankItemCard;
    }

    public final String getRankShortDesc() {
        return this.rankShortDesc;
    }

    public final String getRankUrl() {
        return this.rankUrl;
    }

    public final Integer getRateCount() {
        return this.rateCount;
    }

    public final String getRateCountString() {
        return this.rateCountString;
    }

    public final String getRecommendReason() {
        return this.recommendReason;
    }

    public final String getSelectedItemId() {
        return this.selectedItemId;
    }

    public final PoiSpuStruct getSpuInfo() {
        return this.spuInfo;
    }

    public PoiRankFeedPoiStruct() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setHighlightVideoReviews(List<HighlightVideoReviewStruct> list) {
        this.highlightVideoReviews = list;
    }

    public final void setOtherRankedBrandPoi(List<? extends PoiStruct> list) {
        this.otherRankedBrandPoi = list;
    }

    public final void setPoiStruct(PoiStruct poiStruct) {
        this.poiStruct = poiStruct;
    }

    public final void setRankFeedStyle(PoiRankFeedStyle poiRankFeedStyle) {
        this.rankFeedStyle = poiRankFeedStyle;
    }

    public final void setRankItemCard(PoiTradeAwemeListDouItemStruct poiTradeAwemeListDouItemStruct) {
        this.rankItemCard = poiTradeAwemeListDouItemStruct;
    }

    public final void setRecommendReason(String str) {
        this.recommendReason = str;
    }

    public final void setSpuInfo(PoiSpuStruct poiSpuStruct) {
        this.spuInfo = poiSpuStruct;
    }

    public PoiRankFeedPoiStruct(SimplePoiInfoStruct simplePoiInfoStruct, PoiServiceButtonStruct poiServiceButtonStruct, String str, String str2, List<String> list, String str3, PoiRankFeedStyle poiRankFeedStyle, Integer num, String str4, PoiStruct poiStruct, List<? extends PoiStruct> list2, List<HighlightVideoReviewStruct> list3, PoiSpuStruct poiSpuStruct, String str5, PoiTradeAwemeListDouItemStruct poiTradeAwemeListDouItemStruct, String str6) {
        this.poiInfo = simplePoiInfoStruct;
        this.poiServiceButton = poiServiceButtonStruct;
        this.rankUrl = str;
        this.rankIndex = str2;
        this.itemIds = list;
        this.rankShortDesc = str3;
        this.rankFeedStyle = poiRankFeedStyle;
        this.rateCount = num;
        this.rateCountString = str4;
        this.poiStruct = poiStruct;
        this.otherRankedBrandPoi = list2;
        this.highlightVideoReviews = list3;
        this.spuInfo = poiSpuStruct;
        this.selectedItemId = str5;
        this.rankItemCard = poiTradeAwemeListDouItemStruct;
        this.recommendReason = str6;
    }
}
