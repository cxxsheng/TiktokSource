package com.ss.android.ugc.cut_ui.player;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.cut_ui.player.CutSameVideoConfig;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CutSameVideoConfig implements Parcelable {
    public static final Parcelable.Creator<CutSameVideoConfig> CREATOR = new Parcelable.Creator<CutSameVideoConfig>() { // from class: X.0Fgq
        @Override // android.os.Parcelable.Creator
        public final CutSameVideoConfig[] newArray(int i) {
            return new CutSameVideoConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CutSameVideoConfig createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new CutSameVideoConfig(i, string, z);
        }
    };
    public final int a;
    public final String b;
    public final boolean c;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a), this.b, Boolean.valueOf(this.c)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CutSameVideoConfig) {
            return CheckNpe.checkEqual(((CutSameVideoConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CutSameVideoConfig:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.a);
        out.writeString(this.b);
        out.writeInt(this.c ? 1 : 0);
    }

    public CutSameVideoConfig(int i, String bitRateJsonStr, boolean z) {
        Intrinsics.checkNotNullParameter(bitRateJsonStr, "bitRateJsonStr");
        this.a = i;
        this.b = bitRateJsonStr;
        this.c = z;
    }
}
