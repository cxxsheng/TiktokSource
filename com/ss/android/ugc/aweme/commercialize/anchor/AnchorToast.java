package com.ss.android.ugc.aweme.commercialize.anchor;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorToast;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AnchorToast implements Parcelable {
    public static final Parcelable.Creator<AnchorToast> CREATOR = new Parcelable.Creator<AnchorToast>() { // from class: X.0zxp
        @Override // android.os.Parcelable.Creator
        public final AnchorToast[] newArray(int i) {
            return new AnchorToast[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AnchorToast createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AnchorToast(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("text")
    public final String a;

    @SerializedName("url")
    public final String b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorToast)) {
            return false;
        }
        AnchorToast anchorToast = (AnchorToast) obj;
        return Intrinsics.areEqual(this.a, anchorToast.a) && Intrinsics.areEqual(this.b, anchorToast.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorToast(text=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
    }

    public final String LIZ() {
        return this.a;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public AnchorToast() {
        this(null, null);
    }

    public AnchorToast(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
