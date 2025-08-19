package com.bytedance.bdlocation.store;

import com.bytedance.bdlocation.BDLocation;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public class LocationCacheInfo {
    public volatile BDLocation mLatestLocation;
    public BDLocation mMockLocation;
    public long mNextGpsScanInterval;
    public int mLatestLocationCacheCondition = -1;
    public long mLatestLocationCacheTime = -1;
    public boolean mIsRecommendLocation = true;

    public BDLocation getLatestLocation() {
        return this.mLatestLocation;
    }

    public int getLatestLocationCacheCondition() {
        return this.mLatestLocationCacheCondition;
    }

    public long getLatestLocationCacheTime() {
        return this.mLatestLocationCacheTime;
    }

    public BDLocation getMockLocation() {
        return this.mMockLocation;
    }

    public long getNextGpsScanInterval() {
        return this.mNextGpsScanInterval;
    }

    public boolean isRecommendLocation() {
        return this.mIsRecommendLocation;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationCacheInfo{, mLatestLocation=");
        sb.append(this.mLatestLocation);
        sb.append(", mMockLocation=");
        sb.append(this.mMockLocation);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setLatestLocation(BDLocation bDLocation) {
        this.mLatestLocation = bDLocation;
    }

    public void setLatestLocationCacheCondition(int i) {
        this.mLatestLocationCacheCondition = i;
    }

    public void setLatestLocationCacheTime(long j) {
        this.mLatestLocationCacheTime = j;
    }

    public void setMockLocation(BDLocation bDLocation) {
        this.mMockLocation = bDLocation;
    }

    public void setNextGpsScanInterval(long j) {
        this.mNextGpsScanInterval = j;
    }

    public void setRecommendLocation(boolean z) {
        this.mIsRecommendLocation = z;
    }
}
