package com.ss.android.ugc.aweme.im.security.detectors.skyeye;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;

/* loaded from: classes38.dex */
public final class InterventionConfigModel extends BaseResponse {

    @SerializedName("biz_scene")
    public final String a;

    @SerializedName("statusCode")
    public final Integer b;

    @SerializedName("statusMsg")
    public final String c;

    @SerializedName("toast_code")
    public final String d;

    @SerializedName("toast_config")
    public final ImSecurityInterventionConfig e;

    public final String LJJLIIIJLJLI() {
        return this.a;
    }

    public final ImSecurityInterventionConfig LJJLIIIJLLLLLLLZ() {
        return this.e;
    }

    public InterventionConfigModel() {
        this(null, null, null, null, null);
    }

    public InterventionConfigModel(String str, Integer num, String str2, String str3, ImSecurityInterventionConfig imSecurityInterventionConfig) {
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = str3;
        this.e = imSecurityInterventionConfig;
    }
}
