package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiAnchorSuffixStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiAnchorSuffixStruct> CREATOR = new C445510HSg(PoiAnchorSuffixStruct.class);

    @SerializedName("suffix_desc")
    public String suffixDesc;

    @SerializedName("suffix_type")
    public Integer suffixType;

    public PoiAnchorSuffixStruct(Parcel parcel) {
        this.suffixType = parcel.readByte() == 0 ? null : Integer.valueOf(parcel.readInt());
        this.suffixDesc = parcel.readString();
    }

    public final PoiAnchorSuffixStruct copy(Integer num, String str) {
        return new PoiAnchorSuffixStruct(num, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiAnchorSuffixStruct)) {
            return false;
        }
        PoiAnchorSuffixStruct poiAnchorSuffixStruct = (PoiAnchorSuffixStruct) obj;
        return Intrinsics.areEqual(this.suffixType, poiAnchorSuffixStruct.suffixType) && Intrinsics.areEqual(this.suffixDesc, poiAnchorSuffixStruct.suffixDesc);
    }

    public int hashCode() {
        Integer num = this.suffixType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.suffixDesc;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAnchorSuffixStruct(suffixType=");
        sb.append(this.suffixType);
        sb.append(", suffixDesc=");
        sb.append(this.suffixDesc);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.suffixType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.suffixType.intValue());
        }
        parcel.writeString(this.suffixDesc);
    }

    public final String getSuffixDesc() {
        return this.suffixDesc;
    }

    public final Integer getSuffixType() {
        return this.suffixType;
    }

    public final void setSuffixDesc(String str) {
        this.suffixDesc = str;
    }

    public final void setSuffixType(Integer num) {
        this.suffixType = num;
    }

    public PoiAnchorSuffixStruct(Integer num, String str) {
        this.suffixType = num;
        this.suffixDesc = str;
    }
}
