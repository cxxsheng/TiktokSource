package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharetemplate;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareTemplateContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareTemplateState extends C05I4 {
    public final ShareTemplateContent content;
    public final Message msg;
    public final boolean show;

    public final ShareTemplateState copy(boolean z, ShareTemplateContent shareTemplateContent, Message message) {
        return new ShareTemplateState(z, shareTemplateContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareTemplateState)) {
            return false;
        }
        ShareTemplateState shareTemplateState = (ShareTemplateState) obj;
        return this.show == shareTemplateState.show && Intrinsics.areEqual(this.content, shareTemplateState.content) && Intrinsics.areEqual(this.msg, shareTemplateState.msg);
    }

    public int hashCode() {
        int i = (this.show ? 1231 : 1237) * 31;
        ShareTemplateContent shareTemplateContent = this.content;
        int iHashCode = (i + (shareTemplateContent == null ? 0 : shareTemplateContent.hashCode())) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareTemplateState(show=");
        sb.append(this.show);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareTemplateContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public final boolean getShow() {
        return this.show;
    }

    public ShareTemplateState() {
        this(false, null, null);
    }

    public ShareTemplateState(boolean z, ShareTemplateContent shareTemplateContent, Message message) {
        this.show = z;
        this.content = shareTemplateContent;
        this.msg = message;
    }
}
