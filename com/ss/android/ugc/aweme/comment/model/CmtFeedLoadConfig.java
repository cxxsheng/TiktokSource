package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes18.dex */
public final class CmtFeedLoadConfig {

    @SerializedName("can_load_more")
    public int canLoadMore;

    @SerializedName("comment_count")
    public int loadCount;

    @SerializedName("load_count")
    public int maxLoadTimes;

    @SerializedName("pic_cursor")
    public int preLoadCount;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmtFeedLoadConfig)) {
            return false;
        }
        CmtFeedLoadConfig cmtFeedLoadConfig = (CmtFeedLoadConfig) obj;
        return this.canLoadMore == cmtFeedLoadConfig.canLoadMore && this.preLoadCount == cmtFeedLoadConfig.preLoadCount && this.maxLoadTimes == cmtFeedLoadConfig.maxLoadTimes && this.loadCount == cmtFeedLoadConfig.loadCount;
    }

    public final int hashCode() {
        return (((((this.canLoadMore * 31) + this.preLoadCount) * 31) + this.maxLoadTimes) * 31) + this.loadCount;
    }

    public final int LIZ() {
        return this.canLoadMore;
    }

    public final int LIZIZ() {
        return this.loadCount;
    }

    public final int LIZJ() {
        return this.maxLoadTimes;
    }

    public final int LIZLLL() {
        return this.preLoadCount;
    }

    public CmtFeedLoadConfig() {
        this(0, 5, 2, 20);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canLoadMore ");
        sb.append(this.canLoadMore);
        sb.append(" preLoadCount ");
        sb.append(this.preLoadCount);
        sb.append(" maxLoadTimes ");
        sb.append(this.maxLoadTimes);
        sb.append(" loadCount ");
        sb.append(this.loadCount);
        return StringBuilderCache.release(sb);
    }

    public CmtFeedLoadConfig(int i, int i2, int i3, int i4) {
        this.canLoadMore = i;
        this.preLoadCount = i2;
        this.maxLoadTimes = i3;
        this.loadCount = i4;
    }
}
