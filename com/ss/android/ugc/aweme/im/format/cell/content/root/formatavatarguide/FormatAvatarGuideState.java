package com.ss.android.ugc.aweme.im.format.cell.content.root.formatavatarguide;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FormatAvatarGuideState extends C05I4 {
    public final TextContent content;
    public final Message msg;

    public final FormatAvatarGuideState copy(Message message, TextContent textContent) {
        return new FormatAvatarGuideState(message, textContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FormatAvatarGuideState)) {
            return false;
        }
        FormatAvatarGuideState formatAvatarGuideState = (FormatAvatarGuideState) obj;
        return Intrinsics.areEqual(this.msg, formatAvatarGuideState.msg) && Intrinsics.areEqual(this.content, formatAvatarGuideState.content);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        TextContent textContent = this.content;
        return iHashCode + (textContent != null ? textContent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatAvatarGuideState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TextContent getContent() {
        return this.content;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public FormatAvatarGuideState() {
        this(null, null);
    }

    public FormatAvatarGuideState(Message message, TextContent textContent) {
        this.msg = message;
        this.content = textContent;
    }
}
