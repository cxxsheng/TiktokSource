package com.ss.android.ugc.aweme.sandbox.net;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes40.dex */
public class BindAwemeUserResponse extends BaseResponse {

    @SerializedName("code")
    public int code;

    @SerializedName("msg")
    public String msg;

    public int getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
