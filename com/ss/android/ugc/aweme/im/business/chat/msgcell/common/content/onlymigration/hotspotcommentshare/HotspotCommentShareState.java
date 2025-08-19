package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.hotspotcommentshare;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HotspotCommentShareContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HotspotCommentShareState extends C05I4 {
    public final HotspotCommentShareContent content;
    public final Message msg;

    public final HotspotCommentShareContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final HotspotCommentShareState copy(HotspotCommentShareContent hotspotCommentShareContent, Message message) {
        return new HotspotCommentShareState(hotspotCommentShareContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotspotCommentShareState)) {
            return false;
        }
        HotspotCommentShareState hotspotCommentShareState = (HotspotCommentShareState) obj;
        return Intrinsics.areEqual(this.content, hotspotCommentShareState.content) && Intrinsics.areEqual(this.msg, hotspotCommentShareState.msg);
    }

    public int hashCode() {
        HotspotCommentShareContent hotspotCommentShareContent = this.content;
        int iHashCode = (hotspotCommentShareContent == null ? 0 : hotspotCommentShareContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotspotCommentShareState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HotspotCommentShareContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public HotspotCommentShareState() {
        this(null, null);
    }

    public HotspotCommentShareState(HotspotCommentShareContent hotspotCommentShareContent, Message message) {
        this.content = hotspotCommentShareContent;
        this.msg = message;
    }
}
