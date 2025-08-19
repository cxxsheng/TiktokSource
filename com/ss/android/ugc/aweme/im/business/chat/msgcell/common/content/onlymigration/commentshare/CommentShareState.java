package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commentshare;

import X.C05I4;
import X.C571550MNa;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommentShareState extends C05I4 {
    public final CommentShareContent content;
    public final boolean isSelfMessage;
    public final Message message;
    public final boolean showMsgBubble;
    public final C571550MNa splitData;

    public final CommentShareState copy(Message message, CommentShareContent commentShareContent, boolean z, C571550MNa c571550MNa, boolean z2) {
        return new CommentShareState(message, commentShareContent, z, c571550MNa, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentShareState)) {
            return false;
        }
        CommentShareState commentShareState = (CommentShareState) obj;
        return Intrinsics.areEqual(this.message, commentShareState.message) && Intrinsics.areEqual(this.content, commentShareState.content) && this.isSelfMessage == commentShareState.isSelfMessage && Intrinsics.areEqual(this.splitData, commentShareState.splitData) && this.showMsgBubble == commentShareState.showMsgBubble;
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        CommentShareContent commentShareContent = this.content;
        int iHashCode2 = (((iHashCode + (commentShareContent == null ? 0 : commentShareContent.hashCode())) * 31) + (this.isSelfMessage ? 1231 : 1237)) * 31;
        C571550MNa c571550MNa = this.splitData;
        return ((iHashCode2 + (c571550MNa != null ? c571550MNa.hashCode() : 0)) * 31) + (this.showMsgBubble ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentShareState(message=");
        sb.append(this.message);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", isSelfMessage=");
        sb.append(this.isSelfMessage);
        sb.append(", splitData=");
        sb.append(this.splitData);
        sb.append(", showMsgBubble=");
        sb.append(this.showMsgBubble);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CommentShareContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final boolean getShowMsgBubble() {
        return this.showMsgBubble;
    }

    public final C571550MNa getSplitData() {
        return this.splitData;
    }

    public final boolean isSelfMessage() {
        return this.isSelfMessage;
    }

    public CommentShareState() {
        this(null, null, false, null, false);
    }

    public CommentShareState(Message message, CommentShareContent commentShareContent, boolean z, C571550MNa c571550MNa, boolean z2) {
        this.message = message;
        this.content = commentShareContent;
        this.isSelfMessage = z;
        this.splitData = c571550MNa;
        this.showMsgBubble = z2;
    }
}
