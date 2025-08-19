package com.ss.android.ugc.aweme.im.b2c.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes31.dex */
public final class ConsultingModeQualifiedResponse extends BaseResponse {

    @SerializedName("qualified")
    public boolean a;

    @SerializedName("hint_img_url")
    public String b;

    @SerializedName("experimental_status")
    public Integer c;

    @SerializedName("config")
    public ConsultingModeGuideConfig d;

    @SerializedName("tag_guide_config")
    public ConsultingTagGuideConfig e;

    public final ConsultingModeGuideConfig LJJLIIIJLJLI() {
        return this.d;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final String LJJLIIJ() {
        return this.b;
    }

    public final boolean LJJLJ() {
        return this.a;
    }

    public final ConsultingTagGuideConfig LJJLJLI() {
        return this.e;
    }
}
