package com.ss.android.ugc.aweme.feed.cache.experiment;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedCacheConfigItem {
    public final String depName;
    public final long expireTime;
    public int maxSize;
    public final String provider;

    public final String getDepName() {
        return this.depName;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final int getMaxSize() {
        return this.maxSize;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final void setMaxSize(int i) {
        this.maxSize = i;
    }

    public FeedCacheConfigItem(String depName, int i, long j, String str) {
        Intrinsics.checkNotNullParameter(depName, "depName");
        this.depName = depName;
        this.maxSize = i;
        this.expireTime = j;
        this.provider = str;
    }
}
