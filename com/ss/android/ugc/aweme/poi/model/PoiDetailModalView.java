package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class PoiDetailModalView implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiDetailModalView> CREATOR = new C445510HSg(PoiDetailModalView.class);

    @SerializedName("size")
    public final float size;

    @SerializedName("style")
    public final int style;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.style), Float.valueOf(this.size)};
    }

    public final PoiDetailModalView copy(int i, float f) {
        return new PoiDetailModalView(i, f);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiDetailModalView) {
            return CheckNpe.checkEqual(((PoiDetailModalView) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiDetailModalView:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.style);
        parcel.writeFloat(this.size);
    }

    public final float getSize() {
        return this.size;
    }

    public final int getStyle() {
        return this.style;
    }

    public PoiDetailModalView() {
        this(0, 0.0f);
    }

    public PoiDetailModalView(Parcel parcel) {
        this(0, 0.0f);
        this.style = parcel.readInt();
        this.size = parcel.readFloat();
    }

    public PoiDetailModalView(int i, float f) {
        this.style = i;
        this.size = f;
    }
}
