package com.bytedance.android.shopping.api.mall.feed;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallFeedApiCacheConfig {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECMallFeedApiCacheConfig)) {
            return false;
        }
        ECMallFeedApiCacheConfig eCMallFeedApiCacheConfig = (ECMallFeedApiCacheConfig) obj;
        return Intrinsics.areEqual(this.LIZ, eCMallFeedApiCacheConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, eCMallFeedApiCacheConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, eCMallFeedApiCacheConfig.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallFeedApiCacheConfig(subKey=");
        sb.append(this.LIZ);
        sb.append(", capacity=");
        sb.append(this.LIZIZ);
        sb.append(", validPeriod=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ECMallFeedApiCacheConfig(String str, Integer num, Long l) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = l;
    }
}
