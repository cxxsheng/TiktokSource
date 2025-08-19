package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.io.Serializable;

/* loaded from: classes36.dex */
public final class VideoParamLimit implements Serializable {

    @SerializedName("compress_rate")
    public final Integer compressRate;

    @SerializedName("max_bitrate")
    public final Float maxBps;

    @SerializedName("max_fps")
    public final Integer maxFps;

    @SerializedName("max_video_height")
    public final Integer max_height;

    @SerializedName("max_video_width")
    public final Integer max_width;

    public final Integer getCompressRate() {
        return this.compressRate;
    }

    public final Float getMaxBps() {
        return this.maxBps;
    }

    public final Integer getMaxFps() {
        return this.maxFps;
    }

    public final Integer getMax_height() {
        return this.max_height;
    }

    public final Integer getMax_width() {
        return this.max_width;
    }

    public VideoParamLimit() {
        this(30, Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), 1080, 120, Float.valueOf(2.5f));
    }

    public VideoParamLimit(Integer num, Integer num2, Integer num3, Integer num4, Float f) {
        this.maxFps = num;
        this.max_width = num2;
        this.max_height = num3;
        this.compressRate = num4;
        this.maxBps = f;
    }
}
