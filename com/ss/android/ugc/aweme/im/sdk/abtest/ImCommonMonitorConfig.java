package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ImCommonMonitorConfig implements Parcelable {
    public static final Parcelable.Creator<ImCommonMonitorConfig> CREATOR = new C445510HSg(ImCommonMonitorConfig.class);

    @SerializedName("enable")
    public final boolean a;

    @SerializedName("rate_map")
    public final ArrayList<EventRateEntry> b;

    public ImCommonMonitorConfig(Parcel parcel) {
        this.a = parcel.readByte() != 0;
        this.b = parcel.readArrayList(ImCommonMonitorConfig.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImCommonMonitorConfig)) {
            return false;
        }
        ImCommonMonitorConfig imCommonMonitorConfig = (ImCommonMonitorConfig) obj;
        return this.a == imCommonMonitorConfig.a && Intrinsics.areEqual(this.b, imCommonMonitorConfig.b);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        ArrayList<EventRateEntry> arrayList = this.b;
        return i + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImCommonMonitorConfig(enable=");
        sb.append(this.a);
        sb.append(", rate_map=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeList(this.b);
    }

    public final boolean LIZ() {
        return this.a;
    }

    public final ArrayList<EventRateEntry> LIZIZ() {
        return this.b;
    }

    public ImCommonMonitorConfig(boolean z, ArrayList<EventRateEntry> arrayList) {
        this.a = z;
        this.b = arrayList;
    }
}
