package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.transfergroup;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TransferGroupState extends C05I4 {
    public final TransferGroupContent content;
    public final Message msg;

    public final TransferGroupContent component1$aweme_fund_impl_release() {
        return this.content;
    }

    public final Message component2$aweme_fund_impl_release() {
        return this.msg;
    }

    public final TransferGroupState copy(TransferGroupContent transferGroupContent, Message message) {
        return new TransferGroupState(transferGroupContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransferGroupState)) {
            return false;
        }
        TransferGroupState transferGroupState = (TransferGroupState) obj;
        return Intrinsics.areEqual(this.content, transferGroupState.content) && Intrinsics.areEqual(this.msg, transferGroupState.msg);
    }

    public int hashCode() {
        TransferGroupContent transferGroupContent = this.content;
        int iHashCode = (transferGroupContent == null ? 0 : transferGroupContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferGroupState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TransferGroupContent getContent$aweme_fund_impl_release() {
        return this.content;
    }

    public final Message getMsg$aweme_fund_impl_release() {
        return this.msg;
    }

    public TransferGroupState() {
        this(null, null);
    }

    public TransferGroupState(TransferGroupContent transferGroupContent, Message message) {
        this.content = transferGroupContent;
        this.msg = message;
    }
}
