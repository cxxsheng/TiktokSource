package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class GrouponCacheEnableConfig {

    @SerializedName("common_param")
    public final Map<String, String> commonParam;

    @SerializedName("enable_list")
    public final List<Item> enableList;

    public final GrouponCacheEnableConfig copy(Map<String, String> map, List<Item> list) {
        return new GrouponCacheEnableConfig(map, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GrouponCacheEnableConfig)) {
            return false;
        }
        GrouponCacheEnableConfig grouponCacheEnableConfig = (GrouponCacheEnableConfig) obj;
        return Intrinsics.areEqual(this.commonParam, grouponCacheEnableConfig.commonParam) && Intrinsics.areEqual(this.enableList, grouponCacheEnableConfig.enableList);
    }

    public int hashCode() {
        Map<String, String> map = this.commonParam;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<Item> list = this.enableList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponCacheEnableConfig(commonParam=");
        sb.append(this.commonParam);
        sb.append(", enableList=");
        sb.append(this.enableList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getCommonParam() {
        return this.commonParam;
    }

    public final List<Item> getEnableList() {
        return this.enableList;
    }

    public GrouponCacheEnableConfig() {
        this(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_type_opt", "lite_page")), CollectionsKt__CollectionsKt.emptyList());
    }

    public GrouponCacheEnableConfig(Map<String, String> map, List<Item> list) {
        this.commonParam = map;
        this.enableList = list;
    }
}
