package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CanvasParam;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class CanvasParam implements Parcelable, Serializable {
    public static final Parcelable.Creator<CanvasParam> CREATOR = new Parcelable.Creator<CanvasParam>() { // from class: X.0TVr
        @Override // android.os.Parcelable.Creator
        public final CanvasParam[] newArray(int i) {
            return new CanvasParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CanvasParam createFromParcel(Parcel parcel) {
            Float fValueOf;
            Float fValueOf2;
            Float fValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Float fValueOf4 = null;
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() == 0) {
                fValueOf2 = null;
            } else {
                fValueOf2 = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() == 0) {
                fValueOf3 = null;
            } else {
                fValueOf3 = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() != 0) {
                fValueOf4 = Float.valueOf(parcel.readFloat());
            }
            return new CanvasParam(fValueOf, fValueOf2, fValueOf3, fValueOf4);
        }
    };

    @SerializedName("rotation")
    public Float rotation;

    @SerializedName("scale_factor")
    public Float scaleFactor;

    @SerializedName("transform_x")
    public Float transformX;

    @SerializedName("transform_y")
    public Float transformY;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Float f = this.scaleFactor;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        Float f2 = this.transformX;
        if (f2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f2.floatValue());
        }
        Float f3 = this.transformY;
        if (f3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f3.floatValue());
        }
        Float f4 = this.rotation;
        if (f4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f4.floatValue());
        }
    }

    public final Float getRotation() {
        return this.rotation;
    }

    public final Float getScaleFactor() {
        return this.scaleFactor;
    }

    public final Float getTransformX() {
        return this.transformX;
    }

    public final Float getTransformY() {
        return this.transformY;
    }

    public CanvasParam() {
        this(null, null, null, null);
    }

    public final void setRotation(Float f) {
        this.rotation = f;
    }

    public final void setScaleFactor(Float f) {
        this.scaleFactor = f;
    }

    public final void setTransformX(Float f) {
        this.transformX = f;
    }

    public final void setTransformY(Float f) {
        this.transformY = f;
    }

    public CanvasParam(Float f, Float f2, Float f3, Float f4) {
        this.scaleFactor = f;
        this.transformX = f2;
        this.transformY = f3;
        this.rotation = f4;
    }
}
