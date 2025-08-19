package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.closeFriend;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ApplyCloseFriendCardContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ApplyCloseFriendState extends C05I4 {
    public final ApplyCloseFriendCardContent content;
    public final Message msg;

    public final ApplyCloseFriendCardContent component1$im_single_impl_release() {
        return this.content;
    }

    public final Message component2$im_single_impl_release() {
        return this.msg;
    }

    public final ApplyCloseFriendState copy(ApplyCloseFriendCardContent applyCloseFriendCardContent, Message message) {
        return new ApplyCloseFriendState(applyCloseFriendCardContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApplyCloseFriendState)) {
            return false;
        }
        ApplyCloseFriendState applyCloseFriendState = (ApplyCloseFriendState) obj;
        return Intrinsics.areEqual(this.content, applyCloseFriendState.content) && Intrinsics.areEqual(this.msg, applyCloseFriendState.msg);
    }

    public int hashCode() {
        ApplyCloseFriendCardContent applyCloseFriendCardContent = this.content;
        int iHashCode = (applyCloseFriendCardContent == null ? 0 : applyCloseFriendCardContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplyCloseFriendState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ApplyCloseFriendCardContent getContent$im_single_impl_release() {
        return this.content;
    }

    public final Message getMsg$im_single_impl_release() {
        return this.msg;
    }

    public ApplyCloseFriendState() {
        this(null, null);
    }

    public ApplyCloseFriendState(ApplyCloseFriendCardContent applyCloseFriendCardContent, Message message) {
        this.content = applyCloseFriendCardContent;
        this.msg = message;
    }
}
