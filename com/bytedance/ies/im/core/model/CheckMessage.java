package com.bytedance.ies.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CheckMessage implements Serializable {

    @SerializedName("msg_content")
    public final CheckContent content;

    @SerializedName("msg_type")
    public final int msgType;

    public final CheckMessage copy(int i, CheckContent checkContent) {
        return new CheckMessage(i, checkContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckMessage)) {
            return false;
        }
        CheckMessage checkMessage = (CheckMessage) obj;
        return this.msgType == checkMessage.msgType && Intrinsics.areEqual(this.content, checkMessage.content);
    }

    public int hashCode() {
        int i = this.msgType * 31;
        CheckContent checkContent = this.content;
        return i + (checkContent == null ? 0 : checkContent.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckMessage(msgType=");
        sb.append(this.msgType);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CheckContent getContent() {
        return this.content;
    }

    public final int getMsgType() {
        return this.msgType;
    }

    public CheckMessage(int i, CheckContent checkContent) {
        this.msgType = i;
        this.content = checkContent;
    }
}
