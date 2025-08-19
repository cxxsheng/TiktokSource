package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.comment;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommentState extends C05I4 {
    public final CommentContent content;
    public final Message msg;
    public final boolean validate;

    public final CommentContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final boolean component3$im_chatroom_base_release() {
        return this.validate;
    }

    public final CommentState copy(CommentContent commentContent, Message message, boolean z) {
        return new CommentState(commentContent, message, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentState)) {
            return false;
        }
        CommentState commentState = (CommentState) obj;
        return Intrinsics.areEqual(this.content, commentState.content) && Intrinsics.areEqual(this.msg, commentState.msg) && this.validate == commentState.validate;
    }

    public int hashCode() {
        CommentContent commentContent = this.content;
        int iHashCode = (commentContent == null ? 0 : commentContent.hashCode()) * 31;
        Message message = this.msg;
        return ((iHashCode + (message != null ? message.hashCode() : 0)) * 31) + (this.validate ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", validate=");
        sb.append(this.validate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CommentContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public final boolean getValidate$im_chatroom_base_release() {
        return this.validate;
    }

    public CommentState() {
        this(null, null, true);
    }

    public CommentState(CommentContent commentContent, Message message, boolean z) {
        this.content = commentContent;
        this.msg = message;
        this.validate = z;
    }
}
