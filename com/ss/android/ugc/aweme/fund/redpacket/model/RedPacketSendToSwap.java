package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RedPacketSendToSwap implements Serializable {

    @SerializedName("trans_to_participate")
    public boolean isTransToParticipate;

    @SerializedName("client_msg_id")
    public String msgIdFromServer = "";

    public final String getMsgIdFromServer() {
        return this.msgIdFromServer;
    }

    public final boolean isTransToParticipate() {
        return this.isTransToParticipate;
    }

    public final void setTransToParticipate(boolean z) {
        this.isTransToParticipate = z;
    }

    public final void setMsgIdFromServer(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.msgIdFromServer = str;
    }
}
