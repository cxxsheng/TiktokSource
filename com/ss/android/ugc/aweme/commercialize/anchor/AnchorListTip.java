package com.ss.android.ugc.aweme.commercialize.anchor;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListTip;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class AnchorListTip implements Parcelable {
    public static final Parcelable.Creator<AnchorListTip> CREATOR = new Parcelable.Creator<AnchorListTip>() { // from class: X.0xcL
        @Override // android.os.Parcelable.Creator
        public final AnchorListTip[] newArray(int i) {
            return new AnchorListTip[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AnchorListTip createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            return new AnchorListTip(boolValueOf, parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("is_display_tip")
    public final Boolean a;

    @SerializedName("tip_content")
    public final String b;

    @SerializedName("schema")
    public final String c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorListTip)) {
            return false;
        }
        AnchorListTip anchorListTip = (AnchorListTip) obj;
        return Intrinsics.areEqual(this.a, anchorListTip.a) && Intrinsics.areEqual(this.b, anchorListTip.b) && Intrinsics.areEqual(this.c, anchorListTip.c);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorListTip(isDisplayTip=");
        sb.append(this.a);
        sb.append(", tipContent=");
        sb.append(this.b);
        sb.append(", schema=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.a;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
        dest.writeString(this.b);
        dest.writeString(this.c);
    }

    public final String LIZ() {
        return this.c;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public final Boolean LIZJ() {
        return this.a;
    }

    public AnchorListTip() {
        this(Boolean.FALSE, "", "");
    }

    public AnchorListTip(Boolean bool, String str, String str2) {
        this.a = bool;
        this.b = str;
        this.c = str2;
    }
}
