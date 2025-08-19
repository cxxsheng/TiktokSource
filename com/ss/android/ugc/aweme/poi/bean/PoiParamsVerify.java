package com.ss.android.ugc.aweme.poi.bean;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PoiParamsVerify implements Parcelable {
    public static final Parcelable.Creator<PoiParamsVerify> CREATOR = new C445510HSg(PoiParamsVerify.class);

    @SerializedName("switch")
    public final int a;

    @SerializedName("download_url")
    public final String b;

    @SerializedName("version")
    public final String c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiParamsVerify)) {
            return false;
        }
        PoiParamsVerify poiParamsVerify = (PoiParamsVerify) obj;
        return this.a == poiParamsVerify.a && Intrinsics.areEqual(this.b, poiParamsVerify.b) && Intrinsics.areEqual(this.c, poiParamsVerify.c);
    }

    public final int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiParamsVerify(switch=");
        sb.append(this.a);
        sb.append(", downloadUrl=");
        sb.append(this.b);
        sb.append(", version=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
    }

    public final String LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.c;
    }

    public PoiParamsVerify() {
        this(0, "", "");
    }

    public PoiParamsVerify(Parcel parcel) {
        this(0, "", "");
        this.a = parcel.readInt();
        this.b = parcel.readString();
        this.c = parcel.readString();
    }

    public PoiParamsVerify(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }
}
