package com.ss.android.ugc.aweme.poi.perf;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiRenderTaskConfig implements Parcelable {
    public static final Parcelable.Creator<PoiRenderTaskConfig> CREATOR = new C445510HSg(PoiRenderTaskConfig.class);

    @SerializedName("lv1")
    public final List<String> a;

    @SerializedName("lv2")
    public final List<String> b;

    @SerializedName("lv3")
    public final List<String> c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiRenderTaskConfig)) {
            return false;
        }
        PoiRenderTaskConfig poiRenderTaskConfig = (PoiRenderTaskConfig) obj;
        return Intrinsics.areEqual(this.a, poiRenderTaskConfig.a) && Intrinsics.areEqual(this.b, poiRenderTaskConfig.b) && Intrinsics.areEqual(this.c, poiRenderTaskConfig.c);
    }

    public final int hashCode() {
        List<String> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.c;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRenderTaskConfig(lv1TaskList=");
        sb.append(this.a);
        sb.append(", lv2TaskList=");
        sb.append(this.b);
        sb.append(", lv3TaskList=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.a);
        parcel.writeStringList(this.b);
        parcel.writeStringList(this.c);
    }

    public final List<String> LIZ() {
        return this.a;
    }

    public final List<String> LIZIZ() {
        return this.b;
    }

    public final List<String> LIZJ() {
        return this.c;
    }

    public PoiRenderTaskConfig() {
        this(null, null, null);
    }

    public PoiRenderTaskConfig(Parcel parcel) {
        this(null, null, null);
        this.a = parcel.createStringArrayList();
        this.b = parcel.createStringArrayList();
        this.c = parcel.createStringArrayList();
    }

    public PoiRenderTaskConfig(List<String> list, List<String> list2, List<String> list3) {
        this.a = list;
        this.b = list2;
        this.c = list3;
    }
}
