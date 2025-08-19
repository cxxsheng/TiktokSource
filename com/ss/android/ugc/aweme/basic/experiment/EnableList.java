package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EnableList {

    @SerializedName("enable_list")
    public final Set<Integer> enableList;

    public final EnableList copy(Set<Integer> set) {
        return new EnableList(set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EnableList) && Intrinsics.areEqual(this.enableList, ((EnableList) obj).enableList);
    }

    public int hashCode() {
        Set<Integer> set = this.enableList;
        if (set == null) {
            return 0;
        }
        return set.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnableList(enableList=");
        sb.append(this.enableList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<Integer> getEnableList() {
        return this.enableList;
    }

    public EnableList() {
        this(null);
    }

    public EnableList(Set<Integer> set) {
        this.enableList = set;
    }
}
