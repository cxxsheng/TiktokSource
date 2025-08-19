package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommonFreeRideApiConfigData {
    public final Map<String, FreeRideApiConfig> configMap;

    private Object[] getObjects() {
        return new Object[]{this.configMap};
    }

    public final CommonFreeRideApiConfigData copy(Map<String, FreeRideApiConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        return new CommonFreeRideApiConfigData(configMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonFreeRideApiConfigData) {
            return CheckNpe.checkEqual(((CommonFreeRideApiConfigData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonFreeRideApiConfigData:%s", getObjects());
    }

    public final Map<String, FreeRideApiConfig> getConfigMap() {
        return this.configMap;
    }

    public CommonFreeRideApiConfigData() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public CommonFreeRideApiConfigData(Map<String, FreeRideApiConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        this.configMap = configMap;
    }
}
