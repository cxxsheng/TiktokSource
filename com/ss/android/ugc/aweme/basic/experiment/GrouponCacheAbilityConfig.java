package com.ss.android.ugc.aweme.basic.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class GrouponCacheAbilityConfig {

    @SerializedName("max_cache_count")
    public final int maxCount;

    @SerializedName("max_unuse_time")
    public final long maxUnuseTime;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.maxCount), Long.valueOf(this.maxUnuseTime)};
    }

    public final GrouponCacheAbilityConfig copy(int i, long j) {
        return new GrouponCacheAbilityConfig(i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GrouponCacheAbilityConfig) {
            return CheckNpe.checkEqual(((GrouponCacheAbilityConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GrouponCacheAbilityConfig:%s,%s", getObjects());
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    public final long getMaxUnuseTime() {
        return this.maxUnuseTime;
    }

    public GrouponCacheAbilityConfig() {
        this(10, 168L);
    }

    public GrouponCacheAbilityConfig(int i, long j) {
        this.maxCount = i;
        this.maxUnuseTime = j;
    }
}
