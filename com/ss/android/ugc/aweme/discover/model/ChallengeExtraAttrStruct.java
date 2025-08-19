package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ChallengeExtraAttrStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<ChallengeExtraAttrStruct> CREATOR = new C445510HSg(ChallengeExtraAttrStruct.class);

    @SerializedName("city_code")
    public final String cityCode;

    @SerializedName("city_name")
    public final String cityName;

    @SerializedName("is_images")
    public final boolean isImages;

    @SerializedName("is_live")
    public final boolean isLive;

    @SerializedName("is_nearby")
    public final boolean isNearby;

    @SerializedName("nearby_hashtag_sticker_id")
    public final String nearbyHashtagStickerId;

    @SerializedName("sort_available")
    public final boolean sortAvailable;

    public ChallengeExtraAttrStruct(Parcel parcel) {
        this.isLive = parcel.readByte() != 0;
        this.isImages = parcel.readByte() != 0;
        this.sortAvailable = parcel.readByte() != 0;
        this.isNearby = parcel.readByte() != 0;
        this.cityCode = parcel.readString();
        this.cityName = parcel.readString();
        this.nearbyHashtagStickerId = parcel.readString();
    }

    public final ChallengeExtraAttrStruct copy(boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, String str3) {
        return new ChallengeExtraAttrStruct(z, z2, z3, z4, str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChallengeExtraAttrStruct)) {
            return false;
        }
        ChallengeExtraAttrStruct challengeExtraAttrStruct = (ChallengeExtraAttrStruct) obj;
        return this.isLive == challengeExtraAttrStruct.isLive && this.isImages == challengeExtraAttrStruct.isImages && this.sortAvailable == challengeExtraAttrStruct.sortAvailable && this.isNearby == challengeExtraAttrStruct.isNearby && Intrinsics.areEqual(this.cityCode, challengeExtraAttrStruct.cityCode) && Intrinsics.areEqual(this.cityName, challengeExtraAttrStruct.cityName) && Intrinsics.areEqual(this.nearbyHashtagStickerId, challengeExtraAttrStruct.nearbyHashtagStickerId);
    }

    public int hashCode() {
        int i = (((((((this.isLive ? 1231 : 1237) * 31) + (this.isImages ? 1231 : 1237)) * 31) + (this.sortAvailable ? 1231 : 1237)) * 31) + (this.isNearby ? 1231 : 1237)) * 31;
        String str = this.cityCode;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cityName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nearbyHashtagStickerId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChallengeExtraAttrStruct(isLive=");
        sb.append(this.isLive);
        sb.append(", isImages=");
        sb.append(this.isImages);
        sb.append(", sortAvailable=");
        sb.append(this.sortAvailable);
        sb.append(", isNearby=");
        sb.append(this.isNearby);
        sb.append(", cityCode=");
        sb.append(this.cityCode);
        sb.append(", cityName=");
        sb.append(this.cityName);
        sb.append(", nearbyHashtagStickerId=");
        sb.append(this.nearbyHashtagStickerId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isLive ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isImages ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.sortAvailable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isNearby ? (byte) 1 : (byte) 0);
        parcel.writeString(this.cityCode);
        parcel.writeString(this.cityName);
        parcel.writeString(this.nearbyHashtagStickerId);
    }

    public final String getCityCode() {
        return this.cityCode;
    }

    public final String getCityName() {
        return this.cityName;
    }

    public final String getNearbyHashtagStickerId() {
        return this.nearbyHashtagStickerId;
    }

    public final boolean getSortAvailable() {
        return this.sortAvailable;
    }

    public final boolean isImages() {
        return this.isImages;
    }

    public final boolean isLive() {
        return this.isLive;
    }

    public final boolean isNearby() {
        return this.isNearby;
    }

    public ChallengeExtraAttrStruct(boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, String str3) {
        this.isLive = z;
        this.isImages = z2;
        this.sortAvailable = z3;
        this.isNearby = z4;
        this.cityCode = str;
        this.cityName = str2;
        this.nearbyHashtagStickerId = str3;
    }
}
