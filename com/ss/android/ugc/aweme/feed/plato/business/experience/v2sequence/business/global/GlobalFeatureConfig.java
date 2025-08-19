package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GlobalFeatureConfig {
    public final Set<String> features;
    public final Set<String> pathStr;
    public final String sequenceName;

    public final GlobalFeatureConfig copy(String str, Set<String> set, Set<String> set2) {
        return new GlobalFeatureConfig(str, set, set2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GlobalFeatureConfig)) {
            return false;
        }
        GlobalFeatureConfig globalFeatureConfig = (GlobalFeatureConfig) obj;
        return Intrinsics.areEqual(this.sequenceName, globalFeatureConfig.sequenceName) && Intrinsics.areEqual(this.features, globalFeatureConfig.features) && Intrinsics.areEqual(this.pathStr, globalFeatureConfig.pathStr);
    }

    public int hashCode() {
        String str = this.sequenceName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Set<String> set = this.features;
        int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
        Set<String> set2 = this.pathStr;
        return iHashCode2 + (set2 != null ? set2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GlobalFeatureConfig(sequenceName=");
        sb.append(this.sequenceName);
        sb.append(", features=");
        sb.append(this.features);
        sb.append(", pathStr=");
        sb.append(this.pathStr);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> getFeatures() {
        return this.features;
    }

    public final Set<String> getPathStr() {
        return this.pathStr;
    }

    public final String getSequenceName() {
        return this.sequenceName;
    }

    public GlobalFeatureConfig(String str, Set<String> set, Set<String> set2) {
        this.sequenceName = str;
        this.features = set;
        this.pathStr = set2;
    }
}
