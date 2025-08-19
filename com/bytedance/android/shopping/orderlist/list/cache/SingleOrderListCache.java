package com.bytedance.android.shopping.orderlist.list.cache;

import X.C0E0O;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SingleOrderListCache implements Serializable {

    @SerializedName("cache_key")
    public final OrderListCacheKey cacheKey;

    @SerializedName("response")
    public final C0E0O response;

    @SerializedName("time")
    public final long time;

    public final SingleOrderListCache copy(OrderListCacheKey cacheKey, long j, C0E0O c0e0o) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        return new SingleOrderListCache(cacheKey, j, c0e0o);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleOrderListCache)) {
            return false;
        }
        SingleOrderListCache singleOrderListCache = (SingleOrderListCache) obj;
        return Intrinsics.areEqual(this.cacheKey, singleOrderListCache.cacheKey) && this.time == singleOrderListCache.time && Intrinsics.areEqual(this.response, singleOrderListCache.response);
    }

    public int hashCode() {
        int iHashCode = this.cacheKey.hashCode() * 31;
        long j = this.time;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        C0E0O c0e0o = this.response;
        return i + (c0e0o == null ? 0 : c0e0o.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleOrderListCache(cacheKey=");
        sb.append(this.cacheKey);
        sb.append(", time=");
        sb.append(this.time);
        sb.append(", response=");
        sb.append(this.response);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final OrderListCacheKey getCacheKey() {
        return this.cacheKey;
    }

    public final C0E0O getResponse() {
        return this.response;
    }

    public final long getTime() {
        return this.time;
    }

    public final boolean isExpired() {
        if (System.currentTimeMillis() - this.time >= ECSettingKeys.getEC_ORDER_LIST_CACHE_CONFIG().getCacheDuration()) {
            return true;
        }
        return false;
    }

    public final boolean isValid() {
        DownLinkDataResponse downLinkDataResponseLIZLLL;
        C0E0O c0e0o = this.response;
        if (c0e0o != null && (downLinkDataResponseLIZLLL = c0e0o.LIZLLL()) != null && downLinkDataResponseLIZLLL.getYataData() != null) {
            return true;
        }
        return false;
    }

    public SingleOrderListCache(OrderListCacheKey cacheKey, long j, C0E0O c0e0o) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        this.cacheKey = cacheKey;
        this.time = j;
        this.response = c0e0o;
    }
}
