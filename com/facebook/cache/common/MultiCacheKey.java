package com.facebook.cache.common;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.internal.Preconditions;
import java.util.List;

/* loaded from: classes30.dex */
public class MultiCacheKey implements CacheKey {
    public final List<CacheKey> mCacheKeys;

    public List<CacheKey> getCacheKeys() {
        return this.mCacheKeys;
    }

    @Override // com.facebook.cache.common.CacheKey
    public int hashCode() {
        return this.mCacheKeys.hashCode();
    }

    @Override // com.facebook.cache.common.CacheKey
    public String getUriString() {
        return this.mCacheKeys.get(0).getUriString();
    }

    @Override // com.facebook.cache.common.CacheKey
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiCacheKey:");
        sb.append(this.mCacheKeys.toString());
        return StringBuilderCache.release(sb);
    }

    public MultiCacheKey(List<CacheKey> list) {
        Preconditions.checkNotNull(list);
        this.mCacheKeys = list;
    }

    @Override // com.facebook.cache.common.CacheKey
    public boolean containsUri(Uri uri) {
        for (int i = 0; i < this.mCacheKeys.size(); i++) {
            if (this.mCacheKeys.get(i).containsUri(uri)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.cache.common.CacheKey
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof MultiCacheKey) {
            return this.mCacheKeys.equals(((MultiCacheKey) obj).mCacheKeys);
        }
        return false;
    }
}
