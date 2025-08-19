package com.ss.ugc.aweme.creation.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class GestureSupport implements Parcelable, Serializable {
    public static final Parcelable.Creator<GestureSupport> CREATOR = new Parcelable.Creator<GestureSupport>() { // from class: X.0L7l
        @Override // android.os.Parcelable.Creator
        public final GestureSupport[] newArray(int i) {
            return new GestureSupport[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GestureSupport createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Float fValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i = parcel.readInt();
            Float fValueOf2 = null;
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            if (parcel.readInt() != 0) {
                fValueOf2 = Float.valueOf(parcel.readFloat());
            }
            return new GestureSupport(z, z2, z3, z4, i, fValueOf, fValueOf2);
        }
    };

    @SerializedName("finger_count")
    public int fingerCount;

    @SerializedName("pan")
    public boolean pan;

    @SerializedName("pinch")
    public boolean pinch;

    @SerializedName("rotate")
    public boolean rotate;

    @SerializedName("scale_max_limit")
    public Float scaleMaxLimit;

    @SerializedName("scale_min_limit")
    public Float scaleMinLimit;

    @SerializedName("tap")
    public boolean tap;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.tap ? 1 : 0);
        dest.writeInt(this.pan ? 1 : 0);
        dest.writeInt(this.pinch ? 1 : 0);
        dest.writeInt(this.rotate ? 1 : 0);
        dest.writeInt(this.fingerCount);
        Float f = this.scaleMinLimit;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        Float f2 = this.scaleMaxLimit;
        if (f2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f2.floatValue());
        }
    }

    public final int getFingerCount() {
        return this.fingerCount;
    }

    public final boolean getPan() {
        return this.pan;
    }

    public final boolean getPinch() {
        return this.pinch;
    }

    public final boolean getRotate() {
        return this.rotate;
    }

    public final Float getScaleMaxLimit() {
        return this.scaleMaxLimit;
    }

    public final Float getScaleMinLimit() {
        return this.scaleMinLimit;
    }

    public final boolean getTap() {
        return this.tap;
    }

    public GestureSupport() {
        this(true, true, true, true, 1, null, null);
    }

    public final void setFingerCount(int i) {
        this.fingerCount = i;
    }

    public final void setPan(boolean z) {
        this.pan = z;
    }

    public final void setPinch(boolean z) {
        this.pinch = z;
    }

    public final void setRotate(boolean z) {
        this.rotate = z;
    }

    public final void setScaleMaxLimit(Float f) {
        this.scaleMaxLimit = f;
    }

    public final void setScaleMinLimit(Float f) {
        this.scaleMinLimit = f;
    }

    public final void setTap(boolean z) {
        this.tap = z;
    }

    public GestureSupport(boolean z, boolean z2, boolean z3, boolean z4, int i, Float f, Float f2) {
        this.tap = z;
        this.pan = z2;
        this.pinch = z3;
        this.rotate = z4;
        this.fingerCount = i;
        this.scaleMinLimit = f;
        this.scaleMaxLimit = f2;
    }
}
