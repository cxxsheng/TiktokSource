package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.xplanhand;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.model.XPlanHandContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class XPlanHandState extends C05I4 {
    public final XPlanHandContent content;
    public final Message msg;

    public final XPlanHandContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final XPlanHandState copy(XPlanHandContent xPlanHandContent, Message message) {
        return new XPlanHandState(xPlanHandContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XPlanHandState)) {
            return false;
        }
        XPlanHandState xPlanHandState = (XPlanHandState) obj;
        return Intrinsics.areEqual(this.content, xPlanHandState.content) && Intrinsics.areEqual(this.msg, xPlanHandState.msg);
    }

    public int hashCode() {
        XPlanHandContent xPlanHandContent = this.content;
        int iHashCode = (xPlanHandContent == null ? 0 : xPlanHandContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XPlanHandState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final XPlanHandContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public XPlanHandState() {
        this(null, null);
    }

    public XPlanHandState(XPlanHandContent xPlanHandContent, Message message) {
        this.content = xPlanHandContent;
        this.msg = message;
    }
}
