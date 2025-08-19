package com.ss.android.ugc.aweme.miniluna.idl.vip;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class Offer {

    @SerializedName("amount")
    public final long amount;

    @SerializedName("currency_code")
    public final String currencyCode;

    @SerializedName("external_offer_id")
    public final String externalOfferID;

    @SerializedName("offer_id")
    public final String offerID;

    @SerializedName("offer_sub_type")
    public final String offerSubType;

    @SerializedName("offer_type")
    public final String offerType;

    @SerializedName("original_amount")
    public final Long originalAmount;

    @SerializedName("resource")
    public final Resource resource;

    public final Offer copy(String str, String str2, String str3, Resource resource, long j, String str4, String str5, Long l) {
        return new Offer(str, str2, str3, resource, j, str4, str5, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Offer)) {
            return false;
        }
        Offer offer = (Offer) obj;
        return Intrinsics.areEqual(this.currencyCode, offer.currencyCode) && Intrinsics.areEqual(this.externalOfferID, offer.externalOfferID) && Intrinsics.areEqual(this.offerID, offer.offerID) && Intrinsics.areEqual(this.resource, offer.resource) && this.amount == offer.amount && Intrinsics.areEqual(this.offerType, offer.offerType) && Intrinsics.areEqual(this.offerSubType, offer.offerSubType) && Intrinsics.areEqual(this.originalAmount, offer.originalAmount);
    }

    public int hashCode() {
        String str = this.currencyCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.externalOfferID;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.offerID;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Resource resource = this.resource;
        int iHashCode4 = resource == null ? 0 : resource.hashCode();
        long j = this.amount;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str4 = this.offerType;
        int iHashCode5 = (i + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.offerSubType;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l = this.originalAmount;
        return iHashCode6 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Offer(currencyCode=");
        sb.append(this.currencyCode);
        sb.append(", externalOfferID=");
        sb.append(this.externalOfferID);
        sb.append(", offerID=");
        sb.append(this.offerID);
        sb.append(", resource=");
        sb.append(this.resource);
        sb.append(", amount=");
        sb.append(this.amount);
        sb.append(", offerType=");
        sb.append(this.offerType);
        sb.append(", offerSubType=");
        sb.append(this.offerSubType);
        sb.append(", originalAmount=");
        sb.append(this.originalAmount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getAmount() {
        return this.amount;
    }

    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    public final String getExternalOfferID() {
        return this.externalOfferID;
    }

    public final String getOfferID() {
        return this.offerID;
    }

    public final String getOfferSubType() {
        return this.offerSubType;
    }

    public final String getOfferType() {
        return this.offerType;
    }

    public final Long getOriginalAmount() {
        return this.originalAmount;
    }

    public final Resource getResource() {
        return this.resource;
    }

    public Offer() {
        this(null, null, null, null, 0L, null, null, null);
    }

    public Offer(String str, String str2, String str3, Resource resource, long j, String str4, String str5, Long l) {
        this.currencyCode = str;
        this.externalOfferID = str2;
        this.offerID = str3;
        this.resource = resource;
        this.amount = j;
        this.offerType = str4;
        this.offerSubType = str5;
        this.originalAmount = l;
    }
}
