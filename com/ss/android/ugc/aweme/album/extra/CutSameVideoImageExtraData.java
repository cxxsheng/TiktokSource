package com.ss.android.ugc.aweme.album.extra;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CutSameVideoImageExtraData implements Parcelable {
    public static final Parcelable.Creator<CutSameVideoImageExtraData> CREATOR = new Parcelable.Creator<CutSameVideoImageExtraData>() { // from class: X.0QPv
        @Override // android.os.Parcelable.Creator
        public final CutSameVideoImageExtraData[] newArray(int i) {
            return new CutSameVideoImageExtraData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CutSameVideoImageExtraData createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            return new CutSameVideoImageExtraData(j, string, string2, z, z2);
        }
    };
    public final long a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;

    /* JADX WARN: Illegal instructions before constructor call */
    public CutSameVideoImageExtraData() {
        String str = null;
        boolean z = false;
        this(str, z, 0L, str, z, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.a), this.b, this.c, Boolean.valueOf(this.d), Boolean.valueOf(this.e)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CutSameVideoImageExtraData) {
            return CheckNpe.checkEqual(((CutSameVideoImageExtraData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CutSameVideoImageExtraData:%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeInt(this.d ? 1 : 0);
        dest.writeInt(this.e ? 1 : 0);
    }

    public CutSameVideoImageExtraData(long j, String gamePlayAlgorithm, String hintString, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(gamePlayAlgorithm, "gamePlayAlgorithm");
        Intrinsics.checkNotNullParameter(hintString, "hintString");
        this.a = j;
        this.b = gamePlayAlgorithm;
        this.c = hintString;
        this.d = z;
        this.e = z2;
    }

    public /* synthetic */ CutSameVideoImageExtraData(String str, boolean z, long j, String str2, boolean z2, int i) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) == 0 ? str2 : "", (i & 8) != 0 ? true : z, (i & 16) != 0 ? false : z2);
    }
}
