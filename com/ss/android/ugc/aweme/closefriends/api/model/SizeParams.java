package com.ss.android.ugc.aweme.closefriends.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.closefriends.api.model.SizeParams;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SizeParams implements Parcelable {
    public static final Parcelable.Creator<SizeParams> CREATOR = new Parcelable.Creator<SizeParams>() { // from class: X.0w4i
        @Override // android.os.Parcelable.Creator
        public final SizeParams[] newArray(int i) {
            return new SizeParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SizeParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SizeParams(parcel.readInt(), parcel.readInt());
        }
    };

    @SerializedName("width")
    public final int a;

    @SerializedName("height")
    public final int b;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SizeParams) {
            return CheckNpe.checkEqual(((SizeParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SizeParams:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
    }

    public final int getHeight() {
        return this.b;
    }

    public final int getWidth() {
        return this.a;
    }

    public SizeParams() {
        this(1080, 1440);
    }

    public SizeParams(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
