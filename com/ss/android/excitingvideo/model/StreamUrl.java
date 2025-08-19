package com.ss.android.excitingvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class StreamUrl {

    @SerializedName("default_resolution")
    public final String defaultResolution;

    @SerializedName("live_core_sdk_data")
    public final LiveCoreSdkData liveCoreSdkData;

    public final StreamUrl copy(LiveCoreSdkData liveCoreSdkData, String str) {
        return new StreamUrl(liveCoreSdkData, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreamUrl)) {
            return false;
        }
        StreamUrl streamUrl = (StreamUrl) obj;
        return Intrinsics.areEqual(this.liveCoreSdkData, streamUrl.liveCoreSdkData) && Intrinsics.areEqual(this.defaultResolution, streamUrl.defaultResolution);
    }

    public int hashCode() {
        LiveCoreSdkData liveCoreSdkData = this.liveCoreSdkData;
        int iHashCode = (liveCoreSdkData == null ? 0 : liveCoreSdkData.hashCode()) * 31;
        String str = this.defaultResolution;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamUrl(liveCoreSdkData=");
        sb.append(this.liveCoreSdkData);
        sb.append(", defaultResolution=");
        sb.append(this.defaultResolution);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDefaultResolution() {
        return this.defaultResolution;
    }

    public final LiveCoreSdkData getLiveCoreSdkData() {
        return this.liveCoreSdkData;
    }

    public StreamUrl() {
        this(null, null);
    }

    public StreamUrl(LiveCoreSdkData liveCoreSdkData, String str) {
        this.liveCoreSdkData = liveCoreSdkData;
        this.defaultResolution = str;
    }
}
