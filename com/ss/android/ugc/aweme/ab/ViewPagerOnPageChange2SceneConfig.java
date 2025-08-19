package com.ss.android.ugc.aweme.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ViewPagerOnPageChange2SceneConfig implements Parcelable {
    public static final Parcelable.Creator<ViewPagerOnPageChange2SceneConfig> CREATOR = new C445510HSg(ViewPagerOnPageChange2SceneConfig.class);

    @SerializedName("enable")
    public final int a;

    @SerializedName("scene_list")
    public final ArrayList<String> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewPagerOnPageChange2SceneConfig)) {
            return false;
        }
        ViewPagerOnPageChange2SceneConfig viewPagerOnPageChange2SceneConfig = (ViewPagerOnPageChange2SceneConfig) obj;
        return this.a == viewPagerOnPageChange2SceneConfig.a && Intrinsics.areEqual(this.b, viewPagerOnPageChange2SceneConfig.b);
    }

    public final int hashCode() {
        int i = this.a * 31;
        ArrayList<String> arrayList = this.b;
        return i + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewPagerOnPageChange2SceneConfig(enable=");
        sb.append(this.a);
        sb.append(", sceneList=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeList(this.b);
    }

    public final int LIZ() {
        return this.a;
    }

    public final ArrayList<String> LIZIZ() {
        return this.b;
    }

    public ViewPagerOnPageChange2SceneConfig() {
        this(1, new ArrayList());
    }

    public ViewPagerOnPageChange2SceneConfig(Parcel parcel) {
        this(1, new ArrayList());
        this.a = parcel.readInt();
        this.b = parcel.readArrayList(ViewPagerOnPageChange2SceneConfig.class.getClassLoader());
    }

    public ViewPagerOnPageChange2SceneConfig(int i, ArrayList<String> arrayList) {
        this.a = i;
        this.b = arrayList;
    }
}
