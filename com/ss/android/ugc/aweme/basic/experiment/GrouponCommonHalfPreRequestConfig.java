package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class GrouponCommonHalfPreRequestConfig {

    @SerializedName("append_param")
    public final Map<String, String> appendParam;

    @SerializedName("jump_keep_empty_query")
    public final boolean jumpKeepEmptyQuery;

    @SerializedName("matcher")
    public final Map<String, String> matcher;

    public final GrouponCommonHalfPreRequestConfig copy(Map<String, String> map, boolean z, Map<String, String> map2) {
        return new GrouponCommonHalfPreRequestConfig(map, z, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GrouponCommonHalfPreRequestConfig)) {
            return false;
        }
        GrouponCommonHalfPreRequestConfig grouponCommonHalfPreRequestConfig = (GrouponCommonHalfPreRequestConfig) obj;
        return Intrinsics.areEqual(this.matcher, grouponCommonHalfPreRequestConfig.matcher) && this.jumpKeepEmptyQuery == grouponCommonHalfPreRequestConfig.jumpKeepEmptyQuery && Intrinsics.areEqual(this.appendParam, grouponCommonHalfPreRequestConfig.appendParam);
    }

    public int hashCode() {
        Map<String, String> map = this.matcher;
        int iHashCode = (((map == null ? 0 : map.hashCode()) * 31) + (this.jumpKeepEmptyQuery ? 1231 : 1237)) * 31;
        Map<String, String> map2 = this.appendParam;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponCommonHalfPreRequestConfig(matcher=");
        sb.append(this.matcher);
        sb.append(", jumpKeepEmptyQuery=");
        sb.append(this.jumpKeepEmptyQuery);
        sb.append(", appendParam=");
        sb.append(this.appendParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getAppendParam() {
        return this.appendParam;
    }

    public final boolean getJumpKeepEmptyQuery() {
        return this.jumpKeepEmptyQuery;
    }

    public final Map<String, String> getMatcher() {
        return this.matcher;
    }

    public GrouponCommonHalfPreRequestConfig() {
        this(null, false, null);
    }

    public GrouponCommonHalfPreRequestConfig(Map<String, String> map, boolean z, Map<String, String> map2) {
        this.matcher = map;
        this.jumpKeepEmptyQuery = z;
        this.appendParam = map2;
    }
}
