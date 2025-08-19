package com.ss.android.ugc.aweme.editSticker.text.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.editSticker.text.bean.NinePatchDiv;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NinePatchDiv implements Serializable, Parcelable {
    public static final Parcelable.Creator<NinePatchDiv> CREATOR = new Parcelable.Creator<NinePatchDiv>() { // from class: X.0vol
        @Override // android.os.Parcelable.Creator
        public final NinePatchDiv[] newArray(int i) {
            return new NinePatchDiv[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NinePatchDiv createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NinePatchDiv(parcel.readInt(), parcel.readInt());
        }
    };
    public final int end;
    public final int start;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.start), Integer.valueOf(this.end)};
    }

    public final NinePatchDiv copy(int i, int i2) {
        return new NinePatchDiv(i, i2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NinePatchDiv) {
            return CheckNpe.checkEqual(((NinePatchDiv) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NinePatchDiv:%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.start);
        dest.writeInt(this.end);
    }

    public final int getEnd() {
        return this.end;
    }

    public final int getStart() {
        return this.start;
    }

    public NinePatchDiv(int i, int i2) {
        this.start = i;
        this.end = i2;
    }
}
