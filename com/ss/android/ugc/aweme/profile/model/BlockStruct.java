package com.ss.android.ugc.aweme.profile.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes33.dex */
public class BlockStruct extends BaseResponse {

    @SerializedName("block_status")
    public int blockStatus;

    public int getBlockStatus() {
        return this.blockStatus;
    }

    public void setBlockStatus(int i) {
        this.blockStatus = i;
    }
}
