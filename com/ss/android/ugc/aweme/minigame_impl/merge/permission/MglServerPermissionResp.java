package com.ss.android.ugc.aweme.minigame_impl.merge.permission;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes44.dex */
public final class MglServerPermissionResp<T> extends BaseResponse {

    @SerializedName("data")
    public T a;

    @SerializedName("err_no")
    public int b;

    @SerializedName("err_msg")
    public String c;

    public final T getData() {
        return this.a;
    }

    public final String getErrMsg() {
        return this.c;
    }

    public final int getErrNo() {
        return this.b;
    }
}
