package com.ss.ugc.aweme.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.common.LocationInfoEntry;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class LocationInfoEntry implements Parcelable, Serializable {
    public static final Parcelable.Creator<LocationInfoEntry> CREATOR = new Parcelable.Creator<LocationInfoEntry>() { // from class: X.0RwZ
        @Override // android.os.Parcelable.Creator
        public final LocationInfoEntry[] newArray(int i) {
            return new LocationInfoEntry[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LocationInfoEntry createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            double d = parcel.readDouble();
            double d2 = parcel.readDouble();
            double d3 = parcel.readDouble();
            double d4 = parcel.readDouble();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            double d5 = parcel.readDouble();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            return new LocationInfoEntry(d, d2, d3, d4, z, d5, z2, parcel.readFloat());
        }
    };

    @SerializedName("canvas_ratio")
    public double canvasRatio;

    @SerializedName("is_ration_coord")
    public boolean isRationCoord;

    @SerializedName("isLeftAxis")
    public boolean isleftaxis;

    @SerializedName("maxTBPadding")
    public float maxtbpadding;

    @SerializedName("rotation")
    public double rotation;

    @SerializedName("scale")
    public double scale;

    @SerializedName("transformX")
    public double transformx;

    @SerializedName("transformY")
    public double transformy;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeDouble(this.rotation);
        dest.writeDouble(this.scale);
        dest.writeDouble(this.transformx);
        dest.writeDouble(this.transformy);
        dest.writeInt(this.isRationCoord ? 1 : 0);
        dest.writeDouble(this.canvasRatio);
        dest.writeInt(this.isleftaxis ? 1 : 0);
        dest.writeFloat(this.maxtbpadding);
    }

    public final double getCanvasRatio() {
        return this.canvasRatio;
    }

    public final boolean getIsleftaxis() {
        return this.isleftaxis;
    }

    public final float getMaxtbpadding() {
        return this.maxtbpadding;
    }

    public final double getRotation() {
        return this.rotation;
    }

    public final double getScale() {
        return this.scale;
    }

    public final double getTransformx() {
        return this.transformx;
    }

    public final double getTransformy() {
        return this.transformy;
    }

    public final boolean isRationCoord() {
        return this.isRationCoord;
    }

    public LocationInfoEntry() {
        this(0.0d, 1.0d, 0.0d, 0.0d, false, 0.0d, false, -1.0f);
    }

    public final void setCanvasRatio(double d) {
        this.canvasRatio = d;
    }

    public final void setIsleftaxis(boolean z) {
        this.isleftaxis = z;
    }

    public final void setMaxtbpadding(float f) {
        this.maxtbpadding = f;
    }

    public final void setRationCoord(boolean z) {
        this.isRationCoord = z;
    }

    public final void setRotation(double d) {
        this.rotation = d;
    }

    public final void setScale(double d) {
        this.scale = d;
    }

    public final void setTransformx(double d) {
        this.transformx = d;
    }

    public final void setTransformy(double d) {
        this.transformy = d;
    }

    public LocationInfoEntry(double d, double d2, double d3, double d4, boolean z, double d5, boolean z2, float f) {
        this.rotation = d;
        this.scale = d2;
        this.transformx = d3;
        this.transformy = d4;
        this.isRationCoord = z;
        this.canvasRatio = d5;
        this.isleftaxis = z2;
        this.maxtbpadding = f;
    }
}
