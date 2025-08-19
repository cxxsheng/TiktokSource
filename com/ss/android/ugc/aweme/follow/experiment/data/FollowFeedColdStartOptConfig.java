package com.ss.android.ugc.aweme.follow.experiment.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes52.dex */
public final class FollowFeedColdStartOptConfig implements Serializable {

    @SerializedName("cache_expire_time_in_days")
    public final float cacheExpireTimeInDays;

    @SerializedName("max_cache_count")
    public final int maxCacheCount;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.maxCacheCount), Float.valueOf(this.cacheExpireTimeInDays)};
    }

    public final FollowFeedColdStartOptConfig copy(int i, float f) {
        return new FollowFeedColdStartOptConfig(i, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FollowFeedColdStartOptConfig) {
            return CheckNpe.checkEqual(((FollowFeedColdStartOptConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FollowFeedColdStartOptConfig:%s,%s", getObjects());
    }

    public final float getCacheExpireTimeInDays() {
        return this.cacheExpireTimeInDays;
    }

    public final int getMaxCacheCount() {
        return this.maxCacheCount;
    }

    public FollowFeedColdStartOptConfig() {
        this(6, 1.5f);
    }

    public FollowFeedColdStartOptConfig(int i, float f) {
        this.maxCacheCount = i;
        this.cacheExpireTimeInDays = f;
    }
}
