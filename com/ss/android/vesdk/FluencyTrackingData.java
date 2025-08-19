package com.ss.android.vesdk;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes45.dex */
public class FluencyTrackingData {
    public boolean enableDetail;
    public long endTime;
    public ArrayList<FluencyFrameDetail> frameDetails;
    public final int[] lagLevelCounts = new int[8];
    public final long[] lagLevelDuration = new long[8];
    public long startTime;
    public int totalFrames;
    public int totalLagCount;
    public long totalLagDuration;

    public ArrayList<FluencyFrameDetail> getFrameDetails() {
        return this.frameDetails;
    }

    public int[] getLagLevelCounts() {
        return this.lagLevelCounts;
    }

    public long[] getLagLevelDuration() {
        return this.lagLevelDuration;
    }

    public int getTotalFrames() {
        return this.totalFrames;
    }

    public int getTotalLagCount() {
        return this.totalLagCount;
    }

    public long getTotalLagDuration() {
        return this.totalLagDuration;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FluencyTrackingData{startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", totalFrames=");
        sb.append(this.totalFrames);
        sb.append(", totalLagCount=");
        sb.append(this.totalLagCount);
        sb.append(", totalLagDuration=");
        sb.append(this.totalLagDuration);
        sb.append(", lagLevelCounts=");
        sb.append(Arrays.toString(this.lagLevelCounts));
        sb.append(", lagLevelDuration=");
        sb.append(Arrays.toString(this.lagLevelDuration));
        sb.append(", enableDetail=");
        sb.append(this.enableDetail);
        sb.append(", frameDetails=");
        sb.append(this.frameDetails);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public int getLagCountByLevel(int i) {
        if (i >= 0 && i < 8) {
            return this.lagLevelCounts[i];
        }
        return 0;
    }

    public long getLagDurationByLevel(int i) {
        if (i >= 0 && i < 8) {
            return this.lagLevelDuration[i];
        }
        return 0L;
    }
}
