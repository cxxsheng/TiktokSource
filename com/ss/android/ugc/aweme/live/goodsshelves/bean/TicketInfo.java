package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class TicketInfo implements Serializable {

    @SerializedName("assign_record_id")
    public String assignRecordId;

    @SerializedName("benefit_id")
    public String benefitId;

    @SerializedName("benefit_type")
    public String benefitType;

    @SerializedName("coupon_rule")
    public String couponRule;

    @SerializedName("coupon_type")
    public String couponType;

    @SerializedName("idempotent_id")
    public String idempotentId;

    @SerializedName("launch_id")
    public String launchId;

    @SerializedName("launch_id_v2")
    public String launchIdV2;

    @SerializedName("launch_type")
    public String launchType;

    @SerializedName("post_ticket_price")
    public String postTicketPrice;

    @SerializedName("ticket_merchant_id")
    public String ticketMerchantId;

    @SerializedName("support_auto_collect")
    public Boolean supportAutoCollect = Boolean.FALSE;

    @SerializedName("coupon_status")
    public Integer couponStatus = 3;

    @SerializedName("coupon_type_number")
    public Integer couponTypeNumber = 0;

    public final String getAssignRecordId() {
        return this.assignRecordId;
    }

    public final String getBenefitId() {
        return this.benefitId;
    }

    public final String getBenefitType() {
        return this.benefitType;
    }

    public final String getCouponRule() {
        return this.couponRule;
    }

    public final Integer getCouponStatus() {
        return this.couponStatus;
    }

    public final String getCouponType() {
        return this.couponType;
    }

    public final Integer getCouponTypeNumber() {
        return this.couponTypeNumber;
    }

    public final String getIdempotentId() {
        return this.idempotentId;
    }

    public final String getLaunchId() {
        return this.launchId;
    }

    public final String getLaunchIdV2() {
        return this.launchIdV2;
    }

    public final String getLaunchType() {
        return this.launchType;
    }

    public final String getPostTicketPrice() {
        return this.postTicketPrice;
    }

    public final Boolean getSupportAutoCollect() {
        return this.supportAutoCollect;
    }

    public final String getTicketMerchantId() {
        return this.ticketMerchantId;
    }

    public final void setAssignRecordId(String str) {
        this.assignRecordId = str;
    }

    public final void setBenefitId(String str) {
        this.benefitId = str;
    }

    public final void setBenefitType(String str) {
        this.benefitType = str;
    }

    public final void setCouponRule(String str) {
        this.couponRule = str;
    }

    public final void setCouponStatus(Integer num) {
        this.couponStatus = num;
    }

    public final void setCouponType(String str) {
        this.couponType = str;
    }

    public final void setCouponTypeNumber(Integer num) {
        this.couponTypeNumber = num;
    }

    public final void setIdempotentId(String str) {
        this.idempotentId = str;
    }

    public final void setLaunchId(String str) {
        this.launchId = str;
    }

    public final void setLaunchIdV2(String str) {
        this.launchIdV2 = str;
    }

    public final void setLaunchType(String str) {
        this.launchType = str;
    }

    public final void setPostTicketPrice(String str) {
        this.postTicketPrice = str;
    }

    public final void setSupportAutoCollect(Boolean bool) {
        this.supportAutoCollect = bool;
    }

    public final void setTicketMerchantId(String str) {
        this.ticketMerchantId = str;
    }
}
