package com.ss.android.ugc.aweme.xray.frame.face_detect;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.xray.frame.face_detect.PointF;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PointF implements Parcelable, Serializable {
    public static final Parcelable.Creator<PointF> CREATOR = new Parcelable.Creator<PointF>() { // from class: X.0eYH
        @Override // android.os.Parcelable.Creator
        public final PointF[] newArray(int i) {
            return new PointF[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PointF createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PointF(parcel.readFloat(), parcel.readFloat());
        }
    };

    @SerializedName("x")
    public final float x;

    @SerializedName("y")
    public final float y;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.x), Float.valueOf(this.y)};
    }

    public final PointF copy(float f, float f2) {
        return new PointF(f, f2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PointF) {
            return CheckNpe.checkEqual(((PointF) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PointF:%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeFloat(this.x);
        dest.writeFloat(this.y);
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public PointF(float f, float f2) {
        this.x = f;
        this.y = f2;
    }
}
