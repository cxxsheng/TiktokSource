package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiTagRateCardExpGroupStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiTagRateCardExpGroupStruct> CREATOR = new C445510HSg(PoiTagRateCardExpGroupStruct.class);

    @SerializedName("exp_group")
    public final int expGroup;

    @SerializedName("exp_name")
    public final String expName;

    public final PoiTagRateCardExpGroupStruct copy(String str, int i) {
        return new PoiTagRateCardExpGroupStruct(str, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiTagRateCardExpGroupStruct)) {
            return false;
        }
        PoiTagRateCardExpGroupStruct poiTagRateCardExpGroupStruct = (PoiTagRateCardExpGroupStruct) obj;
        return Intrinsics.areEqual(this.expName, poiTagRateCardExpGroupStruct.expName) && this.expGroup == poiTagRateCardExpGroupStruct.expGroup;
    }

    public int hashCode() {
        String str = this.expName;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.expGroup;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiTagRateCardExpGroupStruct(expName=");
        sb.append(this.expName);
        sb.append(", expGroup=");
        sb.append(this.expGroup);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.expName);
        parcel.writeInt(this.expGroup);
    }

    public final int getExpGroup() {
        return this.expGroup;
    }

    public final String getExpName() {
        return this.expName;
    }

    public PoiTagRateCardExpGroupStruct() {
        this(null, 0);
    }

    public PoiTagRateCardExpGroupStruct(Parcel parcel) {
        this(null, 0);
        this.expName = parcel.readString();
        this.expGroup = parcel.readInt();
    }

    public PoiTagRateCardExpGroupStruct(String str, int i) {
        this.expName = str;
        this.expGroup = i;
    }
}
