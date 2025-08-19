package com.ss.android.ugc.aweme.setting.serverpush.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ChatPermission implements Parcelable {
    public static final Parcelable.Creator<ChatPermission> CREATOR = new Parcelable.Creator<ChatPermission>() { // from class: X.0W2U
        @Override // android.os.Parcelable.Creator
        public final ChatPermission[] newArray(int i) {
            return new ChatPermission[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ChatPermission createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            return new ChatPermission(z, z2, z3, z4, z5);
        }
    };

    @SerializedName("friend")
    public boolean a;

    @SerializedName("follow")
    public boolean b;

    @SerializedName("mayfriend")
    public boolean c;

    @SerializedName("stranger")
    public boolean d;

    @SerializedName("mate")
    public boolean e;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.a), Boolean.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChatPermission) {
            return CheckNpe.checkEqual(((ChatPermission) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatPermission:%s,%s,%s,%s,%s", LIZLLL());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a ? 1 : 0);
        dest.writeInt(this.b ? 1 : 0);
        dest.writeInt(this.c ? 1 : 0);
        dest.writeInt(this.d ? 1 : 0);
        dest.writeInt(this.e ? 1 : 0);
    }

    public final boolean LIZ() {
        return this.b;
    }

    public final boolean LIZIZ() {
        return this.a;
    }

    public final boolean LIZJ() {
        return this.e;
    }

    public final boolean LJ() {
        return this.d;
    }

    public final boolean LJFF() {
        return this.c;
    }

    public ChatPermission() {
        this(false, false, false, false, false);
    }

    public final boolean LJI() {
        if (!this.a && !this.b && !this.c && !this.d && !this.e) {
            return true;
        }
        return false;
    }

    public final void LJII(boolean z) {
        this.b = z;
    }

    public final void LJIIIIZZ(boolean z) {
        this.a = z;
    }

    public final void LJIIIZ(boolean z) {
        this.e = z;
    }

    public final void LJIIJ(boolean z) {
        this.d = z;
    }

    public final void LJIIJJI(boolean z) {
        this.c = z;
    }

    public ChatPermission(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }
}
