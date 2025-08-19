package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideCombineConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommonFreeRideCombineConfigData {
    public final Map<String, FreeRideCombineConfig> configMap;

    private Object[] getObjects() {
        return new Object[]{this.configMap};
    }

    public final CommonFreeRideCombineConfigData copy(Map<String, FreeRideCombineConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        return new CommonFreeRideCombineConfigData(configMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonFreeRideCombineConfigData) {
            return CheckNpe.checkEqual(((CommonFreeRideCombineConfigData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonFreeRideCombineConfigData:%s", getObjects());
    }

    public final Map<String, FreeRideCombineConfig> getConfigMap() {
        return this.configMap;
    }

    public CommonFreeRideCombineConfigData() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public CommonFreeRideCombineConfigData(Map<String, FreeRideCombineConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        this.configMap = configMap;
    }
}
