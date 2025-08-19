package com.bytedance.ies.ugc.aweme.hangout.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class HangoutFeedPreloadData {

    @SerializedName("stagger_preload_invisible_count")
    public final int staggerPreloadInvisibleCnt;

    @SerializedName("stagger_refresh_preload_count")
    public final int staggerRefreshPreloadCnt;

    @SerializedName("stagger_video_preload_size")
    public final long staggerVideoPreloadSize;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.staggerRefreshPreloadCnt), Integer.valueOf(this.staggerPreloadInvisibleCnt), Long.valueOf(this.staggerVideoPreloadSize)};
    }

    public final HangoutFeedPreloadData copy(int i, int i2, long j) {
        return new HangoutFeedPreloadData(i, i2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HangoutFeedPreloadData) {
            return CheckNpe.checkEqual(((HangoutFeedPreloadData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HangoutFeedPreloadData:%s,%s,%s", getObjects());
    }

    public final int getStaggerPreloadInvisibleCnt() {
        return this.staggerPreloadInvisibleCnt;
    }

    public final int getStaggerRefreshPreloadCnt() {
        return this.staggerRefreshPreloadCnt;
    }

    public final long getStaggerVideoPreloadSize() {
        return this.staggerVideoPreloadSize;
    }

    public HangoutFeedPreloadData() {
        this(6, 0, 512000L);
    }

    public HangoutFeedPreloadData(int i, int i2, long j) {
        this.staggerRefreshPreloadCnt = i;
        this.staggerPreloadInvisibleCnt = i2;
        this.staggerVideoPreloadSize = j;
    }
}
