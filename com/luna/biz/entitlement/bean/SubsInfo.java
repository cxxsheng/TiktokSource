package com.luna.biz.entitlement.bean;

import X.C777450UUy;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.vip.Offer;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SubsInfo {

    @SerializedName("amount_list")
    public ArrayList<Long> amountList;

    @SerializedName("auto_renew_payment_method")
    public Long autoRenewPaymentMethod;

    @SerializedName("auto_renew_status")
    public Boolean autoRenewStatus;

    @SerializedName("download_entitlement")
    public Map<String, ? extends Object> downloadEntitlement;

    @SerializedName("expire_date")
    public long expireDate;

    @SerializedName("free_vip_activity_detail")
    public C777450UUy freeVIPActivityDetail;

    @SerializedName("has_charged_subscription_order")
    public Boolean hasChargedSubscriptionOrder;

    @SerializedName("in_grace_period")
    public boolean inGracePeriod;

    @SerializedName("is_paying_user")
    public boolean isPayingUser;

    @SerializedName("is_vip")
    public boolean isVip;

    @SerializedName("offer")
    public Offer offer;

    @SerializedName("payment_method_id")
    public String paymentMethodId;

    @SerializedName("renew_amount")
    public Long renewAmount;

    @SerializedName("subs_id")
    public String subsId;

    @SerializedName("three_days_about_to_expire")
    public Boolean threeDaysAboutToExpire;

    @SerializedName("vip_label_suffix")
    public String vipLabelSuffix;

    @SerializedName("vip_stage")
    public String vipStage;

    public final SubsInfo copy(String str, long j, boolean z, Offer offer, String str2, boolean z2, String str3, boolean z3, ArrayList<Long> arrayList, String str4, C777450UUy c777450UUy, Boolean bool, Long l, Boolean bool2, Boolean bool3, Long l2, Map<String, ? extends Object> map) {
        return new SubsInfo(str, j, z, offer, str2, z2, str3, z3, arrayList, str4, c777450UUy, bool, l, bool2, bool3, l2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubsInfo)) {
            return false;
        }
        SubsInfo subsInfo = (SubsInfo) obj;
        return Intrinsics.areEqual(this.subsId, subsInfo.subsId) && this.expireDate == subsInfo.expireDate && this.inGracePeriod == subsInfo.inGracePeriod && Intrinsics.areEqual(this.offer, subsInfo.offer) && Intrinsics.areEqual(this.paymentMethodId, subsInfo.paymentMethodId) && this.isVip == subsInfo.isVip && Intrinsics.areEqual(this.vipStage, subsInfo.vipStage) && this.isPayingUser == subsInfo.isPayingUser && Intrinsics.areEqual(this.amountList, subsInfo.amountList) && Intrinsics.areEqual(this.vipLabelSuffix, subsInfo.vipLabelSuffix) && Intrinsics.areEqual(this.freeVIPActivityDetail, subsInfo.freeVIPActivityDetail) && Intrinsics.areEqual(this.hasChargedSubscriptionOrder, subsInfo.hasChargedSubscriptionOrder) && Intrinsics.areEqual(this.renewAmount, subsInfo.renewAmount) && Intrinsics.areEqual(this.autoRenewStatus, subsInfo.autoRenewStatus) && Intrinsics.areEqual(this.threeDaysAboutToExpire, subsInfo.threeDaysAboutToExpire) && Intrinsics.areEqual(this.autoRenewPaymentMethod, subsInfo.autoRenewPaymentMethod) && Intrinsics.areEqual(this.downloadEntitlement, subsInfo.downloadEntitlement);
    }

    public int hashCode() {
        String str = this.subsId;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.expireDate;
        int i = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.inGracePeriod ? 1231 : 1237)) * 31;
        Offer offer = this.offer;
        int iHashCode2 = (i + (offer == null ? 0 : offer.hashCode())) * 31;
        String str2 = this.paymentMethodId;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.isVip ? 1231 : 1237)) * 31;
        String str3 = this.vipStage;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.isPayingUser ? 1231 : 1237)) * 31;
        ArrayList<Long> arrayList = this.amountList;
        int iHashCode5 = (iHashCode4 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str4 = this.vipLabelSuffix;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C777450UUy c777450UUy = this.freeVIPActivityDetail;
        int iHashCode7 = (iHashCode6 + (c777450UUy == null ? 0 : c777450UUy.hashCode())) * 31;
        Boolean bool = this.hasChargedSubscriptionOrder;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.renewAmount;
        int iHashCode9 = (iHashCode8 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool2 = this.autoRenewStatus;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.threeDaysAboutToExpire;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Long l2 = this.autoRenewPaymentMethod;
        int iHashCode12 = (iHashCode11 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Map<String, ? extends Object> map = this.downloadEntitlement;
        return iHashCode12 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "SubsInfo(subsId=" + this.subsId + ", expireDate=" + this.expireDate + ", inGracePeriod=" + this.inGracePeriod + ", offer=" + this.offer + ", paymentMethodId=" + this.paymentMethodId + ", isVip=" + this.isVip + ", vipStage=" + this.vipStage + ", isPayingUser=" + this.isPayingUser + ", amountList=" + this.amountList + ", vipLabelSuffix=" + this.vipLabelSuffix + ", freeVIPActivityDetail=" + this.freeVIPActivityDetail + ", hasChargedSubscriptionOrder=" + this.hasChargedSubscriptionOrder + ", renewAmount=" + this.renewAmount + ", autoRenewStatus=" + this.autoRenewStatus + ", threeDaysAboutToExpire=" + this.threeDaysAboutToExpire + ", autoRenewPaymentMethod=" + this.autoRenewPaymentMethod + ", downloadEntitlement=" + this.downloadEntitlement + ')';
    }

    public final ArrayList<Long> getAmountList() {
        return this.amountList;
    }

    public final Long getAutoRenewPaymentMethod() {
        return this.autoRenewPaymentMethod;
    }

    public final Boolean getAutoRenewStatus() {
        return this.autoRenewStatus;
    }

    public final Map<String, Object> getDownloadEntitlement() {
        return this.downloadEntitlement;
    }

    public final long getExpireDate() {
        return this.expireDate;
    }

    public final C777450UUy getFreeVIPActivityDetail() {
        return this.freeVIPActivityDetail;
    }

    public final Boolean getHasChargedSubscriptionOrder() {
        return this.hasChargedSubscriptionOrder;
    }

    public final boolean getInGracePeriod() {
        return this.inGracePeriod;
    }

    public final Offer getOffer() {
        return this.offer;
    }

    public final String getPaymentMethodId() {
        return this.paymentMethodId;
    }

    public final Long getRenewAmount() {
        return this.renewAmount;
    }

    public final String getSubsId() {
        return this.subsId;
    }

    public final Boolean getThreeDaysAboutToExpire() {
        return this.threeDaysAboutToExpire;
    }

    public final String getVipLabelSuffix() {
        return this.vipLabelSuffix;
    }

    public final String getVipStage() {
        return this.vipStage;
    }

    public final boolean isPayingUser() {
        return this.isPayingUser;
    }

    public final boolean isVip() {
        return this.isVip;
    }

    public SubsInfo() {
        this(null, 0L, false, null, null, false, null, false, new ArrayList(), null, null, null, null, null, null, null, null);
    }

    public final void setAmountList(ArrayList<Long> arrayList) {
        this.amountList = arrayList;
    }

    public final void setAutoRenewPaymentMethod(Long l) {
        this.autoRenewPaymentMethod = l;
    }

    public final void setAutoRenewStatus(Boolean bool) {
        this.autoRenewStatus = bool;
    }

    public final void setDownloadEntitlement(Map<String, ? extends Object> map) {
        this.downloadEntitlement = map;
    }

    public final void setExpireDate(long j) {
        this.expireDate = j;
    }

    public final void setFreeVIPActivityDetail(C777450UUy c777450UUy) {
        this.freeVIPActivityDetail = c777450UUy;
    }

    public final void setHasChargedSubscriptionOrder(Boolean bool) {
        this.hasChargedSubscriptionOrder = bool;
    }

    public final void setInGracePeriod(boolean z) {
        this.inGracePeriod = z;
    }

    public final void setOffer(Offer offer) {
        this.offer = offer;
    }

    public final void setPayingUser(boolean z) {
        this.isPayingUser = z;
    }

    public final void setPaymentMethodId(String str) {
        this.paymentMethodId = str;
    }

    public final void setRenewAmount(Long l) {
        this.renewAmount = l;
    }

    public final void setSubsId(String str) {
        this.subsId = str;
    }

    public final void setThreeDaysAboutToExpire(Boolean bool) {
        this.threeDaysAboutToExpire = bool;
    }

    public final void setVip(boolean z) {
        this.isVip = z;
    }

    public final void setVipLabelSuffix(String str) {
        this.vipLabelSuffix = str;
    }

    public final void setVipStage(String str) {
        this.vipStage = str;
    }

    public SubsInfo(String str, long j, boolean z, Offer offer, String str2, boolean z2, String str3, boolean z3, ArrayList<Long> arrayList, String str4, C777450UUy c777450UUy, Boolean bool, Long l, Boolean bool2, Boolean bool3, Long l2, Map<String, ? extends Object> map) {
        this.subsId = str;
        this.expireDate = j;
        this.inGracePeriod = z;
        this.offer = offer;
        this.paymentMethodId = str2;
        this.isVip = z2;
        this.vipStage = str3;
        this.isPayingUser = z3;
        this.amountList = arrayList;
        this.vipLabelSuffix = str4;
        this.freeVIPActivityDetail = c777450UUy;
        this.hasChargedSubscriptionOrder = bool;
        this.renewAmount = l;
        this.autoRenewStatus = bool2;
        this.threeDaysAboutToExpire = bool3;
        this.autoRenewPaymentMethod = l2;
        this.downloadEntitlement = map;
    }
}
