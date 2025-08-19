package com.ss.android.ugc.aweme.im.format.rips.profit.voicechat.card;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FormatVoiceChatState extends C05I4 {
    public final FormatVoiceChatContent content;
    public final boolean isSelfMessage;
    public final Message msg;

    public final FormatVoiceChatState copy(Message message, FormatVoiceChatContent formatVoiceChatContent, boolean z) {
        return new FormatVoiceChatState(message, formatVoiceChatContent, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FormatVoiceChatState)) {
            return false;
        }
        FormatVoiceChatState formatVoiceChatState = (FormatVoiceChatState) obj;
        return Intrinsics.areEqual(this.msg, formatVoiceChatState.msg) && Intrinsics.areEqual(this.content, formatVoiceChatState.content) && this.isSelfMessage == formatVoiceChatState.isSelfMessage;
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        FormatVoiceChatContent formatVoiceChatContent = this.content;
        return ((iHashCode + (formatVoiceChatContent != null ? formatVoiceChatContent.hashCode() : 0)) * 31) + (this.isSelfMessage ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatVoiceChatState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", isSelfMessage=");
        sb.append(this.isSelfMessage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FormatVoiceChatContent getContent() {
        return this.content;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final boolean isSelfMessage() {
        return this.isSelfMessage;
    }

    public FormatVoiceChatState() {
        this(null, null, false);
    }

    public FormatVoiceChatState(Message message, FormatVoiceChatContent formatVoiceChatContent, boolean z) {
        this.msg = message;
        this.content = formatVoiceChatContent;
        this.isSelfMessage = z;
    }
}
