package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.io.Serializable;

/* loaded from: classes40.dex */
public final class VideoCompileParamWrapper implements Serializable {

    @SerializedName("Android_trans_parm")
    public final VideoCompileParam realParam;

    public final VideoCompileParam getRealParam() {
        return this.realParam;
    }

    public VideoCompileParamWrapper() {
        this(new VideoCompileParam(new VideoParamLimit(30, Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), 1080, 120, Float.valueOf(2.5f)), new VideoParamLimit(30, Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), 1080, 120, Float.valueOf(6.0f))));
    }

    public VideoCompileParamWrapper(VideoCompileParam videoCompileParam) {
        this.realParam = videoCompileParam;
    }
}
