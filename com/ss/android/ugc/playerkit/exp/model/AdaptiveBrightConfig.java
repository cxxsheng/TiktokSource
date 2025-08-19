package com.ss.android.ugc.playerkit.exp.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class AdaptiveBrightConfig {

    @SerializedName("ad_adaptive_bright_config")
    public final AdaptiveBrightParam adConfig;

    @SerializedName("adaptive_bright_config")
    public final AdaptiveBrightParam defaultConfig;

    public final AdaptiveBrightConfig copy(AdaptiveBrightParam adaptiveBrightParam, AdaptiveBrightParam adaptiveBrightParam2) {
        return new AdaptiveBrightConfig(adaptiveBrightParam, adaptiveBrightParam2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdaptiveBrightConfig)) {
            return false;
        }
        AdaptiveBrightConfig adaptiveBrightConfig = (AdaptiveBrightConfig) obj;
        return Intrinsics.areEqual(this.adConfig, adaptiveBrightConfig.adConfig) && Intrinsics.areEqual(this.defaultConfig, adaptiveBrightConfig.defaultConfig);
    }

    public int hashCode() {
        AdaptiveBrightParam adaptiveBrightParam = this.adConfig;
        int iHashCode = (adaptiveBrightParam == null ? 0 : adaptiveBrightParam.hashCode()) * 31;
        AdaptiveBrightParam adaptiveBrightParam2 = this.defaultConfig;
        return iHashCode + (adaptiveBrightParam2 != null ? adaptiveBrightParam2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdaptiveBrightConfig(adConfig=");
        sb.append(this.adConfig);
        sb.append(", defaultConfig=");
        sb.append(this.defaultConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AdaptiveBrightParam getAdConfig() {
        return this.adConfig;
    }

    public final AdaptiveBrightParam getDefaultConfig() {
        return this.defaultConfig;
    }

    public AdaptiveBrightConfig() {
        this(new AdaptiveBrightParam(0, 0, 0, 128.0f, 500.0f, 0.5f, 0.5f, 0.0f, 2.0f, 0.0f, 2.0f, 0.0f, 2.0f, 1.0f, 0.0f, 0.0f), new AdaptiveBrightParam(0, 0, 0, 128.0f, 500.0f, 0.5f, 0.5f, 0.0f, 2.0f, 0.0f, 2.0f, 0.0f, 2.0f, 1.0f, 0.0f, 0.0f));
    }

    public AdaptiveBrightConfig(AdaptiveBrightParam adaptiveBrightParam, AdaptiveBrightParam adaptiveBrightParam2) {
        this.adConfig = adaptiveBrightParam;
        this.defaultConfig = adaptiveBrightParam2;
    }
}
