package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LogInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LogInfo> CREATOR = new C445510HSg(LogInfo.class);

    @SerializedName("search_params")
    public final Map<String, String> searchParams;

    public LogInfo(Parcel parcel) {
        this.searchParams = parcel.readHashMap(LogInfo.class.getClassLoader());
    }

    public final LogInfo copy(Map<String, String> map) {
        return new LogInfo(map);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LogInfo) && Intrinsics.areEqual(this.searchParams, ((LogInfo) obj).searchParams);
    }

    public int hashCode() {
        Map<String, String> map = this.searchParams;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogInfo(searchParams=");
        sb.append(this.searchParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.searchParams);
    }

    public final Map<String, String> getSearchParams() {
        return this.searchParams;
    }

    public LogInfo(Map<String, String> map) {
        this.searchParams = map;
    }
}
