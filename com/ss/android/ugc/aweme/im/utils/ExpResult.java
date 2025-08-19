package com.ss.android.ugc.aweme.im.utils;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ExpResult implements Parcelable {
    public static final Parcelable.Creator<ExpResult> CREATOR = new C445510HSg(ExpResult.class);

    @SerializedName("result")
    public Map<String, Boolean> a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ExpResult) && Intrinsics.areEqual(this.a, ((ExpResult) obj).a);
    }

    public final int hashCode() {
        Map<String, Boolean> map = this.a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExpResult(expMap=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.a);
    }

    public final Map<String, Boolean> LIZ() {
        return this.a;
    }

    public ExpResult() {
        this((Map<String, Boolean>) null);
    }

    public final void LIZIZ(Map<String, Boolean> map) {
        this.a = map;
    }

    public ExpResult(Map<String, Boolean> map) {
        this.a = map;
    }

    public ExpResult(Parcel parcel) {
        this((Map<String, Boolean>) null);
        this.a = parcel.readHashMap(ExpResult.class.getClassLoader());
    }
}
