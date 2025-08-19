package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CraftsmanRankStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<CraftsmanRankStruct> CREATOR = new C445510HSg(CraftsmanRankStruct.class);

    @SerializedName("career")
    public final String career;

    @SerializedName("city_code")
    public final String cityCode;

    @SerializedName("city_name")
    public final String cityName;

    @SerializedName("city_short_name")
    public final String cityShortName;

    @SerializedName("rank_index")
    public final Integer rankIndex;

    @SerializedName("rank_type")
    public final String rankType;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("text")
    public final String text;

    public final CraftsmanRankStruct copy(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7) {
        return new CraftsmanRankStruct(str, str2, str3, str4, str5, str6, num, str7);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CraftsmanRankStruct)) {
            return false;
        }
        CraftsmanRankStruct craftsmanRankStruct = (CraftsmanRankStruct) obj;
        return Intrinsics.areEqual(this.text, craftsmanRankStruct.text) && Intrinsics.areEqual(this.schema, craftsmanRankStruct.schema) && Intrinsics.areEqual(this.cityCode, craftsmanRankStruct.cityCode) && Intrinsics.areEqual(this.cityName, craftsmanRankStruct.cityName) && Intrinsics.areEqual(this.career, craftsmanRankStruct.career) && Intrinsics.areEqual(this.rankType, craftsmanRankStruct.rankType) && Intrinsics.areEqual(this.rankIndex, craftsmanRankStruct.rankIndex) && Intrinsics.areEqual(this.cityShortName, craftsmanRankStruct.cityShortName);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cityCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cityName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.career;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.rankType;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.rankIndex;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.cityShortName;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CraftsmanRankStruct(text=");
        sb.append(this.text);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", cityCode=");
        sb.append(this.cityCode);
        sb.append(", cityName=");
        sb.append(this.cityName);
        sb.append(", career=");
        sb.append(this.career);
        sb.append(", rankType=");
        sb.append(this.rankType);
        sb.append(", rankIndex=");
        sb.append(this.rankIndex);
        sb.append(", cityShortName=");
        sb.append(this.cityShortName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.schema);
        parcel.writeString(this.cityCode);
        parcel.writeString(this.cityName);
        parcel.writeString(this.career);
        parcel.writeString(this.rankType);
        if (this.rankIndex == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.rankIndex.intValue());
        }
        parcel.writeString(this.cityShortName);
    }

    public final String getCareer() {
        return this.career;
    }

    public final String getCityCode() {
        return this.cityCode;
    }

    public final String getCityName() {
        return this.cityName;
    }

    public final String getCityShortName() {
        return this.cityShortName;
    }

    public final Integer getRankIndex() {
        return this.rankIndex;
    }

    public final String getRankType() {
        return this.rankType;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public CraftsmanRankStruct() {
        this(null, null, null, null, null, null, null, null);
    }

    public CraftsmanRankStruct(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null, null, null, null, null, null);
        this.text = parcel.readString();
        this.schema = parcel.readString();
        this.cityCode = parcel.readString();
        this.cityName = parcel.readString();
        this.career = parcel.readString();
        this.rankType = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.rankIndex = numValueOf;
        this.cityShortName = parcel.readString();
    }

    public CraftsmanRankStruct(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7) {
        this.text = str;
        this.schema = str2;
        this.cityCode = str3;
        this.cityName = str4;
        this.career = str5;
        this.rankType = str6;
        this.rankIndex = num;
        this.cityShortName = str7;
    }
}
