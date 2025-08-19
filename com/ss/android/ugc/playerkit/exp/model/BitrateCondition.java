package com.ss.android.ugc.playerkit.exp.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes36.dex */
public class BitrateCondition {

    @SerializedName("allow_hdr_video")
    public final boolean hdrEnable;

    @SerializedName("enable_sr")
    public final boolean enable = true;

    @SerializedName("max_video_width")
    public final int maxWidth = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    @SerializedName("max_video_height")
    public final int maxHeight = ReportExperiment.REPORT_RANDOM_MAX;

    @SerializedName("max_fps")
    public final int maxFPS = 90;

    @SerializedName("max_bitrate")
    public final int maxBitrate = 10000000;

    @SerializedName("max_resolution")
    public final int maxResolution = 1080;

    @SerializedName("allow_codec_type")
    public final int allowCodecType = 7;

    public int getAllowCodecType() {
        return this.allowCodecType;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public boolean getHdrEnable() {
        return this.hdrEnable;
    }

    public int getMaxBitrate() {
        return this.maxBitrate;
    }

    public int getMaxFPS() {
        return this.maxFPS;
    }

    public int getMaxHeight() {
        return this.maxHeight;
    }

    public int getMaxResolution() {
        return this.maxResolution;
    }

    public int getMaxWidth() {
        return this.maxWidth;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BitrateCondition(enable=");
        sb.append(this.enable);
        sb.append(", maxWidth=");
        sb.append(getMaxWidth());
        sb.append(", maxHeight=");
        sb.append(getMaxHeight());
        sb.append(", maxFPS=");
        sb.append(getMaxFPS());
        sb.append(", maxBitrate=");
        sb.append(getMaxBitrate());
        sb.append(", maxResolution=");
        sb.append(getMaxResolution());
        sb.append(", allowCodecType=");
        sb.append(getAllowCodecType());
        sb.append(", hdrEnable=");
        sb.append(getHdrEnable());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
