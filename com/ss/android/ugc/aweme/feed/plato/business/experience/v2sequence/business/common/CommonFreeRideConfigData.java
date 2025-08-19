package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommonFreeRideConfigData {
    public final Map<String, FreeRideConfig> configMap;

    private Object[] getObjects() {
        return new Object[]{this.configMap};
    }

    public final CommonFreeRideConfigData copy(Map<String, FreeRideConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        return new CommonFreeRideConfigData(configMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonFreeRideConfigData) {
            return CheckNpe.checkEqual(((CommonFreeRideConfigData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonFreeRideConfigData:%s", getObjects());
    }

    public final Map<String, FreeRideConfig> getConfigMap() {
        return this.configMap;
    }

    public CommonFreeRideConfigData() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public CommonFreeRideConfigData(Map<String, FreeRideConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        this.configMap = configMap;
    }
}
