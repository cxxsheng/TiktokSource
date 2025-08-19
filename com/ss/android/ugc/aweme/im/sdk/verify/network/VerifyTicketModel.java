package com.ss.android.ugc.aweme.im.sdk.verify.network;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes31.dex */
public final class VerifyTicketModel extends BaseResponse {

    @SerializedName("ticket")
    public final String a;

    public final String LJJLIIIJLJLI() {
        return this.a;
    }

    public VerifyTicketModel() {
        this(null);
    }

    public VerifyTicketModel(String str) {
        this.a = str;
    }
}
