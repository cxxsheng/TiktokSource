package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.process.ProcessedFeatureProviderConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommonProcessConfig {
    public final Map<String, ProcessedFeatureProviderConfig> configMap;

    private Object[] getObjects() {
        return new Object[]{this.configMap};
    }

    public final CommonProcessConfig copy(Map<String, ProcessedFeatureProviderConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        return new CommonProcessConfig(configMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonProcessConfig) {
            return CheckNpe.checkEqual(((CommonProcessConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonProcessConfig:%s", getObjects());
    }

    public final Map<String, ProcessedFeatureProviderConfig> getConfigMap() {
        return this.configMap;
    }

    public CommonProcessConfig() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public CommonProcessConfig(Map<String, ProcessedFeatureProviderConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        this.configMap = configMap;
    }
}
