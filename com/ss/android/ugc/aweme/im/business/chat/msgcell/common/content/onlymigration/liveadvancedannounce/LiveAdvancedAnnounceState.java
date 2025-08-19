package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.liveadvancedannounce;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveAdvancedNoticeContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LiveAdvancedAnnounceState extends C05I4 {
    public final LiveAdvancedNoticeContent content;
    public final Message msg;

    public final LiveAdvancedNoticeContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final LiveAdvancedAnnounceState copy(LiveAdvancedNoticeContent liveAdvancedNoticeContent, Message message) {
        return new LiveAdvancedAnnounceState(liveAdvancedNoticeContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveAdvancedAnnounceState)) {
            return false;
        }
        LiveAdvancedAnnounceState liveAdvancedAnnounceState = (LiveAdvancedAnnounceState) obj;
        return Intrinsics.areEqual(this.content, liveAdvancedAnnounceState.content) && Intrinsics.areEqual(this.msg, liveAdvancedAnnounceState.msg);
    }

    public int hashCode() {
        LiveAdvancedNoticeContent liveAdvancedNoticeContent = this.content;
        int iHashCode = (liveAdvancedNoticeContent == null ? 0 : liveAdvancedNoticeContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveAdvancedAnnounceState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LiveAdvancedNoticeContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public LiveAdvancedAnnounceState() {
        this(null, null);
    }

    public LiveAdvancedAnnounceState(LiveAdvancedNoticeContent liveAdvancedNoticeContent, Message message) {
        this.content = liveAdvancedNoticeContent;
        this.msg = message;
    }
}
