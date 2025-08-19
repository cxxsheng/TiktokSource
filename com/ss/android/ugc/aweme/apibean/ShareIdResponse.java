package com.ss.android.ugc.aweme.apibean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes22.dex */
public final class ShareIdResponse extends BaseResponse {

    @SerializedName("share_id")
    public String a;

    public final String getShareId() {
        return this.a;
    }
}
