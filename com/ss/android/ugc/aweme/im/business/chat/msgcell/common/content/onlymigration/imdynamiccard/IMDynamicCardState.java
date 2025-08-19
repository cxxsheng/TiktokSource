package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.imdynamiccard;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.dynamic.model.IMDynamicCardContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IMDynamicCardState extends C05I4 {
    public final IMDynamicCardContent content;
    public final Message message;

    public final IMDynamicCardState copy(IMDynamicCardContent iMDynamicCardContent, Message message) {
        return new IMDynamicCardState(iMDynamicCardContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMDynamicCardState)) {
            return false;
        }
        IMDynamicCardState iMDynamicCardState = (IMDynamicCardState) obj;
        return Intrinsics.areEqual(this.content, iMDynamicCardState.content) && Intrinsics.areEqual(this.message, iMDynamicCardState.message);
    }

    public int hashCode() {
        IMDynamicCardContent iMDynamicCardContent = this.content;
        int iHashCode = (iMDynamicCardContent == null ? 0 : iMDynamicCardContent.hashCode()) * 31;
        Message message = this.message;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMDynamicCardState(content=");
        sb.append(this.content);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IMDynamicCardContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public IMDynamicCardState() {
        this(null, null);
    }

    public IMDynamicCardState(IMDynamicCardContent iMDynamicCardContent, Message message) {
        this.content = iMDynamicCardContent;
        this.message = message;
    }
}
