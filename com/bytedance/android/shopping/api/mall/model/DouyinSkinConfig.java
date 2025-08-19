package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DouyinSkinConfig {

    @SerializedName("config")
    public final String config;

    @SerializedName("config_hash_val")
    public final String configHashVal;

    public final DouyinSkinConfig copy(String str, String str2) {
        return new DouyinSkinConfig(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DouyinSkinConfig)) {
            return false;
        }
        DouyinSkinConfig douyinSkinConfig = (DouyinSkinConfig) obj;
        return Intrinsics.areEqual(this.config, douyinSkinConfig.config) && Intrinsics.areEqual(this.configHashVal, douyinSkinConfig.configHashVal);
    }

    public int hashCode() {
        String str = this.config;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.configHashVal;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DouyinSkinConfig(config=");
        sb.append(this.config);
        sb.append(", configHashVal=");
        sb.append(this.configHashVal);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getConfig() {
        return this.config;
    }

    public final String getConfigHashVal() {
        return this.configHashVal;
    }

    public DouyinSkinConfig() {
        this(null, null);
    }

    public DouyinSkinConfig(String str, String str2) {
        this.config = str;
        this.configHashVal = str2;
    }
}
