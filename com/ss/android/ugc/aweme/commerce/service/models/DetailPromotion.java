package com.ss.android.ugc.aweme.commerce.service.models;

import X.C341050DIm;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes18.dex */
public final class DetailPromotion extends BaseDetailPromotion {

    @SerializedName("activity")
    public PromotionActivity activity;

    @SerializedName("anchor_content")
    public String anchorContent;

    @SerializedName("consumer_comment")
    public List<String> consumerComment;

    @SerializedName("apply_coupon_button")
    public CommerceButton couponBuyBtn;

    @SerializedName("inflow_recommend_type")
    public Integer inflowRecommendType;

    @SerializedName("module_control")
    public C341050DIm moduleControl;

    @SerializedName("platform_text_activity")
    public UrlModel platformTextActivity;

    @SerializedName("price_tag")
    public String priceTag;

    @SerializedName("rank")
    public int rank;

    @SerializedName("show_internal_flow")
    public Boolean showInternalFlow;

    @SerializedName("third_platform")
    public ThirdCoupon thirdCoupon;

    @SerializedName("track_param")
    public String trackParam;

    @SerializedName("origin_media_id")
    public String originMediaId = "";

    @SerializedName("origin_user_id")
    public String originUserId = "";

    @SerializedName("sec_origin_user_id")
    public String secOriginUserId = "";

    @SerializedName("rank_url")
    public String rankUrl = "";

    @SerializedName("rank_text")
    public String rankText = "";

    @SerializedName("marketing_floors")
    public List<PromotionMarketFloor> marketFloors = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("has_gyl")
    public Boolean hasGuessULike = Boolean.TRUE;

    public final PromotionActivity getActivity() {
        return this.activity;
    }

    public final String getAnchorContent() {
        return this.anchorContent;
    }

    public final List<String> getConsumerComment() {
        return this.consumerComment;
    }

    public final CommerceButton getCouponBuyBtn() {
        return this.couponBuyBtn;
    }

    public final Boolean getHasGuessULike() {
        return this.hasGuessULike;
    }

    public final Integer getInflowRecommendType() {
        return this.inflowRecommendType;
    }

    public final List<PromotionMarketFloor> getMarketFloors() {
        return this.marketFloors;
    }

    public final C341050DIm getModuleControl() {
        return this.moduleControl;
    }

    public final String getOriginMediaId() {
        return this.originMediaId;
    }

    public final String getOriginUserId() {
        return this.originUserId;
    }

    public final UrlModel getPlatformTextActivity() {
        return this.platformTextActivity;
    }

    public final String getPriceTag() {
        return this.priceTag;
    }

    public final int getRank() {
        return this.rank;
    }

    public final String getRankText() {
        return this.rankText;
    }

    public final String getRankUrl() {
        return this.rankUrl;
    }

    public final String getSecOriginUserId() {
        return this.secOriginUserId;
    }

    public final Boolean getShowInternalFlow() {
        return this.showInternalFlow;
    }

    public final ThirdCoupon getThirdCoupon() {
        return this.thirdCoupon;
    }

    public final String getTrackParam() {
        return this.trackParam;
    }

    public final void setActivity(PromotionActivity promotionActivity) {
        this.activity = promotionActivity;
    }

    public final void setAnchorContent(String str) {
        this.anchorContent = str;
    }

    public final void setConsumerComment(List<String> list) {
        this.consumerComment = list;
    }

    public final void setCouponBuyBtn(CommerceButton commerceButton) {
        this.couponBuyBtn = commerceButton;
    }

    public final void setHasGuessULike(Boolean bool) {
        this.hasGuessULike = bool;
    }

    public final void setInflowRecommendType(Integer num) {
        this.inflowRecommendType = num;
    }

    public final void setMarketFloors(List<PromotionMarketFloor> list) {
        this.marketFloors = list;
    }

    public final void setModuleControl(C341050DIm c341050DIm) {
        this.moduleControl = c341050DIm;
    }

    public final void setOriginMediaId(String str) {
        this.originMediaId = str;
    }

    public final void setOriginUserId(String str) {
        this.originUserId = str;
    }

    public final void setPlatformTextActivity(UrlModel urlModel) {
        this.platformTextActivity = urlModel;
    }

    public final void setPriceTag(String str) {
        this.priceTag = str;
    }

    public final void setRank(int i) {
        this.rank = i;
    }

    public final void setRankText(String str) {
        this.rankText = str;
    }

    public final void setRankUrl(String str) {
        this.rankUrl = str;
    }

    public final void setSecOriginUserId(String str) {
        this.secOriginUserId = str;
    }

    public final void setShowInternalFlow(Boolean bool) {
        this.showInternalFlow = bool;
    }

    public final void setThirdCoupon(ThirdCoupon thirdCoupon) {
        this.thirdCoupon = thirdCoupon;
    }

    public final void setTrackParam(String str) {
        this.trackParam = str;
    }
}
