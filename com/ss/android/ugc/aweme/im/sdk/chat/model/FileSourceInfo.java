package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class FileSourceInfo implements Serializable {

    @SerializedName("message_create_time")
    public Long messageCreateTime;

    @SerializedName("message_sender_uid")
    public Long messageSenderUid;

    @SerializedName("server_message_id")
    public Long serverMessageId;

    public final Long getMessageCreateTime() {
        return this.messageCreateTime;
    }

    public final Long getMessageSenderUid() {
        return this.messageSenderUid;
    }

    public final Long getServerMessageId() {
        return this.serverMessageId;
    }

    public final void setMessageCreateTime(Long l) {
        this.messageCreateTime = l;
    }

    public final void setMessageSenderUid(Long l) {
        this.messageSenderUid = l;
    }

    public final void setServerMessageId(Long l) {
        this.serverMessageId = l;
    }
}
