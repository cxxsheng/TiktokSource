package com.bytedance.android.xr.ringtone.net.data.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes5.dex */
public class XrRingToneBaseResponse extends BaseResponse {

    @SerializedName("err_no")
    public int a;

    @SerializedName("err_tips")
    public String b;

    public final boolean isSuccess() {
        if (this.a == 0) {
            return true;
        }
        return false;
    }
}
