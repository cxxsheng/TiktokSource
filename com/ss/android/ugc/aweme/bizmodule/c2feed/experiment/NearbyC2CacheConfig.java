package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class NearbyC2CacheConfig {

    @SerializedName("cache_active_live")
    public final boolean cacheActiveLive;

    @SerializedName("cache_compatible")
    public final int cacheCompatible;

    @SerializedName("cache_not_mob_fresh_client_show")
    public final int cacheNoMob;

    @SerializedName("cache_valid_time")
    public final long cacheValidTime;

    @SerializedName("delete_expired_lynx_cover")
    public final boolean deleteExpiredLynxCover;

    @SerializedName("disable_data_switch_city")
    public final boolean disableDataSwitchCity;

    @SerializedName("min_use_cache_num")
    public final int minUseCacheNum;

    @SerializedName("search_btn_appear_style")
    public final int searchBtnAppearStyle;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.cacheCompatible), Integer.valueOf(this.minUseCacheNum), Long.valueOf(this.cacheValidTime), Integer.valueOf(this.cacheNoMob), Integer.valueOf(this.searchBtnAppearStyle), Boolean.valueOf(this.cacheActiveLive), Boolean.valueOf(this.deleteExpiredLynxCover), Boolean.valueOf(this.disableDataSwitchCity)};
    }

    public final NearbyC2CacheConfig copy(int i, int i2, long j, int i3, int i4, boolean z, boolean z2, boolean z3) {
        return new NearbyC2CacheConfig(i, i2, j, i3, i4, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbyC2CacheConfig) {
            return CheckNpe.checkEqual(((NearbyC2CacheConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NearbyC2CacheConfig:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getCacheActiveLive() {
        return this.cacheActiveLive;
    }

    public final int getCacheCompatible() {
        return this.cacheCompatible;
    }

    public final int getCacheNoMob() {
        return this.cacheNoMob;
    }

    public final long getCacheValidTime() {
        return this.cacheValidTime;
    }

    public final boolean getDeleteExpiredLynxCover() {
        return this.deleteExpiredLynxCover;
    }

    public final boolean getDisableDataSwitchCity() {
        return this.disableDataSwitchCity;
    }

    public final int getMinUseCacheNum() {
        return this.minUseCacheNum;
    }

    public final int getSearchBtnAppearStyle() {
        return this.searchBtnAppearStyle;
    }

    public NearbyC2CacheConfig() {
        this(0, 4, 172800000L, 0, 0, false, true, true);
    }

    public NearbyC2CacheConfig(int i, int i2, long j, int i3, int i4, boolean z, boolean z2, boolean z3) {
        this.cacheCompatible = i;
        this.minUseCacheNum = i2;
        this.cacheValidTime = j;
        this.cacheNoMob = i3;
        this.searchBtnAppearStyle = i4;
        this.cacheActiveLive = z;
        this.deleteExpiredLynxCover = z2;
        this.disableDataSwitchCity = z3;
    }
}
