package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ShareAwemeCommerceState extends C05I4 {
    public final Message msg;
    public final ShareAwemeContent shareAwemeContent;

    public final ShareAwemeCommerceState copy(Message message, ShareAwemeContent shareAwemeContent) {
        return new ShareAwemeCommerceState(message, shareAwemeContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareAwemeCommerceState)) {
            return false;
        }
        ShareAwemeCommerceState shareAwemeCommerceState = (ShareAwemeCommerceState) obj;
        return Intrinsics.areEqual(this.msg, shareAwemeCommerceState.msg) && Intrinsics.areEqual(this.shareAwemeContent, shareAwemeCommerceState.shareAwemeContent);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        ShareAwemeContent shareAwemeContent = this.shareAwemeContent;
        return iHashCode + (shareAwemeContent != null ? shareAwemeContent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareAwemeCommerceState(msg=");
        sb.append(this.msg);
        sb.append(", shareAwemeContent=");
        sb.append(this.shareAwemeContent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final ShareAwemeContent getShareAwemeContent() {
        return this.shareAwemeContent;
    }

    public ShareAwemeCommerceState() {
        this(null, null);
    }

    public ShareAwemeCommerceState(Message message, ShareAwemeContent shareAwemeContent) {
        this.msg = message;
        this.shareAwemeContent = shareAwemeContent;
    }
}
