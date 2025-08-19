package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class HotTags implements Serializable, Parcelable {
    public static final Parcelable.Creator<HotTags> CREATOR = new C445510HSg(HotTags.class);

    @SerializedName("discount_or_price")
    public final String discountOrPrice;

    @SerializedName("is_simple_spu_title")
    public final String isSimpleSpuTitle;

    @SerializedName("spu_title")
    public final String spuTitle;

    public final HotTags copy(String str, String str2, String str3) {
        return new HotTags(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotTags)) {
            return false;
        }
        HotTags hotTags = (HotTags) obj;
        return Intrinsics.areEqual(this.discountOrPrice, hotTags.discountOrPrice) && Intrinsics.areEqual(this.spuTitle, hotTags.spuTitle) && Intrinsics.areEqual(this.isSimpleSpuTitle, hotTags.isSimpleSpuTitle);
    }

    public int hashCode() {
        String str = this.discountOrPrice;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.spuTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.isSimpleSpuTitle;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotTags(discountOrPrice=");
        sb.append(this.discountOrPrice);
        sb.append(", spuTitle=");
        sb.append(this.spuTitle);
        sb.append(", isSimpleSpuTitle=");
        sb.append(this.isSimpleSpuTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.discountOrPrice);
        parcel.writeString(this.spuTitle);
        parcel.writeString(this.isSimpleSpuTitle);
    }

    public final String getDiscountOrPrice() {
        return this.discountOrPrice;
    }

    public final String getSpuTitle() {
        return this.spuTitle;
    }

    public final String isSimpleSpuTitle() {
        return this.isSimpleSpuTitle;
    }

    public HotTags() {
        this(null, null, null);
    }

    public HotTags(Parcel parcel) {
        this(null, null, null);
        this.discountOrPrice = parcel.readString();
        this.spuTitle = parcel.readString();
        this.isSimpleSpuTitle = parcel.readString();
    }

    public HotTags(String str, String str2, String str3) {
        this.discountOrPrice = str;
        this.spuTitle = str2;
        this.isSimpleSpuTitle = str3;
    }
}
