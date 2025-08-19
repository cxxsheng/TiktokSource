package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes33.dex */
public final class PoiVideoAnchorMargin implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiVideoAnchorMargin> CREATOR = new C445510HSg(PoiVideoAnchorMargin.class);

    @SerializedName("left_margin")
    public final int leftMargin;

    @SerializedName("right_margin")
    public final int rightMargin;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.leftMargin), Integer.valueOf(this.rightMargin)};
    }

    public final PoiVideoAnchorMargin copy(int i, int i2) {
        return new PoiVideoAnchorMargin(i, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiVideoAnchorMargin) {
            return CheckNpe.checkEqual(((PoiVideoAnchorMargin) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiVideoAnchorMargin:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.leftMargin);
        parcel.writeInt(this.rightMargin);
    }

    public final int getLeftMargin() {
        return this.leftMargin;
    }

    public final int getRightMargin() {
        return this.rightMargin;
    }

    public PoiVideoAnchorMargin() {
        this(0, 0);
    }

    public PoiVideoAnchorMargin(Parcel parcel) {
        this(0, 0);
        this.leftMargin = parcel.readInt();
        this.rightMargin = parcel.readInt();
    }

    public PoiVideoAnchorMargin(int i, int i2) {
        this.leftMargin = i;
        this.rightMargin = i2;
    }
}
