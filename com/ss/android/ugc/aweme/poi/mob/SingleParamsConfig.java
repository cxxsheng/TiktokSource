package com.ss.android.ugc.aweme.poi.mob;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SingleParamsConfig implements Parcelable {
    public static final Parcelable.Creator<SingleParamsConfig> CREATOR = new C445510HSg(SingleParamsConfig.class);

    @SerializedName("param_name")
    public String a;

    @SerializedName("disable_params")
    public boolean b;

    @SerializedName("dynamic_pool_priority")
    public int c;

    @SerializedName("session_priority")
    public int d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleParamsConfig)) {
            return false;
        }
        SingleParamsConfig singleParamsConfig = (SingleParamsConfig) obj;
        return Intrinsics.areEqual(this.a, singleParamsConfig.a) && this.b == singleParamsConfig.b && this.c == singleParamsConfig.c && this.d == singleParamsConfig.d;
    }

    public final int hashCode() {
        String str = this.a;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + (this.b ? 1231 : 1237)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleParamsConfig(paramName=");
        sb.append(this.a);
        sb.append(", disableParams=");
        sb.append(this.b);
        sb.append(", dynamicPoolPriority=");
        sb.append(this.c);
        sb.append(", sessionPriority=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
    }

    public final boolean LIZ() {
        return this.b;
    }

    public final int LIZIZ() {
        return this.c;
    }

    public final String LIZJ() {
        return this.a;
    }

    public final int LIZLLL() {
        return this.d;
    }

    public SingleParamsConfig() {
        this("", false, 0, 0);
    }

    public SingleParamsConfig(Parcel parcel) {
        boolean z;
        this("", false, 0, 0);
        this.a = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        this.c = parcel.readInt();
        this.d = parcel.readInt();
    }

    public SingleParamsConfig(String str, boolean z, int i, int i2) {
        this.a = str;
        this.b = z;
        this.c = i;
        this.d = i2;
    }
}
