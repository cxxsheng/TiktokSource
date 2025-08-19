package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class VarietyTab implements Serializable, Parcelable {
    public static final Parcelable.Creator<VarietyTab> CREATOR = new C445510HSg(VarietyTab.class);

    @SerializedName("count")
    public final long count;

    @SerializedName("show_variety_tab")
    public final boolean showVarietyTab;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.showVarietyTab), Long.valueOf(this.count)};
    }

    public final VarietyTab copy(boolean z, long j) {
        return new VarietyTab(z, j);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VarietyTab) {
            return CheckNpe.checkEqual(((VarietyTab) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VarietyTab:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.showVarietyTab ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.count);
    }

    public final long getCount() {
        return this.count;
    }

    public final boolean getShowVarietyTab() {
        return this.showVarietyTab;
    }

    public VarietyTab() {
        this(false, 0L);
    }

    public VarietyTab(Parcel parcel) {
        boolean z;
        this(false, 0L);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showVarietyTab = z;
        this.count = parcel.readLong();
    }

    public VarietyTab(boolean z, long j) {
        this.showVarietyTab = z;
        this.count = j;
    }
}
