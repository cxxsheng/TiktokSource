package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharepoi;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharePoiState extends C05I4 {
    public final SharePoiContent content;
    public final Message msg;

    public final SharePoiContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final SharePoiState copy(SharePoiContent sharePoiContent, Message message) {
        return new SharePoiState(sharePoiContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharePoiState)) {
            return false;
        }
        SharePoiState sharePoiState = (SharePoiState) obj;
        return Intrinsics.areEqual(this.content, sharePoiState.content) && Intrinsics.areEqual(this.msg, sharePoiState.msg);
    }

    public int hashCode() {
        SharePoiContent sharePoiContent = this.content;
        int iHashCode = (sharePoiContent == null ? 0 : sharePoiContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePoiState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SharePoiContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public SharePoiState() {
        this(null, null);
    }

    public SharePoiState(SharePoiContent sharePoiContent, Message message) {
        this.content = sharePoiContent;
        this.msg = message;
    }
}
