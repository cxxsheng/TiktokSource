package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LayerMaskCoverConfig {

    @SerializedName("max_ratio")
    public final LayerMaskCoverSize maxSize;

    @SerializedName("min_ratio")
    public final LayerMaskCoverSize minSize;

    public final LayerMaskCoverConfig copy(LayerMaskCoverSize layerMaskCoverSize, LayerMaskCoverSize layerMaskCoverSize2) {
        return new LayerMaskCoverConfig(layerMaskCoverSize, layerMaskCoverSize2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LayerMaskCoverConfig)) {
            return false;
        }
        LayerMaskCoverConfig layerMaskCoverConfig = (LayerMaskCoverConfig) obj;
        return Intrinsics.areEqual(this.minSize, layerMaskCoverConfig.minSize) && Intrinsics.areEqual(this.maxSize, layerMaskCoverConfig.maxSize);
    }

    public int hashCode() {
        LayerMaskCoverSize layerMaskCoverSize = this.minSize;
        int iHashCode = (layerMaskCoverSize == null ? 0 : layerMaskCoverSize.hashCode()) * 31;
        LayerMaskCoverSize layerMaskCoverSize2 = this.maxSize;
        return iHashCode + (layerMaskCoverSize2 != null ? layerMaskCoverSize2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerMaskCoverConfig(minSize=");
        sb.append(this.minSize);
        sb.append(", maxSize=");
        sb.append(this.maxSize);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LayerMaskCoverSize getMaxSize() {
        return this.maxSize;
    }

    public final LayerMaskCoverSize getMinSize() {
        return this.minSize;
    }

    public LayerMaskCoverConfig() {
        this(new LayerMaskCoverSize(1, 1), new LayerMaskCoverSize(1, 1));
    }

    public LayerMaskCoverConfig(LayerMaskCoverSize layerMaskCoverSize, LayerMaskCoverSize layerMaskCoverSize2) {
        this.minSize = layerMaskCoverSize;
        this.maxSize = layerMaskCoverSize2;
    }
}
