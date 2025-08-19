package com.ss.android.ugc.aweme.tablandback;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class BackComponentConfig implements Parcelable {
    public static final Parcelable.Creator<BackComponentConfig> CREATOR = new C445510HSg(BackComponentConfig.class);

    @SerializedName("auto_fold_time")
    public final int a;

    @SerializedName("auto_dismiss_time")
    public final int b;

    @SerializedName("unsupported_tab_list")
    public final List<String> c;

    @SerializedName("bottom_offset")
    public final Map<String, Integer> d;

    @SerializedName("show_text")
    public final Map<String, String> e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackComponentConfig)) {
            return false;
        }
        BackComponentConfig backComponentConfig = (BackComponentConfig) obj;
        return this.a == backComponentConfig.a && this.b == backComponentConfig.b && Intrinsics.areEqual(this.c, backComponentConfig.c) && Intrinsics.areEqual(this.d, backComponentConfig.d) && Intrinsics.areEqual(this.e, backComponentConfig.e);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        List<String> list = this.c;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Integer> map = this.d;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.e;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackComponentConfig(autoFoldTime=");
        sb.append(this.a);
        sb.append(", autoCloseTime=");
        sb.append(this.b);
        sb.append(", unSupportedTabList=");
        sb.append(this.c);
        sb.append(", bottomMarginMap=");
        sb.append(this.d);
        sb.append(", titleMap=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeStringList(this.c);
        parcel.writeMap(this.d);
        parcel.writeMap(this.e);
    }

    public final int LIZ() {
        return this.b;
    }

    public final int LIZIZ() {
        return this.a;
    }

    public final Map<String, Integer> LIZJ() {
        return this.d;
    }

    public final Map<String, String> LIZLLL() {
        return this.e;
    }

    public final List<String> LJ() {
        return this.c;
    }

    public BackComponentConfig() {
        this(5, 120, CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    public BackComponentConfig(Parcel parcel) {
        this(5, 120, CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.createStringArrayList();
        this.d = parcel.readHashMap(BackComponentConfig.class.getClassLoader());
        this.e = parcel.readHashMap(BackComponentConfig.class.getClassLoader());
    }

    public BackComponentConfig(int i, int i2, List<String> list, Map<String, Integer> map, Map<String, String> map2) {
        this.a = i;
        this.b = i2;
        this.c = list;
        this.d = map;
        this.e = map2;
    }
}
