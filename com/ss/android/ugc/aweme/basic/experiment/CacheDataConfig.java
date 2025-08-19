package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CacheDataConfig {

    @SerializedName("config_list")
    public final List<CacheDataItem> configList;

    @SerializedName("enable")
    public final boolean enable;

    public final CacheDataConfig copy(List<CacheDataItem> list, boolean z) {
        return new CacheDataConfig(list, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CacheDataConfig)) {
            return false;
        }
        CacheDataConfig cacheDataConfig = (CacheDataConfig) obj;
        return Intrinsics.areEqual(this.configList, cacheDataConfig.configList) && this.enable == cacheDataConfig.enable;
    }

    public int hashCode() {
        List<CacheDataItem> list = this.configList;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.enable ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheDataConfig(configList=");
        sb.append(this.configList);
        sb.append(", enable=");
        sb.append(this.enable);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<CacheDataItem> getConfigList() {
        return this.configList;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public CacheDataConfig() {
        this(null, false);
    }

    public CacheDataConfig(List<CacheDataItem> list, boolean z) {
        this.configList = list;
        this.enable = z;
    }
}
