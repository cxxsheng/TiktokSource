package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class FrequencyControlStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<FrequencyControlStruct> CREATOR = new C445510HSg(FrequencyControlStruct.class);

    @SerializedName("entity")
    public final int entity;

    @SerializedName("show_times")
    public final int showTimes;

    @SerializedName("type")
    public final int type;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.type), Integer.valueOf(this.entity), Integer.valueOf(this.showTimes)};
    }

    public final FrequencyControlStruct copy(int i, int i2, int i3) {
        return new FrequencyControlStruct(i, i2, i3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FrequencyControlStruct) {
            return CheckNpe.checkEqual(((FrequencyControlStruct) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FrequencyControlStruct:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeInt(this.entity);
        parcel.writeInt(this.showTimes);
    }

    public final int getEntity() {
        return this.entity;
    }

    public final int getShowTimes() {
        return this.showTimes;
    }

    public final int getType() {
        return this.type;
    }

    public FrequencyControlStruct() {
        this(0, -1, -1);
    }

    public FrequencyControlStruct(Parcel parcel) {
        this(0, -1, -1);
        this.type = parcel.readInt();
        this.entity = parcel.readInt();
        this.showTimes = parcel.readInt();
    }

    public FrequencyControlStruct(int i, int i2, int i3) {
        this.type = i;
        this.entity = i2;
        this.showTimes = i3;
    }
}
