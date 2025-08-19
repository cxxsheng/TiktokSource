package com.ss.android.ugc.cut_ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.CutSourceType;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CutSource implements Parcelable {
    public static final Parcelable.Creator<CutSource> CREATOR = new Parcelable.Creator<CutSource>() { // from class: X.0eYh
        @Override // android.os.Parcelable.Creator
        public final CutSource[] newArray(int i) {
            return new CutSource[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CutSource createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CutSource(parcel.readString(), CutSourceType.CREATOR.createFromParcel(parcel));
        }
    };
    public final String a;
    public final CutSourceType b;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CutSource) {
            return CheckNpe.checkEqual(((CutSource) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CutSource:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.a);
        this.b.writeToParcel(out, i);
    }

    public CutSource(String value, CutSourceType type) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = value;
        this.b = type;
    }
}
