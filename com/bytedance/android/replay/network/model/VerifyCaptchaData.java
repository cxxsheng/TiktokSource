package com.bytedance.android.replay.network.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes13.dex */
public class VerifyCaptchaData implements Serializable {

    @SerializedName("captcha")
    public String captcha;

    @SerializedName("desc_url")
    public String desc_url;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("error_code")
    public int error_code;

    @SerializedName("verify_center_decision_conf")
    public String verify_center_decision_conf;
}
