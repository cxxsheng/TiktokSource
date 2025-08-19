package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.onecardbanner;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.onecard.model.ImOneCardViewContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class OneCardBannerState extends C05I4 {
    public final ImOneCardViewContent content;
    public final Message msg;

    public final ImOneCardViewContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final OneCardBannerState copy(ImOneCardViewContent imOneCardViewContent, Message message) {
        return new OneCardBannerState(imOneCardViewContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OneCardBannerState)) {
            return false;
        }
        OneCardBannerState oneCardBannerState = (OneCardBannerState) obj;
        return Intrinsics.areEqual(this.content, oneCardBannerState.content) && Intrinsics.areEqual(this.msg, oneCardBannerState.msg);
    }

    public int hashCode() {
        ImOneCardViewContent imOneCardViewContent = this.content;
        int iHashCode = (imOneCardViewContent == null ? 0 : imOneCardViewContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OneCardBannerState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImOneCardViewContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public OneCardBannerState() {
        this(null, null);
    }

    public OneCardBannerState(ImOneCardViewContent imOneCardViewContent, Message message) {
        this.content = imOneCardViewContent;
        this.msg = message;
    }
}
