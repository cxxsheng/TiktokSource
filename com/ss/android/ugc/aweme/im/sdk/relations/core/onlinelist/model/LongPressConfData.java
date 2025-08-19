package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LongPressConfData implements Parcelable {
    public static final Parcelable.Creator<LongPressConfData> CREATOR = new C445510HSg(LongPressConfData.class);

    @SerializedName("display_name")
    public final String a;

    @SerializedName("icon_url")
    public final String b;

    @SerializedName("icon_url_dark")
    public final String c;

    @SerializedName("schema")
    public String d;

    @SerializedName("type")
    public final int e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongPressConfData)) {
            return false;
        }
        LongPressConfData longPressConfData = (LongPressConfData) obj;
        return Intrinsics.areEqual(this.a, longPressConfData.a) && Intrinsics.areEqual(this.b, longPressConfData.b) && Intrinsics.areEqual(this.c, longPressConfData.c) && Intrinsics.areEqual(this.d, longPressConfData.d) && this.e == longPressConfData.e;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongPressConfData(displayName=");
        sb.append(this.a);
        sb.append(", btnIconUrl=");
        sb.append(this.b);
        sb.append(", btnIconUrlDark=");
        sb.append(this.c);
        sb.append(", schema=");
        sb.append(this.d);
        sb.append(", type=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeInt(this.e);
    }

    public final String LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.c;
    }

    public final String LIZJ() {
        return this.a;
    }

    public final String LIZLLL() {
        return this.d;
    }

    public final int LJ() {
        return this.e;
    }

    public LongPressConfData() {
        this(null, null, null, null, 0);
    }

    public final void LJFF(String str) {
        this.d = str;
    }

    public LongPressConfData(Parcel parcel) {
        this(null, null, null, null, 0);
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readInt();
    }

    public LongPressConfData(String str, String str2, String str3, String str4, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
    }
}
