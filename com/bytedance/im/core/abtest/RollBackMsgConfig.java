package com.bytedance.im.core.abtest;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class RollBackMsgConfig implements Parcelable {
    public static final Parcelable.Creator<RollBackMsgConfig> CREATOR = new C445510HSg(RollBackMsgConfig.class);

    @SerializedName("enable")
    public final boolean a;

    @SerializedName("pull_msg_max_page")
    public final int b;

    @SerializedName("roll_conv_limit")
    public final int c;

    @SerializedName("max_try_limit")
    public final int d;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RollBackMsgConfig) {
            return CheckNpe.checkEqual(((RollBackMsgConfig) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RollBackMsgConfig:%s,%s,%s,%s", LIZLLL());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
    }

    public final boolean LIZ() {
        return this.a;
    }

    public final int LIZIZ() {
        return this.c;
    }

    public final int LIZJ() {
        return this.b;
    }

    public final int LJ() {
        return this.d;
    }

    public RollBackMsgConfig() {
        this(true, 20, 300, 5);
    }

    public RollBackMsgConfig(Parcel parcel) {
        boolean z;
        this(true, 20, 300, 5);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
    }

    public RollBackMsgConfig(boolean z, int i, int i2, int i3) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }
}
