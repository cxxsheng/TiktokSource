package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecollects;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCollectsContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareCollectsState extends C05I4 {
    public final ShareCollectsContent content;
    public final Message msg;

    public final ShareCollectsContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ShareCollectsState copy(ShareCollectsContent shareCollectsContent, Message message) {
        return new ShareCollectsState(shareCollectsContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareCollectsState)) {
            return false;
        }
        ShareCollectsState shareCollectsState = (ShareCollectsState) obj;
        return Intrinsics.areEqual(this.content, shareCollectsState.content) && Intrinsics.areEqual(this.msg, shareCollectsState.msg);
    }

    public int hashCode() {
        ShareCollectsContent shareCollectsContent = this.content;
        int iHashCode = (shareCollectsContent == null ? 0 : shareCollectsContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareCollectsState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareCollectsContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public ShareCollectsState() {
        this(null, null);
    }

    public ShareCollectsState(ShareCollectsContent shareCollectsContent, Message message) {
        this.content = shareCollectsContent;
        this.msg = message;
    }
}
