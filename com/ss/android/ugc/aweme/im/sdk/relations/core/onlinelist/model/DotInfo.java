package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DotInfo implements Parcelable {
    public static final Parcelable.Creator<DotInfo> CREATOR = new C445510HSg(DotInfo.class);

    @SerializedName("dot_location")
    public final int a;

    @SerializedName("dot_color")
    public final String b;

    @SerializedName("dot_black_color")
    public final String c;

    @SerializedName("dot_url")
    public final String d;

    @SerializedName("dot_black_url")
    public final String e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DotInfo)) {
            return false;
        }
        DotInfo dotInfo = (DotInfo) obj;
        return this.a == dotInfo.a && Intrinsics.areEqual(this.b, dotInfo.b) && Intrinsics.areEqual(this.c, dotInfo.c) && Intrinsics.areEqual(this.d, dotInfo.d) && Intrinsics.areEqual(this.e, dotInfo.e);
    }

    public final int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DotInfo(dotLocation=");
        sb.append(this.a);
        sb.append(", dotColor=");
        sb.append(this.b);
        sb.append(", dotBlackColor=");
        sb.append(this.c);
        sb.append(", dotUrl=");
        sb.append(this.d);
        sb.append(", dotBlackUrl=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
    }

    public final String LIZ() {
        return this.c;
    }

    public final String LIZIZ() {
        return this.e;
    }

    public final String LIZJ() {
        return this.b;
    }

    public final int LIZLLL() {
        return this.a;
    }

    public final String LJ() {
        return this.d;
    }

    public DotInfo() {
        this(0, null, null, null, null);
    }

    public DotInfo(Parcel parcel) {
        this(0, null, null, null, null);
        this.a = parcel.readInt();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
    }

    public DotInfo(int i, String str, String str2, String str3, String str4) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
    }
}
