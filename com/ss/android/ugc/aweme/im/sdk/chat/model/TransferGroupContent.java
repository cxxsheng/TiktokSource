package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C568800MCl;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes6.dex */
public final class TransferGroupContent extends TransferContent {

    @SerializedName("receiver_uid")
    public String receiverUid;

    @SerializedName("sender_uid")
    public String senderUid;

    @SerializedName("third_party_hint")
    public String thirdPartyHint;

    public final String getReceiverUid() {
        return this.receiverUid;
    }

    public final String getSenderUid() {
        return this.senderUid;
    }

    public final String getThirdPartyHint() {
        return this.thirdPartyHint;
    }

    public final boolean isSender() {
        return C568800MCl.LJII(this.senderUid);
    }

    public final boolean isThirdParty() {
        if (!C568800MCl.LJII(this.senderUid) && !C568800MCl.LJII(this.receiverUid)) {
            return true;
        }
        return false;
    }

    public final void setReceiverUid(String str) {
        this.receiverUid = str;
    }

    public final void setSenderUid(String str) {
        this.senderUid = str;
    }

    public final void setThirdPartyHint(String str) {
        this.thirdPartyHint = str;
    }
}
