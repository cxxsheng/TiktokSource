package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterchatfromvideocommentlink;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterChatFromVideoCommentLinkContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EnterChatFromVideoCommentLinkState extends EnterpriseMessageCardBaseState {
    public final EnterChatFromVideoCommentLinkContent content;
    public final Message msg;

    public final EnterChatFromVideoCommentLinkState copy(EnterChatFromVideoCommentLinkContent enterChatFromVideoCommentLinkContent, Message message) {
        return new EnterChatFromVideoCommentLinkState(enterChatFromVideoCommentLinkContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterChatFromVideoCommentLinkState)) {
            return false;
        }
        EnterChatFromVideoCommentLinkState enterChatFromVideoCommentLinkState = (EnterChatFromVideoCommentLinkState) obj;
        return Intrinsics.areEqual(this.content, enterChatFromVideoCommentLinkState.content) && Intrinsics.areEqual(this.msg, enterChatFromVideoCommentLinkState.msg);
    }

    public int hashCode() {
        EnterChatFromVideoCommentLinkContent enterChatFromVideoCommentLinkContent = this.content;
        int iHashCode = (enterChatFromVideoCommentLinkContent == null ? 0 : enterChatFromVideoCommentLinkContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterChatFromVideoCommentLinkState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public EnterChatFromVideoCommentLinkContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState
    public Message getMsg() {
        return this.msg;
    }

    public EnterChatFromVideoCommentLinkState() {
        this(null, null);
    }

    public EnterChatFromVideoCommentLinkState(EnterChatFromVideoCommentLinkContent enterChatFromVideoCommentLinkContent, Message message) {
        super(enterChatFromVideoCommentLinkContent, message);
        this.content = enterChatFromVideoCommentLinkContent;
        this.msg = message;
    }
}
