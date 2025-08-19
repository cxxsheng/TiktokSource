package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.livefansgroupownerinvite;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveFansGroupOwnerInviteContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LiveFansGroupOwnerInviteState extends C05I4 {
    public final LiveFansGroupOwnerInviteContent content;
    public final Message msg;

    public final LiveFansGroupOwnerInviteContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final LiveFansGroupOwnerInviteState copy(LiveFansGroupOwnerInviteContent liveFansGroupOwnerInviteContent, Message message) {
        return new LiveFansGroupOwnerInviteState(liveFansGroupOwnerInviteContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveFansGroupOwnerInviteState)) {
            return false;
        }
        LiveFansGroupOwnerInviteState liveFansGroupOwnerInviteState = (LiveFansGroupOwnerInviteState) obj;
        return Intrinsics.areEqual(this.content, liveFansGroupOwnerInviteState.content) && Intrinsics.areEqual(this.msg, liveFansGroupOwnerInviteState.msg);
    }

    public int hashCode() {
        LiveFansGroupOwnerInviteContent liveFansGroupOwnerInviteContent = this.content;
        int iHashCode = (liveFansGroupOwnerInviteContent == null ? 0 : liveFansGroupOwnerInviteContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveFansGroupOwnerInviteState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LiveFansGroupOwnerInviteContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public LiveFansGroupOwnerInviteState() {
        this(null, null);
    }

    public LiveFansGroupOwnerInviteState(LiveFansGroupOwnerInviteContent liveFansGroupOwnerInviteContent, Message message) {
        this.content = liveFansGroupOwnerInviteContent;
        this.msg = message;
    }
}
