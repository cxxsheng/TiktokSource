package com.ss.android.ugc.aweme.feeback;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes21.dex */
public final class UploadResultResponse extends BaseResponse {

    @SerializedName("statusCode")
    public final int a;

    @SerializedName("statusMsg")
    public final String b;

    public final int getStatusCode() {
        return this.a;
    }

    public UploadResultResponse() {
        this(0, null);
    }

    public UploadResultResponse(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
