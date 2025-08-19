package com.ss.android.ugc.aweme.poi.perf;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PoiLynxPreloadRule implements Parcelable {
    public static final Parcelable.Creator<PoiLynxPreloadRule> CREATOR = new C445510HSg(PoiLynxPreloadRule.class);

    @SerializedName("rule")
    public final String a;

    @SerializedName("pre_load_config")
    public final List<PoiLynxPreloadUrlConfig> b;

    @SerializedName("pre_create_count")
    public final int c;

    @SerializedName("pre_create_async")
    public final boolean d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiLynxPreloadRule)) {
            return false;
        }
        PoiLynxPreloadRule poiLynxPreloadRule = (PoiLynxPreloadRule) obj;
        return Intrinsics.areEqual(this.a, poiLynxPreloadRule.a) && Intrinsics.areEqual(this.b, poiLynxPreloadRule.b) && this.c == poiLynxPreloadRule.c && this.d == poiLynxPreloadRule.d;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<PoiLynxPreloadUrlConfig> list = this.b;
        return ((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.c) * 31) + (this.d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiLynxPreloadRule(rule=");
        sb.append(this.a);
        sb.append(", urls=");
        sb.append(this.b);
        sb.append(", preCreateCount=");
        sb.append(this.c);
        sb.append(", preCreateAsync=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeTypedList(this.b);
        parcel.writeInt(this.c);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
    }

    public final boolean LIZ() {
        return this.d;
    }

    public final int LIZIZ() {
        return this.c;
    }

    public final String LIZJ() {
        return this.a;
    }

    public final List<PoiLynxPreloadUrlConfig> LIZLLL() {
        return this.b;
    }

    public PoiLynxPreloadRule() {
        this(null, null, 3, false);
    }

    public PoiLynxPreloadRule(Parcel parcel) {
        boolean z;
        this(null, null, 3, false);
        this.a = parcel.readString();
        this.b = parcel.createTypedArrayList(PoiLynxPreloadUrlConfig.CREATOR);
        this.c = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
    }

    public PoiLynxPreloadRule(String str, List<PoiLynxPreloadUrlConfig> list, int i, boolean z) {
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = z;
    }
}
