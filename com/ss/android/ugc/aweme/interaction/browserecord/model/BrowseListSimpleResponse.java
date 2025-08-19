package com.ss.android.ugc.aweme.interaction.browserecord.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.CachedVisitorStruct;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class BrowseListSimpleResponse implements Serializable {
    public final long cacheExpireTimeStamp;
    public final long playCount;
    public final List<CachedVisitorStruct> visitors;

    public final BrowseListSimpleResponse copy(long j, List<CachedVisitorStruct> list, long j2) {
        return new BrowseListSimpleResponse(j, list, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrowseListSimpleResponse)) {
            return false;
        }
        BrowseListSimpleResponse browseListSimpleResponse = (BrowseListSimpleResponse) obj;
        return this.cacheExpireTimeStamp == browseListSimpleResponse.cacheExpireTimeStamp && Intrinsics.areEqual(this.visitors, browseListSimpleResponse.visitors) && this.playCount == browseListSimpleResponse.playCount;
    }

    public int hashCode() {
        long j = this.cacheExpireTimeStamp;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<CachedVisitorStruct> list = this.visitors;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j2 = this.playCount;
        return ((i + iHashCode) * 31) + ((int) ((j2 >>> 32) ^ j2));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BrowseListSimpleResponse(cacheExpireTimeStamp=");
        sb.append(this.cacheExpireTimeStamp);
        sb.append(", visitors=");
        sb.append(this.visitors);
        sb.append(", playCount=");
        sb.append(this.playCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCacheExpireTimeStamp() {
        return this.cacheExpireTimeStamp;
    }

    public final long getPlayCount() {
        return this.playCount;
    }

    public final List<CachedVisitorStruct> getVisitors() {
        return this.visitors;
    }

    public BrowseListSimpleResponse() {
        this(0L, new ArrayList(), 0L);
    }

    public BrowseListSimpleResponse(long j) {
        this(j, new ArrayList(), 0L);
    }

    public BrowseListSimpleResponse(long j, List<CachedVisitorStruct> list) {
        this(j, list, 0L);
    }

    public BrowseListSimpleResponse(long j, List<CachedVisitorStruct> list, long j2) {
        this.cacheExpireTimeStamp = j;
        this.visitors = list;
        this.playCount = j2;
    }
}
