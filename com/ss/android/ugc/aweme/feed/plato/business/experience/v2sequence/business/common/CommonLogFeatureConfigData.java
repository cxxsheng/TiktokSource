package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureProviderConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommonLogFeatureConfigData {
    public final Map<String, LogFeatureProviderConfig> configMap;

    private Object[] getObjects() {
        return new Object[]{this.configMap};
    }

    public final CommonLogFeatureConfigData copy(Map<String, LogFeatureProviderConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        return new CommonLogFeatureConfigData(configMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonLogFeatureConfigData) {
            return CheckNpe.checkEqual(((CommonLogFeatureConfigData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonLogFeatureConfigData:%s", getObjects());
    }

    public final Map<String, LogFeatureProviderConfig> getConfigMap() {
        return this.configMap;
    }

    public CommonLogFeatureConfigData() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public CommonLogFeatureConfigData(Map<String, LogFeatureProviderConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        this.configMap = configMap;
    }
}
