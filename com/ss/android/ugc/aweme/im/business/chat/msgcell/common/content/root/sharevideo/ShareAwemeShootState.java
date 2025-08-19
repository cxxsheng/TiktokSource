package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ShareAwemeShootState extends C05I4 {
    public final Message msg;
    public final ShareAwemeContent shareAwemeContent;

    public final ShareAwemeShootState copy(Message message, ShareAwemeContent shareAwemeContent) {
        return new ShareAwemeShootState(message, shareAwemeContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareAwemeShootState)) {
            return false;
        }
        ShareAwemeShootState shareAwemeShootState = (ShareAwemeShootState) obj;
        return Intrinsics.areEqual(this.msg, shareAwemeShootState.msg) && Intrinsics.areEqual(this.shareAwemeContent, shareAwemeShootState.shareAwemeContent);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        ShareAwemeContent shareAwemeContent = this.shareAwemeContent;
        return iHashCode + (shareAwemeContent != null ? shareAwemeContent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareAwemeShootState(msg=");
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

    public ShareAwemeShootState() {
        this(null, null);
    }

    public ShareAwemeShootState(Message message, ShareAwemeContent shareAwemeContent) {
        this.msg = message;
        this.shareAwemeContent = shareAwemeContent;
    }
}
