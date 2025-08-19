package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecompilation;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCompilationContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareCompilationState extends C05I4 {
    public final ShareCompilationContent content;
    public final Message msg;

    public final ShareCompilationContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ShareCompilationState copy(ShareCompilationContent shareCompilationContent, Message message) {
        return new ShareCompilationState(shareCompilationContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareCompilationState)) {
            return false;
        }
        ShareCompilationState shareCompilationState = (ShareCompilationState) obj;
        return Intrinsics.areEqual(this.content, shareCompilationState.content) && Intrinsics.areEqual(this.msg, shareCompilationState.msg);
    }

    public int hashCode() {
        ShareCompilationContent shareCompilationContent = this.content;
        int iHashCode = (shareCompilationContent == null ? 0 : shareCompilationContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareCompilationState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareCompilationContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public ShareCompilationState() {
        this(null, null);
    }

    public ShareCompilationState(ShareCompilationContent shareCompilationContent, Message message) {
        this.content = shareCompilationContent;
        this.msg = message;
    }
}
