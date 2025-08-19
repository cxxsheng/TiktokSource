package com.ss.android.ugc.aweme.video.simkit;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class VideoSmartSlideConfig {

    @SerializedName("min_value")
    public final MinValueConfig minValueConfig;

    @SerializedName("mode")
    public final String mode;

    @SerializedName("not_pre_render")
    public final Map<String, SlideConfig> notPreRenderConfig;

    @SerializedName("pre_render")
    public final Map<String, SlideConfig> preRenderConfig;

    @SerializedName("threshold")
    public final float threshold;

    public final VideoSmartSlideConfig copy(String str, float f, Map<String, SlideConfig> map, Map<String, SlideConfig> map2, MinValueConfig minValueConfig) {
        return new VideoSmartSlideConfig(str, f, map, map2, minValueConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoSmartSlideConfig)) {
            return false;
        }
        VideoSmartSlideConfig videoSmartSlideConfig = (VideoSmartSlideConfig) obj;
        return Intrinsics.areEqual(this.mode, videoSmartSlideConfig.mode) && Float.compare(this.threshold, videoSmartSlideConfig.threshold) == 0 && Intrinsics.areEqual(this.preRenderConfig, videoSmartSlideConfig.preRenderConfig) && Intrinsics.areEqual(this.notPreRenderConfig, videoSmartSlideConfig.notPreRenderConfig) && Intrinsics.areEqual(this.minValueConfig, videoSmartSlideConfig.minValueConfig);
    }

    public int hashCode() {
        String str = this.mode;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Float.floatToIntBits(this.threshold)) * 31;
        Map<String, SlideConfig> map = this.preRenderConfig;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, SlideConfig> map2 = this.notPreRenderConfig;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        MinValueConfig minValueConfig = this.minValueConfig;
        return iHashCode3 + (minValueConfig != null ? minValueConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoSmartSlideConfig(mode=");
        sb.append(this.mode);
        sb.append(", threshold=");
        sb.append(this.threshold);
        sb.append(", preRenderConfig=");
        sb.append(this.preRenderConfig);
        sb.append(", notPreRenderConfig=");
        sb.append(this.notPreRenderConfig);
        sb.append(", minValueConfig=");
        sb.append(this.minValueConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MinValueConfig getMinValueConfig() {
        return this.minValueConfig;
    }

    public final String getMode() {
        return this.mode;
    }

    public final Map<String, SlideConfig> getNotPreRenderConfig() {
        return this.notPreRenderConfig;
    }

    public final Map<String, SlideConfig> getPreRenderConfig() {
        return this.preRenderConfig;
    }

    public final float getThreshold() {
        return this.threshold;
    }

    public VideoSmartSlideConfig() {
        this(null, 0.0f, null, null, new MinValueConfig(false, false, false, false, false));
    }

    public VideoSmartSlideConfig(String str, float f, Map<String, SlideConfig> map, Map<String, SlideConfig> map2, MinValueConfig minValueConfig) {
        this.mode = str;
        this.threshold = f;
        this.preRenderConfig = map;
        this.notPreRenderConfig = map2;
        this.minValueConfig = minValueConfig;
    }
}
