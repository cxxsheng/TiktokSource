package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommonPackConfigData {
    public final Map<String, SequenceConfig> configMap;

    private Object[] getObjects() {
        return new Object[]{this.configMap};
    }

    public final CommonPackConfigData copy(Map<String, SequenceConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        return new CommonPackConfigData(configMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonPackConfigData) {
            return CheckNpe.checkEqual(((CommonPackConfigData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonPackConfigData:%s", getObjects());
    }

    public final Map<String, SequenceConfig> getConfigMap() {
        return this.configMap;
    }

    public CommonPackConfigData() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public CommonPackConfigData(Map<String, SequenceConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        this.configMap = configMap;
    }
}
