package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class NearbyC2PreloadConfig {

    @SerializedName("cache_not_mob_fresh_client_show")
    public final int cacheNoMob;

    @SerializedName("caching_need_update_time")
    public final int cachingNeedUpdateTime;

    @SerializedName("caching_valid_time")
    public final int cachingValidTime;

    @SerializedName("is_caching")
    public final int isCaching;

    @SerializedName("listen_l3_change_type")
    public final int listenL3ChangeType;

    @SerializedName("preload_valid_time")
    public final int preloadValidTime;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.preloadValidTime), Integer.valueOf(this.listenL3ChangeType), Integer.valueOf(this.isCaching), Integer.valueOf(this.cachingValidTime), Integer.valueOf(this.cachingNeedUpdateTime), Integer.valueOf(this.cacheNoMob)};
    }

    public final NearbyC2PreloadConfig copy(int i, int i2, int i3, int i4, int i5, int i6) {
        return new NearbyC2PreloadConfig(i, i2, i3, i4, i5, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbyC2PreloadConfig) {
            return CheckNpe.checkEqual(((NearbyC2PreloadConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NearbyC2PreloadConfig:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getCacheNoMob() {
        return this.cacheNoMob;
    }

    public final int getCachingNeedUpdateTime() {
        return this.cachingNeedUpdateTime;
    }

    public final int getCachingValidTime() {
        return this.cachingValidTime;
    }

    public final int getListenL3ChangeType() {
        return this.listenL3ChangeType;
    }

    public final int getPreloadValidTime() {
        return this.preloadValidTime;
    }

    public final int isCaching() {
        return this.isCaching;
    }

    public NearbyC2PreloadConfig() {
        this(21600000, 0, 0, 172800000, 169200000, 0);
    }

    public NearbyC2PreloadConfig(int i, int i2, int i3, int i4, int i5, int i6) {
        this.preloadValidTime = i;
        this.listenL3ChangeType = i2;
        this.isCaching = i3;
        this.cachingValidTime = i4;
        this.cachingNeedUpdateTime = i5;
        this.cacheNoMob = i6;
    }
}
