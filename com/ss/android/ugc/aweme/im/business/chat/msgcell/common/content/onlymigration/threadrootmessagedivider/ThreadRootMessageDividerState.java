package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.threadrootmessagedivider;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.thread.ThreadRootMessageDividerContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ThreadRootMessageDividerState extends C05I4 {
    public final ThreadRootMessageDividerContent content;
    public final Message msg;

    public final ThreadRootMessageDividerContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ThreadRootMessageDividerState copy(ThreadRootMessageDividerContent threadRootMessageDividerContent, Message message) {
        return new ThreadRootMessageDividerState(threadRootMessageDividerContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThreadRootMessageDividerState)) {
            return false;
        }
        ThreadRootMessageDividerState threadRootMessageDividerState = (ThreadRootMessageDividerState) obj;
        return Intrinsics.areEqual(this.content, threadRootMessageDividerState.content) && Intrinsics.areEqual(this.msg, threadRootMessageDividerState.msg);
    }

    public int hashCode() {
        ThreadRootMessageDividerContent threadRootMessageDividerContent = this.content;
        int iHashCode = (threadRootMessageDividerContent == null ? 0 : threadRootMessageDividerContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadRootMessageDividerState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ThreadRootMessageDividerContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public ThreadRootMessageDividerState() {
        this(null, null);
    }

    public ThreadRootMessageDividerState(ThreadRootMessageDividerContent threadRootMessageDividerContent, Message message) {
        this.content = threadRootMessageDividerContent;
        this.msg = message;
    }
}
