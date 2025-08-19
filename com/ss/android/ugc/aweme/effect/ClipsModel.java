package com.ss.android.ugc.aweme.effect;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.effect.ClipsModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ClipsModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<ClipsModel> CREATOR = new Parcelable.Creator<ClipsModel>() { // from class: X.0FtL
        @Override // android.os.Parcelable.Creator
        public final ClipsModel[] newArray(int i) {
            return new ClipsModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ClipsModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            double d = parcel.readDouble();
            double d2 = parcel.readDouble();
            float f = parcel.readFloat();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(Float.valueOf(parcel.readFloat()));
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(Float.valueOf(parcel.readFloat()));
            }
            return new ClipsModel(d, d2, f, arrayList, arrayList2);
        }
    };

    @SerializedName("duration")
    public final float duration;

    @SerializedName("i")
    public final double i;

    @SerializedName("o")
    public final double o;

    @SerializedName("xPoints")
    public final List<Float> xPoints;

    @SerializedName("yPoints")
    public final List<Float> yPoints;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.i), Double.valueOf(this.o), Float.valueOf(this.duration), this.xPoints, this.yPoints};
    }

    public final ClipsModel copy(double d, double d2, float f, List<Float> xPoints, List<Float> yPoints) {
        Intrinsics.checkNotNullParameter(xPoints, "xPoints");
        Intrinsics.checkNotNullParameter(yPoints, "yPoints");
        return new ClipsModel(d, d2, f, xPoints, yPoints);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClipsModel) {
            return CheckNpe.checkEqual(((ClipsModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ClipsModel:%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeDouble(this.i);
        dest.writeDouble(this.o);
        dest.writeFloat(this.duration);
        List<Float> list = this.xPoints;
        dest.writeInt(list.size());
        Iterator<Float> it = list.iterator();
        while (it.hasNext()) {
            dest.writeFloat(it.next().floatValue());
        }
        List<Float> list2 = this.yPoints;
        dest.writeInt(list2.size());
        Iterator<Float> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeFloat(it2.next().floatValue());
        }
    }

    public final float getDuration() {
        return this.duration;
    }

    public final double getI() {
        return this.i;
    }

    public final double getO() {
        return this.o;
    }

    public final List<Float> getXPoints() {
        return this.xPoints;
    }

    public final List<Float> getYPoints() {
        return this.yPoints;
    }

    public ClipsModel(double d, double d2, float f, List<Float> xPoints, List<Float> yPoints) {
        Intrinsics.checkNotNullParameter(xPoints, "xPoints");
        Intrinsics.checkNotNullParameter(yPoints, "yPoints");
        this.i = d;
        this.o = d2;
        this.duration = f;
        this.xPoints = xPoints;
        this.yPoints = yPoints;
    }
}
