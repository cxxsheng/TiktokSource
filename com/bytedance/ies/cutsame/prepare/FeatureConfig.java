package com.bytedance.ies.cutsame.prepare;

import X.C1096930eXg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.cutsame.prepare.FeatureConfig;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FeatureConfig implements Parcelable {
    public static final C1096930eXg CREATOR = new Parcelable.Creator<FeatureConfig>() { // from class: X.0eXg
        @Override // android.os.Parcelable.Creator
        public final FeatureConfig[] newArray(int i) {
            return new FeatureConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FeatureConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new FeatureConfig(parcel);
        }
    };

    @SerializedName("import_fps")
    public final int a;

    @SerializedName("import_resolution_threshold")
    public final int b;

    public final Object[] LIZJ() {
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
        if (obj instanceof FeatureConfig) {
            return CheckNpe.checkEqual(((FeatureConfig) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeatureConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.a;
    }

    public final int LIZIZ() {
        return this.b;
    }

    public FeatureConfig() {
        this(40, 3686400);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeatureConfig(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    public FeatureConfig(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
    }
}
