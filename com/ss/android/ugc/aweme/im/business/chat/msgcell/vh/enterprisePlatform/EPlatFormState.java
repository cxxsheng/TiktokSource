package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.enterprisePlatform;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EPlatformCardContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EPlatFormState extends C05I4 {
    public final EPlatformCardContent content;
    public final Message msg;

    public final EPlatformCardContent component1$im_single_impl_release() {
        return this.content;
    }

    public final Message component2$im_single_impl_release() {
        return this.msg;
    }

    public final EPlatFormState copy(EPlatformCardContent ePlatformCardContent, Message message) {
        return new EPlatFormState(ePlatformCardContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EPlatFormState)) {
            return false;
        }
        EPlatFormState ePlatFormState = (EPlatFormState) obj;
        return Intrinsics.areEqual(this.content, ePlatFormState.content) && Intrinsics.areEqual(this.msg, ePlatFormState.msg);
    }

    public int hashCode() {
        EPlatformCardContent ePlatformCardContent = this.content;
        int iHashCode = (ePlatformCardContent == null ? 0 : ePlatformCardContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EPlatFormState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final EPlatformCardContent getContent$im_single_impl_release() {
        return this.content;
    }

    public final Message getMsg$im_single_impl_release() {
        return this.msg;
    }

    public EPlatFormState() {
        this(null, null);
    }

    public EPlatFormState(EPlatformCardContent ePlatformCardContent, Message message) {
        this.content = ePlatformCardContent;
        this.msg = message;
    }
}
