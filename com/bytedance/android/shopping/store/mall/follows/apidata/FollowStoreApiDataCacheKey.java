package com.bytedance.android.shopping.store.mall.follows.apidata;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FollowStoreApiDataCacheKey {
    public final String feData;
    public final String nativeData;
    public final String nativeTime;

    public final FollowStoreApiDataCacheKey copy(String nativeData, String nativeTime, String str) {
        Intrinsics.checkNotNullParameter(nativeData, "nativeData");
        Intrinsics.checkNotNullParameter(nativeTime, "nativeTime");
        return new FollowStoreApiDataCacheKey(nativeData, nativeTime, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FollowStoreApiDataCacheKey)) {
            return false;
        }
        FollowStoreApiDataCacheKey followStoreApiDataCacheKey = (FollowStoreApiDataCacheKey) obj;
        return Intrinsics.areEqual(this.nativeData, followStoreApiDataCacheKey.nativeData) && Intrinsics.areEqual(this.nativeTime, followStoreApiDataCacheKey.nativeTime) && Intrinsics.areEqual(this.feData, followStoreApiDataCacheKey.feData);
    }

    public int hashCode() {
        int iHashCode = ((this.nativeData.hashCode() * 31) + this.nativeTime.hashCode()) * 31;
        String str = this.feData;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowStoreApiDataCacheKey(nativeData=");
        sb.append(this.nativeData);
        sb.append(", nativeTime=");
        sb.append(this.nativeTime);
        sb.append(", feData=");
        sb.append(this.feData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFeData() {
        return this.feData;
    }

    public final String getNativeData() {
        return this.nativeData;
    }

    public final String getNativeTime() {
        return this.nativeTime;
    }

    public FollowStoreApiDataCacheKey(String nativeData, String nativeTime, String str) {
        Intrinsics.checkNotNullParameter(nativeData, "nativeData");
        Intrinsics.checkNotNullParameter(nativeTime, "nativeTime");
        this.nativeData = nativeData;
        this.nativeTime = nativeTime;
        this.feData = str;
    }
}
