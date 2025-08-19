package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.StrangerLabelInfoContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StrangerLabelCardState extends C05I4 {
    public final StrangerLabelInfoContent content;
    public final Message msg;

    public final StrangerLabelInfoContent component1$im_single_impl_release() {
        return this.content;
    }

    public final Message component2$im_single_impl_release() {
        return this.msg;
    }

    public final StrangerLabelCardState copy(StrangerLabelInfoContent strangerLabelInfoContent, Message message) {
        return new StrangerLabelCardState(strangerLabelInfoContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StrangerLabelCardState)) {
            return false;
        }
        StrangerLabelCardState strangerLabelCardState = (StrangerLabelCardState) obj;
        return Intrinsics.areEqual(this.content, strangerLabelCardState.content) && Intrinsics.areEqual(this.msg, strangerLabelCardState.msg);
    }

    public int hashCode() {
        StrangerLabelInfoContent strangerLabelInfoContent = this.content;
        int iHashCode = (strangerLabelInfoContent == null ? 0 : strangerLabelInfoContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrangerLabelCardState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final StrangerLabelInfoContent getContent$im_single_impl_release() {
        return this.content;
    }

    public final Message getMsg$im_single_impl_release() {
        return this.msg;
    }

    public StrangerLabelCardState() {
        this(null, null);
    }

    public StrangerLabelCardState(StrangerLabelInfoContent strangerLabelInfoContent, Message message) {
        this.content = strangerLabelInfoContent;
        this.msg = message;
    }
}
