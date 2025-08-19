package com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.incentivechat;

import X.C563040Lvv;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes6.dex */
public final class IncentiveCardResponseWrapper extends BaseResponse {

    @SerializedName("incentive_card_response")
    public final C563040Lvv a;

    public final C563040Lvv LJJLIIIJLJLI() {
        return this.a;
    }

    public IncentiveCardResponseWrapper() {
        this(null);
    }

    public IncentiveCardResponseWrapper(C563040Lvv c563040Lvv) {
        this.a = c563040Lvv;
    }
}
