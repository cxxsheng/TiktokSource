package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.invited;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DirectInviteContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DirectInviteState extends C05I4 {
    public final DirectInviteContent content;
    public final Message msg;

    public final DirectInviteContent component1$im_single_impl_release() {
        return this.content;
    }

    public final Message component2$im_single_impl_release() {
        return this.msg;
    }

    public final DirectInviteState copy(DirectInviteContent directInviteContent, Message message) {
        return new DirectInviteState(directInviteContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DirectInviteState)) {
            return false;
        }
        DirectInviteState directInviteState = (DirectInviteState) obj;
        return Intrinsics.areEqual(this.content, directInviteState.content) && Intrinsics.areEqual(this.msg, directInviteState.msg);
    }

    public int hashCode() {
        DirectInviteContent directInviteContent = this.content;
        int iHashCode = (directInviteContent == null ? 0 : directInviteContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DirectInviteState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DirectInviteContent getContent$im_single_impl_release() {
        return this.content;
    }

    public final Message getMsg$im_single_impl_release() {
        return this.msg;
    }

    public DirectInviteState() {
        this(null, null);
    }

    public DirectInviteState(DirectInviteContent directInviteContent, Message message) {
        this.content = directInviteContent;
        this.msg = message;
    }
}
