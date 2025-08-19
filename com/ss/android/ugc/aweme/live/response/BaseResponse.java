package com.ss.android.ugc.aweme.live.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.live.response.Extra;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes16.dex */
public class BaseResponse<T, R extends Extra> {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public R LIZIZ;

    @SerializedName("data")
    public T data;
}
