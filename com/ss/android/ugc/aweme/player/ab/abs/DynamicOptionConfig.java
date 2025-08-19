package com.ss.android.ugc.aweme.player.ab.abs;

import X.C01GB;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DynamicOptionConfig implements Parcelable {
    public static final Parcelable.Creator<DynamicOptionConfig> CREATOR = new C445510HSg(DynamicOptionConfig.class);

    @SerializedName("dynamic_option_keys")
    public final List<DynamicOptionModel> a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DynamicOptionConfig) && Intrinsics.areEqual(this.a, ((DynamicOptionConfig) obj).a);
    }

    public final int hashCode() {
        List<DynamicOptionModel> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.a);
    }

    public final List<DynamicOptionModel> LIZ() {
        return this.a;
    }

    public DynamicOptionConfig() {
        this((List<DynamicOptionModel>) null);
    }

    public final String toString() {
        int size;
        if (C01GB.LIZ.getValue().booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DynamicOptionConfig(");
            List<DynamicOptionModel> list = this.a;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            sb.append(size);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DynamicOptionConfig(dynamicOptionModelList=");
        sb2.append(this.a);
        sb2.append(')');
        return StringBuilderCache.release(sb2);
    }

    public DynamicOptionConfig(Parcel parcel) {
        this((List<DynamicOptionModel>) null);
        this.a = parcel.createTypedArrayList(DynamicOptionModel.CREATOR);
    }

    public DynamicOptionConfig(List<DynamicOptionModel> list) {
        this.a = list;
    }
}
