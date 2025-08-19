package com.ss.android.ugc.aweme.im.security.detectors.skyeye.global;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig;

/* loaded from: classes38.dex */
public final class SkyEyeInterventionModel extends BaseResponse {

    @SerializedName("process_type")
    public final Integer a;

    @SerializedName("config")
    public final SkyEyeContentConfig b;

    public final SkyEyeContentConfig LJJLIIIJLJLI() {
        return this.b;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public SkyEyeInterventionModel() {
        this(0, null);
    }

    public SkyEyeInterventionModel(Integer num, SkyEyeContentConfig skyEyeContentConfig) {
        this.a = num;
        this.b = skyEyeContentConfig;
    }
}
