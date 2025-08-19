package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.vslive;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareVsLiveContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class VsLiveState extends C05I4 {
    public final ShareVsLiveContent content;
    public final Message msg;

    public final ShareVsLiveContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final VsLiveState copy(ShareVsLiveContent shareVsLiveContent, Message message) {
        return new VsLiveState(shareVsLiveContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VsLiveState)) {
            return false;
        }
        VsLiveState vsLiveState = (VsLiveState) obj;
        return Intrinsics.areEqual(this.content, vsLiveState.content) && Intrinsics.areEqual(this.msg, vsLiveState.msg);
    }

    public int hashCode() {
        ShareVsLiveContent shareVsLiveContent = this.content;
        int iHashCode = (shareVsLiveContent == null ? 0 : shareVsLiveContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VsLiveState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareVsLiveContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public VsLiveState() {
        this(null, null);
    }

    public VsLiveState(ShareVsLiveContent shareVsLiveContent, Message message) {
        this.content = shareVsLiveContent;
        this.msg = message;
    }
}
