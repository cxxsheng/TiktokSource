package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.exchangeanswercard;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ExchangeAnswerCardState extends C05I4 {
    public final ExchangeAnswerContent content;
    public final Message msg;

    public final ExchangeAnswerContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ExchangeAnswerCardState copy(ExchangeAnswerContent exchangeAnswerContent, Message message) {
        return new ExchangeAnswerCardState(exchangeAnswerContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExchangeAnswerCardState)) {
            return false;
        }
        ExchangeAnswerCardState exchangeAnswerCardState = (ExchangeAnswerCardState) obj;
        return Intrinsics.areEqual(this.content, exchangeAnswerCardState.content) && Intrinsics.areEqual(this.msg, exchangeAnswerCardState.msg);
    }

    public int hashCode() {
        ExchangeAnswerContent exchangeAnswerContent = this.content;
        int iHashCode = (exchangeAnswerContent == null ? 0 : exchangeAnswerContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExchangeAnswerCardState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ExchangeAnswerContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public ExchangeAnswerCardState() {
        this(null, null);
    }

    public ExchangeAnswerCardState(ExchangeAnswerContent exchangeAnswerContent, Message message) {
        this.content = exchangeAnswerContent;
        this.msg = message;
    }
}
