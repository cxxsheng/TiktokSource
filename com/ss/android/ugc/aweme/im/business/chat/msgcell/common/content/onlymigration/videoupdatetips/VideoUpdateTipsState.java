package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.videoupdatetips;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.update.VideoUpdateTipsContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class VideoUpdateTipsState extends C05I4 {
    public final VideoUpdateTipsContent content;
    public final Message msg;

    public final VideoUpdateTipsContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final VideoUpdateTipsState copy(VideoUpdateTipsContent videoUpdateTipsContent, Message message) {
        return new VideoUpdateTipsState(videoUpdateTipsContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoUpdateTipsState)) {
            return false;
        }
        VideoUpdateTipsState videoUpdateTipsState = (VideoUpdateTipsState) obj;
        return Intrinsics.areEqual(this.content, videoUpdateTipsState.content) && Intrinsics.areEqual(this.msg, videoUpdateTipsState.msg);
    }

    public int hashCode() {
        VideoUpdateTipsContent videoUpdateTipsContent = this.content;
        int iHashCode = (videoUpdateTipsContent == null ? 0 : videoUpdateTipsContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoUpdateTipsState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final VideoUpdateTipsContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public VideoUpdateTipsState() {
        this(null, null);
    }

    public VideoUpdateTipsState(VideoUpdateTipsContent videoUpdateTipsContent, Message message) {
        this.content = videoUpdateTipsContent;
        this.msg = message;
    }
}
