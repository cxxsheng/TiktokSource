package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnchorBehavior implements Serializable, Parcelable {
    public static final Parcelable.Creator<AnchorBehavior> CREATOR = new C445510HSg(AnchorBehavior.class);

    @SerializedName("spu_entry")
    public final PoiSpuEntryStruct spuEntry;

    @SerializedName("spu_id")
    public final long spuId;

    @SerializedName("spu_type")
    public final int spuType;

    @SerializedName("spu_id_str")
    public final String strSpuId;

    @SerializedName("type")
    public final int type;

    public final AnchorBehavior copy(int i, long j, String str, int i2, PoiSpuEntryStruct poiSpuEntryStruct) {
        return new AnchorBehavior(i, j, str, i2, poiSpuEntryStruct);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorBehavior)) {
            return false;
        }
        AnchorBehavior anchorBehavior = (AnchorBehavior) obj;
        return this.type == anchorBehavior.type && this.spuId == anchorBehavior.spuId && Intrinsics.areEqual(this.strSpuId, anchorBehavior.strSpuId) && this.spuType == anchorBehavior.spuType && Intrinsics.areEqual(this.spuEntry, anchorBehavior.spuEntry);
    }

    public int hashCode() {
        int i = this.type * 31;
        long j = this.spuId;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.strSpuId;
        int iHashCode = (((i2 + (str == null ? 0 : str.hashCode())) * 31) + this.spuType) * 31;
        PoiSpuEntryStruct poiSpuEntryStruct = this.spuEntry;
        return iHashCode + (poiSpuEntryStruct != null ? poiSpuEntryStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorBehavior(type=");
        sb.append(this.type);
        sb.append(", spuId=");
        sb.append(this.spuId);
        sb.append(", strSpuId=");
        sb.append(this.strSpuId);
        sb.append(", spuType=");
        sb.append(this.spuType);
        sb.append(", spuEntry=");
        sb.append(this.spuEntry);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeLong(this.spuId);
        parcel.writeString(this.strSpuId);
        parcel.writeInt(this.spuType);
        parcel.writeParcelable(this.spuEntry, i);
    }

    public final PoiSpuEntryStruct getSpuEntry() {
        return this.spuEntry;
    }

    public final long getSpuId() {
        return this.spuId;
    }

    public final int getSpuType() {
        return this.spuType;
    }

    public final String getStrSpuId() {
        return this.strSpuId;
    }

    public final int getType() {
        return this.type;
    }

    public AnchorBehavior() {
        this(0, 0L, "", 0, null);
    }

    public AnchorBehavior(Parcel parcel) {
        this(0, 0L, "", 0, null);
        this.type = parcel.readInt();
        this.spuId = parcel.readLong();
        this.strSpuId = parcel.readString();
        this.spuType = parcel.readInt();
        this.spuEntry = (PoiSpuEntryStruct) parcel.readParcelable(PoiSpuEntryStruct.class.getClassLoader());
    }

    public AnchorBehavior(int i, long j, String str, int i2, PoiSpuEntryStruct poiSpuEntryStruct) {
        this.type = i;
        this.spuId = j;
        this.strSpuId = str;
        this.spuType = i2;
        this.spuEntry = poiSpuEntryStruct;
    }
}
