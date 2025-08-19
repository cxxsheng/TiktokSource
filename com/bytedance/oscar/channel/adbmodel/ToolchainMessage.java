package com.bytedance.oscar.channel.adbmodel;

/* loaded from: classes50.dex */
public final class ToolchainMessage {
    public String type = "";
    public String message = "";
    public MessageData data = new MessageData();

    public final MessageData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getType() {
        return this.type;
    }

    public final void setData(MessageData messageData) {
        this.data = messageData;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
