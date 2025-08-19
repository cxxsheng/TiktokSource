package com.ss.android.ugc.aweme.hamlet.impl.net;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes35.dex */
public class HamletBaseResponse {

    @SerializedName("base_resp")
    public final BaseResponse baseResp;

    public final BaseResponse getBaseResp() {
        return this.baseResp;
    }

    public final boolean isSuccess() {
        Integer code;
        BaseResponse baseResponse = this.baseResp;
        if (baseResponse == null || (code = baseResponse.getCode()) == null || code.intValue() != 0) {
            return false;
        }
        return true;
    }
}
