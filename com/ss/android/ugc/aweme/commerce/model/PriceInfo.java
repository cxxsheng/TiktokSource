package com.ss.android.ugc.aweme.commerce.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class PriceInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<PriceInfo> CREATOR = new C445510HSg(PriceInfo.class);

    @SerializedName("effective_max_price")
    public long effectiveMaxPrice;

    @SerializedName("effective_min_price")
    public long effectiveMinPrice;

    @SerializedName("price")
    public long price;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.price);
        parcel.writeLong(this.effectiveMinPrice);
        parcel.writeLong(this.effectiveMaxPrice);
    }

    public PriceInfo() {
    }

    public final long getEffectiveMaxPrice() {
        return this.effectiveMaxPrice;
    }

    public final long getEffectiveMinPrice() {
        return this.effectiveMinPrice;
    }

    public final long getPrice() {
        return this.price;
    }

    public final void setEffectiveMaxPrice(long j) {
        this.effectiveMaxPrice = j;
    }

    public final void setEffectiveMinPrice(long j) {
        this.effectiveMinPrice = j;
    }

    public final void setPrice(long j) {
        this.price = j;
    }

    public PriceInfo(Parcel parcel) {
        this.price = parcel.readLong();
        this.effectiveMinPrice = parcel.readLong();
        this.effectiveMaxPrice = parcel.readLong();
    }
}
