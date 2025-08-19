package com.ss.android.ugc.aweme.publish;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CoverPrefetchParams {

    @SerializedName("cover_quality")
    public int coverQuality;

    @SerializedName("first_frame_delay_time")
    public long firstFrameDelayTime;

    @SerializedName("max_cover_size")
    public int maxCoverSize;

    @SerializedName("max_pack_count")
    public int maxPackCount;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.firstFrameDelayTime), Integer.valueOf(this.maxPackCount), Integer.valueOf(this.coverQuality), Integer.valueOf(this.maxCoverSize)};
    }

    public final CoverPrefetchParams copy(long j, int i, int i2, int i3) {
        return new CoverPrefetchParams(j, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CoverPrefetchParams) {
            return CheckNpe.checkEqual(((CoverPrefetchParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CoverPrefetchParams:%s,%s,%s,%s", getObjects());
    }

    public final int getCoverQuality() {
        return this.coverQuality;
    }

    public final long getFirstFrameDelayTime() {
        return this.firstFrameDelayTime;
    }

    public final int getMaxCoverSize() {
        return this.maxCoverSize;
    }

    public final int getMaxPackCount() {
        return this.maxPackCount;
    }

    public CoverPrefetchParams() {
        this(0L, 1, 80, OpenOptimizeTakePhotoMaxW.OPTION_W);
    }

    public final void setCoverQuality(int i) {
        this.coverQuality = i;
    }

    public final void setFirstFrameDelayTime(long j) {
        this.firstFrameDelayTime = j;
    }

    public final void setMaxCoverSize(int i) {
        this.maxCoverSize = i;
    }

    public final void setMaxPackCount(int i) {
        this.maxPackCount = i;
    }

    public CoverPrefetchParams(long j, int i, int i2, int i3) {
        this.firstFrameDelayTime = j;
        this.maxPackCount = i;
        this.coverQuality = i2;
        this.maxCoverSize = i3;
    }
}
