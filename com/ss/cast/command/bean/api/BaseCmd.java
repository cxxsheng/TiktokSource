package com.ss.cast.command.bean.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.cast.command.bean.api.Cmd;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes43.dex */
public class BaseCmd<T extends Cmd> {

    @SerializedName("body")
    public T body;

    @SerializedName("connectId")
    public String connectId;

    @SerializedName(MiPushMessage.KEY_MESSAGE_ID)
    public String messageId;

    @SerializedName("version")
    public int version = 1;

    public T getBody() {
        return this.body;
    }

    public String getConnectId() {
        return this.connectId;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseCmd{version=");
        sb.append(this.version);
        sb.append(", messageId='");
        sb.append(this.messageId);
        sb.append('\'');
        sb.append(", connectId='");
        sb.append(this.connectId);
        sb.append('\'');
        sb.append(", body='");
        sb.append(this.body);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBody(T t2) {
        this.body = t2;
    }

    public void setConnectId(String str) {
        this.connectId = str;
    }

    public void setMessageId(String str) {
        this.messageId = str;
    }

    public BaseCmd(String str) {
        this.messageId = str;
    }
}
