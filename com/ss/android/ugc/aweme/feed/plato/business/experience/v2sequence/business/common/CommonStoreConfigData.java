package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CommonStoreConfigData {
    public final Map<String, SceneStoreConfig> configMap;

    private Object[] getObjects() {
        return new Object[]{this.configMap};
    }

    public final CommonStoreConfigData copy(Map<String, SceneStoreConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        return new CommonStoreConfigData(configMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonStoreConfigData) {
            return CheckNpe.checkEqual(((CommonStoreConfigData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonStoreConfigData:%s", getObjects());
    }

    public final Map<String, SceneStoreConfig> getConfigMap() {
        return this.configMap;
    }

    public CommonStoreConfigData() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public CommonStoreConfigData(Map<String, SceneStoreConfig> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        this.configMap = configMap;
    }
}
