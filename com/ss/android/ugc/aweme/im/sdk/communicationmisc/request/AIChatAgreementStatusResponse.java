package com.ss.android.ugc.aweme.im.sdk.communicationmisc.request;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;

/* loaded from: classes45.dex */
public final class AIChatAgreementStatusResponse extends BaseResponse {

    @SerializedName("agreement_status")
    public int a;

    @SerializedName("agreement_status_v2")
    public Map<String, Integer> b;

    public final Map<String, Integer> LJJLIIIJLJLI() {
        return this.b;
    }
}
