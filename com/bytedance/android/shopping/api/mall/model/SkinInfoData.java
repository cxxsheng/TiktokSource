package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SkinInfoData {

    @SerializedName("config")
    public final SkinConfig config;

    @SerializedName("configHashVal")
    public final String configHashVal;

    public final SkinInfoData copy(SkinConfig skinConfig, String str) {
        return new SkinInfoData(skinConfig, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkinInfoData)) {
            return false;
        }
        SkinInfoData skinInfoData = (SkinInfoData) obj;
        return Intrinsics.areEqual(this.config, skinInfoData.config) && Intrinsics.areEqual(this.configHashVal, skinInfoData.configHashVal);
    }

    public int hashCode() {
        SkinConfig skinConfig = this.config;
        int iHashCode = (skinConfig == null ? 0 : skinConfig.hashCode()) * 31;
        String str = this.configHashVal;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkinInfoData(config=");
        sb.append(this.config);
        sb.append(", configHashVal=");
        sb.append(this.configHashVal);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SkinConfig getConfig() {
        return this.config;
    }

    public final String getConfigHashVal() {
        return this.configHashVal;
    }

    public SkinInfoData() {
        this(null, null);
    }

    public SkinInfoData(SkinConfig skinConfig, String str) {
        this.config = skinConfig;
        this.configHashVal = str;
    }
}
