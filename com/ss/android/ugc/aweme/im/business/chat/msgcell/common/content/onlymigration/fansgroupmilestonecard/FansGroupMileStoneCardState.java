package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.fansgroupmilestonecard;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.FansGroupMileStoneContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FansGroupMileStoneCardState extends C05I4 {
    public final FansGroupMileStoneContent content;
    public final Message msg;

    public final FansGroupMileStoneContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final FansGroupMileStoneCardState copy(FansGroupMileStoneContent fansGroupMileStoneContent, Message message) {
        return new FansGroupMileStoneCardState(fansGroupMileStoneContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FansGroupMileStoneCardState)) {
            return false;
        }
        FansGroupMileStoneCardState fansGroupMileStoneCardState = (FansGroupMileStoneCardState) obj;
        return Intrinsics.areEqual(this.content, fansGroupMileStoneCardState.content) && Intrinsics.areEqual(this.msg, fansGroupMileStoneCardState.msg);
    }

    public int hashCode() {
        FansGroupMileStoneContent fansGroupMileStoneContent = this.content;
        int iHashCode = (fansGroupMileStoneContent == null ? 0 : fansGroupMileStoneContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansGroupMileStoneCardState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FansGroupMileStoneContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public FansGroupMileStoneCardState() {
        this(null, null);
    }

    public FansGroupMileStoneCardState(FansGroupMileStoneContent fansGroupMileStoneContent, Message message) {
        this.content = fansGroupMileStoneContent;
        this.msg = message;
    }
}
