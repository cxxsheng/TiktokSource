package com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IncentiveChatPrivateReceiveState extends BaseIncentiveInviteState {
    public final IncentiveContent content;
    public final Message msg;

    public final IncentiveChatPrivateReceiveState copy(IncentiveContent incentiveContent, Message message) {
        return new IncentiveChatPrivateReceiveState(incentiveContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IncentiveChatPrivateReceiveState)) {
            return false;
        }
        IncentiveChatPrivateReceiveState incentiveChatPrivateReceiveState = (IncentiveChatPrivateReceiveState) obj;
        return Intrinsics.areEqual(this.content, incentiveChatPrivateReceiveState.content) && Intrinsics.areEqual(this.msg, incentiveChatPrivateReceiveState.msg);
    }

    public int hashCode() {
        IncentiveContent incentiveContent = this.content;
        int iHashCode = (incentiveContent == null ? 0 : incentiveContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveChatPrivateReceiveState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteState
    public IncentiveContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteState
    public Message getMsg() {
        return this.msg;
    }

    public IncentiveChatPrivateReceiveState() {
        this(null, null);
    }

    public IncentiveChatPrivateReceiveState(IncentiveContent incentiveContent, Message message) {
        super(incentiveContent, message);
        this.content = incentiveContent;
        this.msg = message;
    }
}
