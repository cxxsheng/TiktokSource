package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class VideoCompileParam implements Serializable {

    @SerializedName("normal_video")
    public final VideoParamLimit normal;

    @SerializedName("origin_video")
    public final VideoParamLimit origin;

    public final VideoParamLimit getNormal() {
        return this.normal;
    }

    public final VideoParamLimit getOrigin() {
        return this.origin;
    }

    public VideoCompileParam() {
        this(new VideoParamLimit(30, Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), 1080, 120, Float.valueOf(2.5f)), new VideoParamLimit(30, Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), 1080, 120, Float.valueOf(6.0f)));
    }

    public VideoCompileParam(VideoParamLimit videoParamLimit, VideoParamLimit videoParamLimit2) {
        this.normal = videoParamLimit;
        this.origin = videoParamLimit2;
    }
}
