package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.creatorbatchinvitefans;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CreatorBatchManagementInviteFansContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CreatorBatchInviteFansState extends C05I4 {
    public final CreatorBatchManagementInviteFansContent content;
    public final Message msg;

    public final CreatorBatchManagementInviteFansContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final CreatorBatchInviteFansState copy(CreatorBatchManagementInviteFansContent creatorBatchManagementInviteFansContent, Message message) {
        return new CreatorBatchInviteFansState(creatorBatchManagementInviteFansContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreatorBatchInviteFansState)) {
            return false;
        }
        CreatorBatchInviteFansState creatorBatchInviteFansState = (CreatorBatchInviteFansState) obj;
        return Intrinsics.areEqual(this.content, creatorBatchInviteFansState.content) && Intrinsics.areEqual(this.msg, creatorBatchInviteFansState.msg);
    }

    public int hashCode() {
        CreatorBatchManagementInviteFansContent creatorBatchManagementInviteFansContent = this.content;
        int iHashCode = (creatorBatchManagementInviteFansContent == null ? 0 : creatorBatchManagementInviteFansContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreatorBatchInviteFansState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CreatorBatchManagementInviteFansContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public CreatorBatchInviteFansState() {
        this(null, null);
    }

    public CreatorBatchInviteFansState(CreatorBatchManagementInviteFansContent creatorBatchManagementInviteFansContent, Message message) {
        this.content = creatorBatchManagementInviteFansContent;
        this.msg = message;
    }
}
