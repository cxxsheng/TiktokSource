package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commonlinkcard;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommonLinkCardContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommonLinkCardState extends C05I4 {
    public final CommonLinkCardContent content;
    public final Message msg;

    public final CommonLinkCardContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final CommonLinkCardState copy(CommonLinkCardContent commonLinkCardContent, Message message) {
        return new CommonLinkCardState(commonLinkCardContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonLinkCardState)) {
            return false;
        }
        CommonLinkCardState commonLinkCardState = (CommonLinkCardState) obj;
        return Intrinsics.areEqual(this.content, commonLinkCardState.content) && Intrinsics.areEqual(this.msg, commonLinkCardState.msg);
    }

    public int hashCode() {
        CommonLinkCardContent commonLinkCardContent = this.content;
        int iHashCode = (commonLinkCardContent == null ? 0 : commonLinkCardContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonLinkCardState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CommonLinkCardContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public CommonLinkCardState() {
        this(null, null);
    }

    public CommonLinkCardState(CommonLinkCardContent commonLinkCardContent, Message message) {
        this.content = commonLinkCardContent;
        this.msg = message;
    }
}
