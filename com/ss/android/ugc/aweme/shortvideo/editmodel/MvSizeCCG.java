package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvSizeCCG;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class MvSizeCCG implements Parcelable, Serializable {
    public static final Parcelable.Creator<MvSizeCCG> CREATOR = new Parcelable.Creator<MvSizeCCG>() { // from class: X.0TlE
        @Override // android.os.Parcelable.Creator
        public final MvSizeCCG[] newArray(int i) {
            return new MvSizeCCG[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MvSizeCCG createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MvSizeCCG(parcel.readInt(), parcel.readInt(), parcel.readFloat());
        }
    };

    @SerializedName("height")
    public int height;

    @SerializedName("ratio")
    public float ratio;

    @SerializedName("width")
    public int width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.height), Integer.valueOf(this.width), Float.valueOf(this.ratio)};
    }

    public final MvSizeCCG copy(int i, int i2, float f) {
        return new MvSizeCCG(i, i2, f);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MvSizeCCG) {
            return CheckNpe.checkEqual(((MvSizeCCG) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MvSizeCCG:%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.height);
        dest.writeInt(this.width);
        dest.writeFloat(this.ratio);
    }

    public final int getHeight() {
        return this.height;
    }

    public final float getRatio() {
        return this.ratio;
    }

    public final int getWidth() {
        return this.width;
    }

    public MvSizeCCG() {
        this(0, 0, 0.0f);
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setRatio(float f) {
        this.ratio = f;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public MvSizeCCG(int i, int i2, float f) {
        this.height = i;
        this.width = i2;
        this.ratio = f;
    }
}
