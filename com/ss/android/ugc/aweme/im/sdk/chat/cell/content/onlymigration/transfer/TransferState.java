package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.transfer;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TransferState extends C05I4 {
    public final TransferContent content;
    public final Message msg;

    public final TransferContent component1$aweme_fund_impl_release() {
        return this.content;
    }

    public final Message component2$aweme_fund_impl_release() {
        return this.msg;
    }

    public final TransferState copy(TransferContent transferContent, Message message) {
        return new TransferState(transferContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransferState)) {
            return false;
        }
        TransferState transferState = (TransferState) obj;
        return Intrinsics.areEqual(this.content, transferState.content) && Intrinsics.areEqual(this.msg, transferState.msg);
    }

    public int hashCode() {
        TransferContent transferContent = this.content;
        int iHashCode = (transferContent == null ? 0 : transferContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TransferContent getContent$aweme_fund_impl_release() {
        return this.content;
    }

    public final Message getMsg$aweme_fund_impl_release() {
        return this.msg;
    }

    public TransferState() {
        this(null, null);
    }

    public TransferState(TransferContent transferContent, Message message) {
        this.content = transferContent;
        this.msg = message;
    }
}
