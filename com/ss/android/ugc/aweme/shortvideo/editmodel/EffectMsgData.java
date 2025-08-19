package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EffectMsgData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EffectMsgData implements Parcelable, Serializable {
    public static final Parcelable.Creator<EffectMsgData> CREATOR = new Parcelable.Creator<EffectMsgData>() { // from class: X.0GJN
        @Override // android.os.Parcelable.Creator
        public final EffectMsgData[] newArray(int i) {
            return new EffectMsgData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EffectMsgData createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            return new EffectMsgData(z, z2);
        }
    };

    @SerializedName("need_media_extra")
    public boolean needMediaExtra;

    @SerializedName("need_output_extra")
    public boolean needOutPut;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.needMediaExtra), Boolean.valueOf(this.needOutPut)};
    }

    public final EffectMsgData copy(boolean z, boolean z2) {
        return new EffectMsgData(z, z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EffectMsgData) {
            return CheckNpe.checkEqual(((EffectMsgData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EffectMsgData:%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.needMediaExtra ? 1 : 0);
        dest.writeInt(this.needOutPut ? 1 : 0);
    }

    public final boolean getNeedMediaExtra() {
        return this.needMediaExtra;
    }

    public final boolean getNeedOutPut() {
        return this.needOutPut;
    }

    public EffectMsgData() {
        this(false, false);
    }

    public final void setNeedMediaExtra(boolean z) {
        this.needMediaExtra = z;
    }

    public final void setNeedOutPut(boolean z) {
        this.needOutPut = z;
    }

    public EffectMsgData(boolean z, boolean z2) {
        this.needMediaExtra = z;
        this.needOutPut = z2;
    }
}
