package com.ss.android.ugc.aweme.plugin.xground.player.depend;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes53.dex */
public final class XGroundXTokenResponseV2 extends BaseResponse {

    @SerializedName("code")
    public Integer a = -1;

    @SerializedName("x_token")
    public String b = "";

    public final Integer getCode() {
        return this.a;
    }

    public final String getToken() {
        return this.b;
    }
}
