package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes.dex */
public final class IMAigcTaskResponse extends BaseResponse {

    @SerializedName("result_schema")
    public final String a;

    public final String getSchema() {
        return this.a;
    }

    public IMAigcTaskResponse() {
        this(null);
    }

    public IMAigcTaskResponse(String str) {
        this.a = str;
    }
}
