package com.ss.android.ugc.aweme.userservice.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes18.dex */
public final class BlockUserResponse extends BaseResponse {

    @SerializedName("block_status")
    public int a;

    public final int getBlockStatus() {
        return this.a;
    }
}
