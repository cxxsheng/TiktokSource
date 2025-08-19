package com.ss.android.ugc.aweme.poi.mob;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiDynamicParamsConfig implements Parcelable {
    public static final Parcelable.Creator<PoiDynamicParamsConfig> CREATOR = new C445510HSg(PoiDynamicParamsConfig.class);

    @SerializedName("disable_dynamic_params")
    public boolean a;

    @SerializedName("dynamic_params_node_tags")
    public List<String> b;

    @SerializedName("params_config")
    public List<SingleParamsConfig> c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiDynamicParamsConfig)) {
            return false;
        }
        PoiDynamicParamsConfig poiDynamicParamsConfig = (PoiDynamicParamsConfig) obj;
        return this.a == poiDynamicParamsConfig.a && Intrinsics.areEqual(this.b, poiDynamicParamsConfig.b) && Intrinsics.areEqual(this.c, poiDynamicParamsConfig.c);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        List<String> list = this.b;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<SingleParamsConfig> list2 = this.c;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiDynamicParamsConfig(disableDynamicParams=");
        sb.append(this.a);
        sb.append(", dynamicParamsNodeTags=");
        sb.append(this.b);
        sb.append(", paramsConfigList=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.b);
        parcel.writeTypedList(this.c);
    }

    public final boolean LIZ() {
        return this.a;
    }

    public final List<String> LIZIZ() {
        return this.b;
    }

    public final List<SingleParamsConfig> LIZJ() {
        return this.c;
    }

    public PoiDynamicParamsConfig() {
        this(false, null, null);
    }

    public PoiDynamicParamsConfig(Parcel parcel) {
        boolean z;
        this(false, null, null);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = parcel.createStringArrayList();
        this.c = parcel.createTypedArrayList(SingleParamsConfig.CREATOR);
    }

    public PoiDynamicParamsConfig(boolean z, List<String> list, List<SingleParamsConfig> list2) {
        this.a = z;
        this.b = list;
        this.c = list2;
    }
}
