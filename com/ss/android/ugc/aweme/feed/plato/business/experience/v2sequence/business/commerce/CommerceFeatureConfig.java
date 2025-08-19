package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.commerce;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommerceFeatureConfig {
    public final Set<String> commerceLogMap;
    public final Set<String> liveFilter;
    public final Set<String> tabFilter;

    public final CommerceFeatureConfig copy(Set<String> set, Set<String> set2, Set<String> commerceLogMap) {
        Intrinsics.checkNotNullParameter(commerceLogMap, "commerceLogMap");
        return new CommerceFeatureConfig(set, set2, commerceLogMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommerceFeatureConfig)) {
            return false;
        }
        CommerceFeatureConfig commerceFeatureConfig = (CommerceFeatureConfig) obj;
        return Intrinsics.areEqual(this.tabFilter, commerceFeatureConfig.tabFilter) && Intrinsics.areEqual(this.liveFilter, commerceFeatureConfig.liveFilter) && Intrinsics.areEqual(this.commerceLogMap, commerceFeatureConfig.commerceLogMap);
    }

    public int hashCode() {
        Set<String> set = this.tabFilter;
        int iHashCode = (set == null ? 0 : set.hashCode()) * 31;
        Set<String> set2 = this.liveFilter;
        return ((iHashCode + (set2 != null ? set2.hashCode() : 0)) * 31) + this.commerceLogMap.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceFeatureConfig(tabFilter=");
        sb.append(this.tabFilter);
        sb.append(", liveFilter=");
        sb.append(this.liveFilter);
        sb.append(", commerceLogMap=");
        sb.append(this.commerceLogMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> getCommerceLogMap() {
        return this.commerceLogMap;
    }

    public final Set<String> getLiveFilter() {
        return this.liveFilter;
    }

    public final Set<String> getTabFilter() {
        return this.tabFilter;
    }

    public CommerceFeatureConfig() {
        this(SetsKt__SetsJVMKt.setOf("homepage_hot"), SetsKt__SetsJVMKt.setOf("homepage_hot"), SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "livesdk_live_show"}));
    }

    public CommerceFeatureConfig(Set<String> set, Set<String> set2, Set<String> commerceLogMap) {
        Intrinsics.checkNotNullParameter(commerceLogMap, "commerceLogMap");
        this.tabFilter = set;
        this.liveFilter = set2;
        this.commerceLogMap = commerceLogMap;
    }
}
