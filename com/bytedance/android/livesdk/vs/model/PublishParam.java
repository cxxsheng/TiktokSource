package com.bytedance.android.livesdk.vs.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdk.vs.model.PublishParam;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PublishParam implements Parcelable {
    public static final Parcelable.Creator<PublishParam> CREATOR = new Parcelable.Creator<PublishParam>() { // from class: X.0s5x
        @Override // android.os.Parcelable.Creator
        public final PublishParam[] newArray(int i) {
            return new PublishParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PublishParam(parcel.readString(), parcel.readString(), parcel.readInt());
        }
    };
    public final String a;
    public final String b;
    public final int c;

    /* JADX WARN: Illegal instructions before constructor call */
    public PublishParam() {
        String str = null;
        this(str, str, 7, 0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, Integer.valueOf(this.c)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PublishParam) {
            return CheckNpe.checkEqual(((PublishParam) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishParam:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeInt(this.c);
    }

    public PublishParam(String shareFromKey, String shareFromType, int i) {
        Intrinsics.checkNotNullParameter(shareFromKey, "shareFromKey");
        Intrinsics.checkNotNullParameter(shareFromType, "shareFromType");
        this.a = shareFromKey;
        this.b = shareFromType;
        this.c = i;
    }

    public /* synthetic */ PublishParam(String str, String str2, int i, int i2) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, 0);
    }
}
