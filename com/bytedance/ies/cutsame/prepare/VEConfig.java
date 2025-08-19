package com.bytedance.ies.cutsame.prepare;

import X.C757780ThF;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.ViewCompat;
import com.bytedance.ies.cutsame.prepare.VEConfig;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class VEConfig implements Parcelable {
    public static final C757780ThF CREATOR = new Parcelable.Creator<VEConfig>() { // from class: X.0ThF
        @Override // android.os.Parcelable.Creator
        public final VEConfig[] newArray(int i) {
            return new VEConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VEConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VEConfig(parcel);
        }
    };

    @SerializedName("hw")
    public final boolean a;

    @SerializedName("fps")
    public final int b;

    @SerializedName("gopSize")
    public final int c;

    @SerializedName("bps_config")
    public final VECompileBpsConfig d;

    @SerializedName("bps")
    public final int e;

    @SerializedName("encodeProfile")
    public final String f;

    @SerializedName("feature_switch")
    public final FeatureConfig g;
    public final Function1<Integer, Integer> h;

    public final Object[] LJII() {
        return new Object[]{Boolean.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), this.d, Integer.valueOf(this.e), this.f, this.g};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VEConfig) {
            return CheckNpe.checkEqual(((VEConfig) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VEConfig:%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final VECompileBpsConfig LIZ() {
        return this.d;
    }

    public final int LIZIZ() {
        return this.e;
    }

    public final String LIZJ() {
        return this.f;
    }

    public final FeatureConfig LIZLLL() {
        return this.g;
    }

    public final int LJ() {
        return this.b;
    }

    public final int LJFF() {
        return this.c;
    }

    public final boolean LJI() {
        return this.a;
    }

    public VEConfig() {
        this(true, 30, 35, new VECompileBpsConfig(ViewCompat.MEASURED_STATE_TOO_SMALL, 10485760, false), 10000000, "high", new FeatureConfig(40, 3686400));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VEConfig(Parcel parcel) {
        boolean z;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (parcel.readByte() == 1) {
            z = true;
        } else {
            z = false;
        }
        int i = parcel.readInt();
        int i2 = parcel.readInt();
        VECompileBpsConfig vECompileBpsConfig = (VECompileBpsConfig) parcel.readParcelable(VECompileBpsConfig.CREATOR.getClass().getClassLoader());
        vECompileBpsConfig = vECompileBpsConfig == null ? new VECompileBpsConfig(ViewCompat.MEASURED_STATE_TOO_SMALL, 10485760, false) : vECompileBpsConfig;
        int i3 = parcel.readInt();
        String string = parcel.readString();
        string = string == null ? "high" : string;
        FeatureConfig featureConfig = (FeatureConfig) parcel.readParcelable(FeatureConfig.CREATOR.getClass().getClassLoader());
        this(z, i, i2, vECompileBpsConfig, i3, string, featureConfig == null ? new FeatureConfig(40, 3686400) : featureConfig);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeByte(this.a ? (byte) 1 : (byte) 0);
        dest.writeInt(this.b);
        dest.writeInt(this.c);
        dest.writeParcelable(this.d, i);
        dest.writeInt(this.e);
        dest.writeString(this.f);
        dest.writeParcelable(this.g, i);
    }

    public VEConfig(boolean z, int i, int i2, VECompileBpsConfig bpsConfig, int i3, String encodeProfile, FeatureConfig featureConfig) {
        Intrinsics.checkNotNullParameter(bpsConfig, "bpsConfig");
        Intrinsics.checkNotNullParameter(encodeProfile, "encodeProfile");
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = bpsConfig;
        this.e = i3;
        this.f = encodeProfile;
        this.g = featureConfig;
        this.h = new ALambdaS909S0100000_25(this, 20);
    }
}
