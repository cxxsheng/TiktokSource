package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.deliversetofcards;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CollectCardContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DeliverSetofCardsState extends C05I4 {
    public final CollectCardContent content;
    public final Message msg;

    public final CollectCardContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final DeliverSetofCardsState copy(CollectCardContent collectCardContent, Message message) {
        return new DeliverSetofCardsState(collectCardContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeliverSetofCardsState)) {
            return false;
        }
        DeliverSetofCardsState deliverSetofCardsState = (DeliverSetofCardsState) obj;
        return Intrinsics.areEqual(this.content, deliverSetofCardsState.content) && Intrinsics.areEqual(this.msg, deliverSetofCardsState.msg);
    }

    public int hashCode() {
        CollectCardContent collectCardContent = this.content;
        int iHashCode = (collectCardContent == null ? 0 : collectCardContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeliverSetofCardsState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CollectCardContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public DeliverSetofCardsState() {
        this(null, null);
    }

    public DeliverSetofCardsState(CollectCardContent collectCardContent, Message message) {
        this.content = collectCardContent;
        this.msg = message;
    }
}
