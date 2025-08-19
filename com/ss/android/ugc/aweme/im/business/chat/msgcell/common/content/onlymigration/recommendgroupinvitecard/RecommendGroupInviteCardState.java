package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.recommendgroupinvitecard;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RecommendGroupInviteCardContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RecommendGroupInviteCardState extends C05I4 {
    public final RecommendGroupInviteCardContent content;
    public final Message msg;

    public final RecommendGroupInviteCardContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final RecommendGroupInviteCardState copy(RecommendGroupInviteCardContent recommendGroupInviteCardContent, Message message) {
        return new RecommendGroupInviteCardState(recommendGroupInviteCardContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendGroupInviteCardState)) {
            return false;
        }
        RecommendGroupInviteCardState recommendGroupInviteCardState = (RecommendGroupInviteCardState) obj;
        return Intrinsics.areEqual(this.content, recommendGroupInviteCardState.content) && Intrinsics.areEqual(this.msg, recommendGroupInviteCardState.msg);
    }

    public int hashCode() {
        RecommendGroupInviteCardContent recommendGroupInviteCardContent = this.content;
        int iHashCode = (recommendGroupInviteCardContent == null ? 0 : recommendGroupInviteCardContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendGroupInviteCardState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final RecommendGroupInviteCardContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public RecommendGroupInviteCardState() {
        this(null, null);
    }

    public RecommendGroupInviteCardState(RecommendGroupInviteCardContent recommendGroupInviteCardContent, Message message) {
        this.content = recommendGroupInviteCardContent;
        this.msg = message;
    }
}
