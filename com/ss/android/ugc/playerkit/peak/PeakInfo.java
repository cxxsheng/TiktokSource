package com.ss.android.ugc.playerkit.peak;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public class PeakInfo {

    @SerializedName("period_segment_expired_timestamp")
    public long preloadExpTs;

    @SerializedName("period_segment")
    public JsonArray preloadPeakInfo;

    @SerializedName("scene_period_segment")
    public JsonObject scenePeriodSegment;

    public long getPreloadExpTs() {
        return this.preloadExpTs;
    }

    public JsonObject getScenePeriodSegment() {
        return this.scenePeriodSegment;
    }

    public String getPreloadPeakInfo() {
        JsonArray jsonArray = this.preloadPeakInfo;
        if (jsonArray == null) {
            return "";
        }
        return jsonArray.toString();
    }

    public boolean isPreloadPeakExpired() {
        if (this.preloadExpTs < System.currentTimeMillis() / 1000) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PeakInfo{preloadPeakInfo='");
        sb.append(this.preloadPeakInfo);
        sb.append('\'');
        sb.append(", preloadExpTs=");
        sb.append(this.preloadExpTs);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
