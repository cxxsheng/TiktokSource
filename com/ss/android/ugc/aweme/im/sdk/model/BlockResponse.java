package com.ss.android.ugc.aweme.im.sdk.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes31.dex */
public class BlockResponse extends BaseResponse {

    @SerializedName("block_status")
    public int blockStaus;

    public int getBlockStaus() {
        return this.blockStaus;
    }

    public void setBlockStaus(int i) {
        this.blockStaus = i;
    }
}
