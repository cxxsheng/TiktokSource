package com.ss.android.ugc.aweme.socialnotice.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes6.dex */
public final class BlockResponse extends BaseResponse {

    @SerializedName("block_status")
    public int blockStatus;

    public static /* synthetic */ void getBlockStatus$annotations() {
    }

    public final int getBlockStatus() {
        return this.blockStatus;
    }

    public final void setBlockStatus(int i) {
        this.blockStatus = i;
    }
}
