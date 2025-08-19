package com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes13.dex */
public final class SetJoinGroupGiftResponse extends BaseResponse {

    @SerializedName("update_status")
    public final int a = UpdateGiftStatus.StatusFail.getValue();

    public final int LJJLIIIJLJLI() {
        return this.a;
    }
}
