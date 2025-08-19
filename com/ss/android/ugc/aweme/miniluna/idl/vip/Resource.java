package com.ss.android.ugc.aweme.miniluna.idl.vip;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Resource {

    @SerializedName("benefits")
    public final List<Benefit> benefits;

    @SerializedName("offer_preview")
    public final Map<String, Object> offerPreview;

    @SerializedName("policy_tip")
    public final List<RichText> policyTip;

    @SerializedName("purchase_btn")
    public final PurchaseBtn purchaseBtn;

    @SerializedName("resource_id")
    public final String resourceID;

    @SerializedName("user_agreement")
    public final List<RichText> userAgreement;

    public final Resource copy(String str, List<Benefit> list, Map<String, ? extends Object> map, PurchaseBtn purchaseBtn, List<RichText> list2, List<RichText> list3) {
        return new Resource(str, list, map, purchaseBtn, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Resource)) {
            return false;
        }
        Resource resource = (Resource) obj;
        return Intrinsics.areEqual(this.resourceID, resource.resourceID) && Intrinsics.areEqual(this.benefits, resource.benefits) && Intrinsics.areEqual(this.offerPreview, resource.offerPreview) && Intrinsics.areEqual(this.purchaseBtn, resource.purchaseBtn) && Intrinsics.areEqual(this.policyTip, resource.policyTip) && Intrinsics.areEqual(this.userAgreement, resource.userAgreement);
    }

    public int hashCode() {
        String str = this.resourceID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Benefit> list = this.benefits;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Object> map = this.offerPreview;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        PurchaseBtn purchaseBtn = this.purchaseBtn;
        int iHashCode4 = (iHashCode3 + (purchaseBtn == null ? 0 : purchaseBtn.hashCode())) * 31;
        List<RichText> list2 = this.policyTip;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<RichText> list3 = this.userAgreement;
        return iHashCode5 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Resource(resourceID=");
        sb.append(this.resourceID);
        sb.append(", benefits=");
        sb.append(this.benefits);
        sb.append(", offerPreview=");
        sb.append(this.offerPreview);
        sb.append(", purchaseBtn=");
        sb.append(this.purchaseBtn);
        sb.append(", policyTip=");
        sb.append(this.policyTip);
        sb.append(", userAgreement=");
        sb.append(this.userAgreement);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Benefit> getBenefits() {
        return this.benefits;
    }

    public final Map<String, Object> getOfferPreview() {
        return this.offerPreview;
    }

    public final List<RichText> getPolicyTip() {
        return this.policyTip;
    }

    public final PurchaseBtn getPurchaseBtn() {
        return this.purchaseBtn;
    }

    public final String getResourceID() {
        return this.resourceID;
    }

    public final List<RichText> getUserAgreement() {
        return this.userAgreement;
    }

    public Resource() {
        this(null, null, null, null, null, null);
    }

    public Resource(String str, List<Benefit> list, Map<String, ? extends Object> map, PurchaseBtn purchaseBtn, List<RichText> list2, List<RichText> list3) {
        this.resourceID = str;
        this.benefits = list;
        this.offerPreview = map;
        this.purchaseBtn = purchaseBtn;
        this.policyTip = list2;
        this.userAgreement = list3;
    }
}
