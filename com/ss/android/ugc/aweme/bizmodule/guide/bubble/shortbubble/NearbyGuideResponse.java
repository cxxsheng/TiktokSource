package com.ss.android.ugc.aweme.bizmodule.guide.bubble.shortbubble;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyGuideResponse {

    @SerializedName("guide_dsl")
    public String guideDsl;

    @SerializedName("guide_time_stamp")
    public long guideTimeStamp;

    public final NearbyGuideResponse copy(String str, long j) {
        return new NearbyGuideResponse(str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyGuideResponse)) {
            return false;
        }
        NearbyGuideResponse nearbyGuideResponse = (NearbyGuideResponse) obj;
        return Intrinsics.areEqual(this.guideDsl, nearbyGuideResponse.guideDsl) && this.guideTimeStamp == nearbyGuideResponse.guideTimeStamp;
    }

    public int hashCode() {
        String str = this.guideDsl;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.guideTimeStamp;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyGuideResponse(guideDsl=");
        sb.append(this.guideDsl);
        sb.append(", guideTimeStamp=");
        sb.append(this.guideTimeStamp);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getGuideDsl() {
        return this.guideDsl;
    }

    public final long getGuideTimeStamp() {
        return this.guideTimeStamp;
    }

    public NearbyGuideResponse() {
        this(null, 0L);
    }

    public final void setGuideDsl(String str) {
        this.guideDsl = str;
    }

    public final void setGuideTimeStamp(long j) {
        this.guideTimeStamp = j;
    }

    public NearbyGuideResponse(String str, long j) {
        this.guideDsl = str;
        this.guideTimeStamp = j;
    }
}
