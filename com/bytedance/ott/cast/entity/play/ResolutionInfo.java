package com.bytedance.ott.cast.entity.play;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ResolutionInfo {
    public boolean hasProxy;

    @SerializedName("url_expire")
    public int urlExpire;

    @SerializedName("url")
    public String url = "";

    @SerializedName("resolution")
    public String resolution = "";

    @SerializedName("show_resolution")
    public String showResolution = "";
    public String resolutionText = "";

    @SerializedName("pixel_count")
    public Long pixelCount = 0L;

    @SerializedName("video_width")
    public Integer videoWidth = 0;

    @SerializedName("video_height")
    public Integer videoHeight = 0;

    @SerializedName("ratio")
    public Float ratio = Float.valueOf(0.0f);

    public final boolean getHasProxy() {
        return this.hasProxy;
    }

    public final Long getPixelCount() {
        return this.pixelCount;
    }

    public final Float getRatio() {
        return this.ratio;
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final String getResolutionText() {
        return this.resolutionText;
    }

    public final String getShowResolution() {
        return this.showResolution;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getUrlExpire() {
        return this.urlExpire;
    }

    public final Integer getVideoHeight() {
        return this.videoHeight;
    }

    public final Integer getVideoWidth() {
        return this.videoWidth;
    }

    public int hashCode() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.url);
        sb.append(this.resolution);
        sb.append(this.showResolution);
        return StringBuilderCache.release(sb).hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResolutionInfo(url='");
        sb.append(this.url);
        sb.append("', resolution='");
        sb.append(this.resolution);
        sb.append("', showResolution='");
        sb.append(this.showResolution);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public final void setHasProxy(boolean z) {
        this.hasProxy = z;
    }

    public final void setPixelCount(Long l) {
        this.pixelCount = l;
    }

    public final void setRatio(Float f) {
        this.ratio = f;
    }

    public final void setResolution(String str) {
        this.resolution = str;
    }

    public final void setResolutionText(String str) {
        this.resolutionText = str;
    }

    public final void setShowResolution(String str) {
        this.showResolution = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setUrlExpire(int i) {
        this.urlExpire = i;
    }

    public final void setVideoHeight(Integer num) {
        this.videoHeight = num;
    }

    public final void setVideoWidth(Integer num) {
        this.videoWidth = num;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ResolutionInfo)) {
            return false;
        }
        ResolutionInfo resolutionInfo = (ResolutionInfo) obj;
        if (!Intrinsics.areEqual(this.url, resolutionInfo.url) || !Intrinsics.areEqual(this.resolution, resolutionInfo.resolution) || !Intrinsics.areEqual(this.showResolution, resolutionInfo.showResolution)) {
            return false;
        }
        return true;
    }
}
