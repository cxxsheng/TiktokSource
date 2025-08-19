package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Stat {

    @SerializedName("name")
    public String name;

    @SerializedName("schema")
    public String scheme;

    @SerializedName("stats_detail")
    public List<StatText> statDetails;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Stat)) {
            return false;
        }
        Stat stat = (Stat) obj;
        return Intrinsics.areEqual(this.name, stat.name) && Intrinsics.areEqual(this.scheme, stat.scheme) && Intrinsics.areEqual(this.statDetails, stat.statDetails);
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.scheme;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<StatText> list = this.statDetails;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Stat(name=");
        sb.append(this.name);
        sb.append(", scheme=");
        sb.append(this.scheme);
        sb.append(", statDetails=");
        sb.append(this.statDetails);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public Stat() {
        this("", "", null);
    }

    public Stat(String str, String str2, List<StatText> list) {
        this.name = str;
        this.scheme = str2;
        this.statDetails = list;
    }
}
