package com.ss.android.ugc.playerkit.exp.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class AesLiteConfig {

    @SerializedName("ad_aes_lite_config")
    public final AesLiteParam adConfig;

    @SerializedName("aes_lite_config")
    public final AesLiteParam defaultConfig;

    @SerializedName("is_ad_config_override")
    public final int isOverride;

    public final AesLiteConfig copy(AesLiteParam aesLiteParam, int i, AesLiteParam aesLiteParam2) {
        return new AesLiteConfig(aesLiteParam, i, aesLiteParam2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AesLiteConfig)) {
            return false;
        }
        AesLiteConfig aesLiteConfig = (AesLiteConfig) obj;
        return Intrinsics.areEqual(this.defaultConfig, aesLiteConfig.defaultConfig) && this.isOverride == aesLiteConfig.isOverride && Intrinsics.areEqual(this.adConfig, aesLiteConfig.adConfig);
    }

    public int hashCode() {
        AesLiteParam aesLiteParam = this.defaultConfig;
        int iHashCode = (((aesLiteParam == null ? 0 : aesLiteParam.hashCode()) * 31) + this.isOverride) * 31;
        AesLiteParam aesLiteParam2 = this.adConfig;
        return iHashCode + (aesLiteParam2 != null ? aesLiteParam2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AesLiteConfig(defaultConfig=");
        sb.append(this.defaultConfig);
        sb.append(", isOverride=");
        sb.append(this.isOverride);
        sb.append(", adConfig=");
        sb.append(this.adConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AesLiteParam getAdConfig() {
        return this.adConfig;
    }

    public final AesLiteParam getDefaultConfig() {
        return this.defaultConfig;
    }

    public final int isOverride() {
        return this.isOverride;
    }

    public final boolean isAdConfigOverride() {
        if (this.isOverride > 1) {
            return true;
        }
        return false;
    }

    public AesLiteConfig() {
        this(new AesLiteParam(0.0f, 0.0f, 0.5f), 0, new AesLiteParam(0.0f, 0.0f, 0.5f));
    }

    public AesLiteConfig(AesLiteParam aesLiteParam, int i, AesLiteParam aesLiteParam2) {
        this.defaultConfig = aesLiteParam;
        this.isOverride = i;
        this.adConfig = aesLiteParam2;
    }
}
