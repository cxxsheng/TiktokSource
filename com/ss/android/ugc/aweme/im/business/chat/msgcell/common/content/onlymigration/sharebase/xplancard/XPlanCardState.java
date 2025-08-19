package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.xplancard;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.XPlanCardContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class XPlanCardState extends ShareBaseCellState {
    public final XPlanCardContent content;
    public final Message msg;

    public final XPlanCardState copy(Message message, XPlanCardContent xPlanCardContent) {
        return new XPlanCardState(message, xPlanCardContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XPlanCardState)) {
            return false;
        }
        XPlanCardState xPlanCardState = (XPlanCardState) obj;
        return Intrinsics.areEqual(this.msg, xPlanCardState.msg) && Intrinsics.areEqual(this.content, xPlanCardState.content);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        XPlanCardContent xPlanCardContent = this.content;
        return iHashCode + (xPlanCardContent != null ? xPlanCardContent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XPlanCardState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final XPlanCardContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState
    public Message getMsg() {
        return this.msg;
    }

    public XPlanCardState() {
        this(null, null);
    }

    public XPlanCardState(Message message, XPlanCardContent xPlanCardContent) {
        super(message);
        this.msg = message;
        this.content = xPlanCardContent;
    }
}
