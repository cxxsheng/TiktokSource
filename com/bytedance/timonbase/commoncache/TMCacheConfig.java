package com.bytedance.timonbase.commoncache;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes.dex */
public final class TMCacheConfig {

    @SerializedName("cache_groups")
    public final List<CacheGroup> cacheGroups;

    @SerializedName("enable")
    public final boolean enable;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), this.cacheGroups};
    }

    public final TMCacheConfig copy(boolean z, List<CacheGroup> list) {
        return new TMCacheConfig(z, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TMCacheConfig) {
            return CheckNpe.checkEqual(((TMCacheConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TMCacheConfig:%s,%s", getObjects());
    }

    public final List<CacheGroup> getCacheGroups() {
        return this.cacheGroups;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public TMCacheConfig() {
        this(true, CollectionsKt__CollectionsKt.emptyList());
    }

    public TMCacheConfig(boolean z, List<CacheGroup> list) {
        this.enable = z;
        this.cacheGroups = list;
    }
}
