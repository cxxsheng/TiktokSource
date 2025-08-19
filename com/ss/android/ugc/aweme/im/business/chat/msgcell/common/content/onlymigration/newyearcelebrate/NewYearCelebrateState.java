package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.newyearcelebrate;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.NewYearCelebrateContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NewYearCelebrateState extends C05I4 {
    public final NewYearCelebrateContent content;
    public final Message msg;

    public final NewYearCelebrateContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final NewYearCelebrateState copy(NewYearCelebrateContent newYearCelebrateContent, Message message) {
        return new NewYearCelebrateState(newYearCelebrateContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewYearCelebrateState)) {
            return false;
        }
        NewYearCelebrateState newYearCelebrateState = (NewYearCelebrateState) obj;
        return Intrinsics.areEqual(this.content, newYearCelebrateState.content) && Intrinsics.areEqual(this.msg, newYearCelebrateState.msg);
    }

    public int hashCode() {
        NewYearCelebrateContent newYearCelebrateContent = this.content;
        int iHashCode = (newYearCelebrateContent == null ? 0 : newYearCelebrateContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewYearCelebrateState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final NewYearCelebrateContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public NewYearCelebrateState() {
        this(null, null);
    }

    public NewYearCelebrateState(NewYearCelebrateContent newYearCelebrateContent, Message message) {
        this.content = newYearCelebrateContent;
        this.msg = message;
    }
}
