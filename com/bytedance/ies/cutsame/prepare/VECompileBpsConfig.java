package com.bytedance.ies.cutsame.prepare;

import X.C1096920eXf;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.ViewCompat;
import com.bytedance.ies.cutsame.prepare.VECompileBpsConfig;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class VECompileBpsConfig implements Parcelable {
    public static final C1096920eXf CREATOR = new Parcelable.Creator<VECompileBpsConfig>() { // from class: X.0eXf
        @Override // android.os.Parcelable.Creator
        public final VECompileBpsConfig[] newArray(int i) {
            return new VECompileBpsConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VECompileBpsConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VECompileBpsConfig(parcel);
        }
    };

    @SerializedName("bps_for_1080p")
    public final int a;

    @SerializedName("bps_for_720p")
    public final int b;

    @SerializedName("use_material_bps")
    public final boolean c;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VECompileBpsConfig) {
            return CheckNpe.checkEqual(((VECompileBpsConfig) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VECompileBpsConfig:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.a;
    }

    public final int LIZIZ() {
        return this.b;
    }

    public VECompileBpsConfig() {
        this(ViewCompat.MEASURED_STATE_TOO_SMALL, 10485760, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VECompileBpsConfig(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readByte() == 1);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
        dest.writeByte(this.c ? (byte) 1 : (byte) 0);
    }

    public VECompileBpsConfig(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }
}
