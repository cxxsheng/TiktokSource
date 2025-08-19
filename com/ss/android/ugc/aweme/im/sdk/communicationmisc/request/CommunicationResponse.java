package com.ss.android.ugc.aweme.im.sdk.communicationmisc.request;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.hello.RecHelloResponse;

/* loaded from: classes31.dex */
public final class CommunicationResponse extends BaseResponse {

    @SerializedName("rec_hello_response")
    public RecHelloResponse a;

    @SerializedName("ai_chat_agreement_status_response")
    public AIChatAgreementStatusResponse b;

    @SerializedName("read_once_switch_response")
    public SeeOnceCommunicationResponse c;

    public final AIChatAgreementStatusResponse LJJLIIIJLJLI() {
        return this.b;
    }

    public final RecHelloResponse LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final SeeOnceCommunicationResponse LJJLIIJ() {
        return this.c;
    }
}
