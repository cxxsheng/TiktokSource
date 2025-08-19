package com.ss.android.ugc.aweme.poi.perf;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PoiLynxPreloadUrlConfig implements Parcelable {
    public static final Parcelable.Creator<PoiLynxPreloadUrlConfig> CREATOR = new C445510HSg(PoiLynxPreloadUrlConfig.class);

    @SerializedName("url")
    public final String a;

    @SerializedName("load_type")
    public final int b;

    @SerializedName("applicable_scene")
    public final int c;

    @SerializedName("dito_tag")
    public final String d;

    @SerializedName("load_async")
    public final boolean e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiLynxPreloadUrlConfig)) {
            return false;
        }
        PoiLynxPreloadUrlConfig poiLynxPreloadUrlConfig = (PoiLynxPreloadUrlConfig) obj;
        return Intrinsics.areEqual(this.a, poiLynxPreloadUrlConfig.a) && this.b == poiLynxPreloadUrlConfig.b && this.c == poiLynxPreloadUrlConfig.c && Intrinsics.areEqual(this.d, poiLynxPreloadUrlConfig.d) && this.e == poiLynxPreloadUrlConfig.e;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.b) * 31) + this.c) * 31;
        String str2 = this.d;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.e ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiLynxPreloadUrlConfig(url=");
        sb.append(this.a);
        sb.append(", loadType=");
        sb.append(this.b);
        sb.append(", applicableScene=");
        sb.append(this.c);
        sb.append(", ditoTag=");
        sb.append(this.d);
        sb.append(", loadAsync=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeString(this.d);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
    }

    public final int LIZ() {
        return this.c;
    }

    public final String LIZIZ() {
        return this.d;
    }

    public final boolean LIZJ() {
        return this.e;
    }

    public final int LIZLLL() {
        return this.b;
    }

    public final String LJ() {
        return this.a;
    }

    public PoiLynxPreloadUrlConfig() {
        this(null, 0, 0, null, false);
    }

    public PoiLynxPreloadUrlConfig(Parcel parcel) {
        boolean z;
        this(null, 0, 0, null, false);
        this.a = parcel.readString();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
    }

    public PoiLynxPreloadUrlConfig(String str, int i, int i2, String str2, boolean z) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
        this.e = z;
    }
}
