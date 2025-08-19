package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GlobalFeatureConfigMap {
    public final Map<String, GlobalFeatureConfig> configMap;

    private Object[] getObjects() {
        return new Object[]{this.configMap};
    }

    public final GlobalFeatureConfigMap copy(Map<String, GlobalFeatureConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        return new GlobalFeatureConfigMap(configMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GlobalFeatureConfigMap) {
            return CheckNpe.checkEqual(((GlobalFeatureConfigMap) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GlobalFeatureConfigMap:%s", getObjects());
    }

    public final Map<String, GlobalFeatureConfig> getConfigMap() {
        return this.configMap;
    }

    public GlobalFeatureConfigMap() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public GlobalFeatureConfigMap(Map<String, GlobalFeatureConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        this.configMap = configMap;
    }
}
