package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.guidesticktopmsg;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GuideStickTopMsgState extends C05I4 {
    public final TextContent content;
    public final Message msg;

    public final TextContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final GuideStickTopMsgState copy(TextContent textContent, Message message) {
        return new GuideStickTopMsgState(textContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuideStickTopMsgState)) {
            return false;
        }
        GuideStickTopMsgState guideStickTopMsgState = (GuideStickTopMsgState) obj;
        return Intrinsics.areEqual(this.content, guideStickTopMsgState.content) && Intrinsics.areEqual(this.msg, guideStickTopMsgState.msg);
    }

    public int hashCode() {
        TextContent textContent = this.content;
        int iHashCode = (textContent == null ? 0 : textContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideStickTopMsgState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TextContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public GuideStickTopMsgState() {
        this(null, null);
    }

    public GuideStickTopMsgState(TextContent textContent, Message message) {
        this.content = textContent;
        this.msg = message;
    }
}
