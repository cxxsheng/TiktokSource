package com.ss.android.ugc.aweme.discover.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SubChallenge implements Parcelable, Serializable {
    public static final Parcelable.Creator<SubChallenge> CREATOR = new Creator();

    @SerializedName("desc")
    public final String desc;

    @SerializedName("id")
    public final String id;

    @SerializedName("is_commerce")
    public final boolean isCommerce;

    @SerializedName("name")
    public final String name;

    public final SubChallenge copy(String str, String str2, String str3, boolean z) {
        return new SubChallenge(str, str2, str3, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubChallenge)) {
            return false;
        }
        SubChallenge subChallenge = (SubChallenge) obj;
        return Intrinsics.areEqual(this.id, subChallenge.id) && Intrinsics.areEqual(this.name, subChallenge.name) && Intrinsics.areEqual(this.desc, subChallenge.desc) && this.isCommerce == subChallenge.isCommerce;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.desc;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.isCommerce ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubChallenge(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", isCommerce=");
        sb.append(this.isCommerce);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.name);
        dest.writeString(this.desc);
        dest.writeInt(this.isCommerce ? 1 : 0);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isCommerce() {
        return this.isCommerce;
    }

    public SubChallenge() {
        this(null, null, null, false);
    }

    public static final class Creator implements Parcelable.Creator<SubChallenge> {
        @Override // android.os.Parcelable.Creator
        public final SubChallenge[] newArray(int i) {
            return new SubChallenge[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SubChallenge createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new SubChallenge(string, string2, string3, z);
        }
    }

    public SubChallenge(Parcel parcel) {
        boolean z;
        this(null, null, null, false);
        this.id = parcel.readString();
        this.name = parcel.readString();
        this.desc = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isCommerce = z;
    }

    public SubChallenge(String str, String str2, String str3, boolean z) {
        this.id = str;
        this.name = str2;
        this.desc = str3;
        this.isCommerce = z;
    }
}
