package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiSpuJsonExtStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiSpuJsonExtStruct> CREATOR = new C445510HSg(PoiSpuJsonExtStruct.class);

    @SerializedName("desc")
    public final String desc;

    @SerializedName("supplier_id")
    public final String supplierId;

    public PoiSpuJsonExtStruct(Parcel parcel) {
        this.desc = parcel.readString();
        this.supplierId = parcel.readString();
    }

    public final PoiSpuJsonExtStruct copy(String str, String str2) {
        return new PoiSpuJsonExtStruct(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiSpuJsonExtStruct)) {
            return false;
        }
        PoiSpuJsonExtStruct poiSpuJsonExtStruct = (PoiSpuJsonExtStruct) obj;
        return Intrinsics.areEqual(this.desc, poiSpuJsonExtStruct.desc) && Intrinsics.areEqual(this.supplierId, poiSpuJsonExtStruct.supplierId);
    }

    public int hashCode() {
        String str = this.desc;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.supplierId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiSpuJsonExtStruct(desc=");
        sb.append(this.desc);
        sb.append(", supplierId=");
        sb.append(this.supplierId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.desc);
        parcel.writeString(this.supplierId);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getSupplierId() {
        return this.supplierId;
    }

    public PoiSpuJsonExtStruct(String str, String str2) {
        this.desc = str;
        this.supplierId = str2;
    }
}
