package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiDetailTagStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiDetailTagStruct> CREATOR = new C445510HSg(PoiDetailTagStruct.class);

    @SerializedName("tag_desc")
    public final String tagDesc;

    @SerializedName("tag_type")
    public final Integer tagType;

    public PoiDetailTagStruct(Parcel parcel) {
        this.tagType = parcel.readByte() == 0 ? null : Integer.valueOf(parcel.readInt());
        this.tagDesc = parcel.readString();
    }

    public final PoiDetailTagStruct copy(Integer num, String str) {
        return new PoiDetailTagStruct(num, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiDetailTagStruct)) {
            return false;
        }
        PoiDetailTagStruct poiDetailTagStruct = (PoiDetailTagStruct) obj;
        return Intrinsics.areEqual(this.tagType, poiDetailTagStruct.tagType) && Intrinsics.areEqual(this.tagDesc, poiDetailTagStruct.tagDesc);
    }

    public int hashCode() {
        Integer num = this.tagType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.tagDesc;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiDetailTagStruct(tagType=");
        sb.append(this.tagType);
        sb.append(", tagDesc=");
        sb.append(this.tagDesc);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.tagType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.tagType.intValue());
        }
        parcel.writeString(this.tagDesc);
    }

    public final String getTagDesc() {
        return this.tagDesc;
    }

    public final Integer getTagType() {
        return this.tagType;
    }

    public PoiDetailTagStruct(Integer num, String str) {
        this.tagType = num;
        this.tagDesc = str;
    }
}
