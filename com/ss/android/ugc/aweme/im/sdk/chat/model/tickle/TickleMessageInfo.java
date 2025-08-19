package com.ss.android.ugc.aweme.im.sdk.chat.model.tickle;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public final class TickleMessageInfo {

    @SerializedName("is_custom_content")
    public final Boolean isCustomContent;

    @SerializedName("tickle_sender")
    public final String sender = "";

    @SerializedName("tickle_receiver")
    public final String receiver = "";

    public final String getReceiver() {
        return this.receiver;
    }

    public final String getSender() {
        return this.sender;
    }

    public final Boolean isCustomContent() {
        return this.isCustomContent;
    }
}
