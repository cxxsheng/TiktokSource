package com.ss.android.ugc.aweme.poi.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PoiCommentGetResponse implements Serializable {

    @SerializedName("content_prompt")
    public final String contentPrompt;

    @SerializedName("coupon_desc")
    public final CouponDesc coupon_desc;

    @SerializedName("has_rate")
    public final Boolean hasRate;

    @SerializedName("poi_info")
    public final PoiStruct poiInfo;

    @SerializedName("poi_rate_card_exp_groups")
    public final List<ExpGroupPair> poiRateCardExpGroups;

    @SerializedName("rate_grade")
    public final List<PoiTagRateGradeStruct> rateGrade;

    @SerializedName("status_code")
    public final Integer statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("sub_title_label")
    public final String subTitleLabel;

    @SerializedName("sub_titles")
    public final List<String> subTitles;

    @SerializedName("top_prompt")
    public final String topPrompt;

    public final PoiCommentGetResponse copy(Integer num, String str, Boolean bool, PoiStruct poiStruct, List<? extends PoiTagRateGradeStruct> list, String str2, CouponDesc couponDesc, String str3, List<ExpGroupPair> list2, List<String> list3, String str4) {
        return new PoiCommentGetResponse(num, str, bool, poiStruct, list, str2, couponDesc, str3, list2, list3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiCommentGetResponse)) {
            return false;
        }
        PoiCommentGetResponse poiCommentGetResponse = (PoiCommentGetResponse) obj;
        return Intrinsics.areEqual(this.statusCode, poiCommentGetResponse.statusCode) && Intrinsics.areEqual(this.statusMsg, poiCommentGetResponse.statusMsg) && Intrinsics.areEqual(this.hasRate, poiCommentGetResponse.hasRate) && Intrinsics.areEqual(this.poiInfo, poiCommentGetResponse.poiInfo) && Intrinsics.areEqual(this.rateGrade, poiCommentGetResponse.rateGrade) && Intrinsics.areEqual(this.contentPrompt, poiCommentGetResponse.contentPrompt) && Intrinsics.areEqual(this.coupon_desc, poiCommentGetResponse.coupon_desc) && Intrinsics.areEqual(this.topPrompt, poiCommentGetResponse.topPrompt) && Intrinsics.areEqual(this.poiRateCardExpGroups, poiCommentGetResponse.poiRateCardExpGroups) && Intrinsics.areEqual(this.subTitles, poiCommentGetResponse.subTitles) && Intrinsics.areEqual(this.subTitleLabel, poiCommentGetResponse.subTitleLabel);
    }

    public int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.statusMsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.hasRate;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        PoiStruct poiStruct = this.poiInfo;
        int iHashCode4 = (iHashCode3 + (poiStruct == null ? 0 : poiStruct.hashCode())) * 31;
        List<PoiTagRateGradeStruct> list = this.rateGrade;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.contentPrompt;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CouponDesc couponDesc = this.coupon_desc;
        int iHashCode7 = (iHashCode6 + (couponDesc == null ? 0 : couponDesc.hashCode())) * 31;
        String str3 = this.topPrompt;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<ExpGroupPair> list2 = this.poiRateCardExpGroups;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.subTitles;
        int iHashCode10 = (iHashCode9 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str4 = this.subTitleLabel;
        return iHashCode10 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "PoiCommentGetResponse(statusCode=" + this.statusCode + ", statusMsg=" + this.statusMsg + ", hasRate=" + this.hasRate + ", poiInfo=" + this.poiInfo + ", rateGrade=" + this.rateGrade + ", contentPrompt=" + this.contentPrompt + ", coupon_desc=" + this.coupon_desc + ", topPrompt=" + this.topPrompt + ", poiRateCardExpGroups=" + this.poiRateCardExpGroups + ", subTitles=" + this.subTitles + ", subTitleLabel=" + this.subTitleLabel + ')';
    }

    public final String getContentPrompt() {
        return this.contentPrompt;
    }

    public final CouponDesc getCoupon_desc() {
        return this.coupon_desc;
    }

    public final Boolean getHasRate() {
        return this.hasRate;
    }

    public final PoiStruct getPoiInfo() {
        return this.poiInfo;
    }

    public final List<ExpGroupPair> getPoiRateCardExpGroups() {
        return this.poiRateCardExpGroups;
    }

    public final List<PoiTagRateGradeStruct> getRateGrade() {
        return this.rateGrade;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final String getSubTitleLabel() {
        return this.subTitleLabel;
    }

    public final List<String> getSubTitles() {
        return this.subTitles;
    }

    public final String getTopPrompt() {
        return this.topPrompt;
    }

    public PoiCommentGetResponse() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoiCommentGetResponse(Integer num, String str, Boolean bool, PoiStruct poiStruct, List<? extends PoiTagRateGradeStruct> list, String str2, CouponDesc couponDesc, String str3, List<ExpGroupPair> list2, List<String> list3, String str4) {
        this.statusCode = num;
        this.statusMsg = str;
        this.hasRate = bool;
        this.poiInfo = poiStruct;
        this.rateGrade = list;
        this.contentPrompt = str2;
        this.coupon_desc = couponDesc;
        this.topPrompt = str3;
        this.poiRateCardExpGroups = list2;
        this.subTitles = list3;
        this.subTitleLabel = str4;
    }
}
