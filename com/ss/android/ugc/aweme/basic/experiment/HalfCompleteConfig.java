package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class HalfCompleteConfig {

    @SerializedName("config")
    public final List<ItemConfig> configs;

    public final HalfCompleteConfig copy(List<ItemConfig> list) {
        return new HalfCompleteConfig(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HalfCompleteConfig) && Intrinsics.areEqual(this.configs, ((HalfCompleteConfig) obj).configs);
    }

    public int hashCode() {
        List<ItemConfig> list = this.configs;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HalfCompleteConfig(configs=");
        sb.append(this.configs);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ItemConfig> getConfigs() {
        return this.configs;
    }

    public HalfCompleteConfig() {
        this(CollectionsKt__CollectionsJVMKt.listOf(new ItemConfig("top_util_card", 15, 8, 8)));
    }

    public HalfCompleteConfig(List<ItemConfig> list) {
        this.configs = list;
    }
}
