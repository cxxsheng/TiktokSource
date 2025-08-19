package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.subscribe;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe.SubscribeContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SubscribeState extends C05I4 {
    public final SubscribeContent content;
    public final Message msg;
    public final UrlModel titleIcon;
    public final String titleName;

    public final SubscribeState copy(Message message, SubscribeContent subscribeContent, UrlModel urlModel, String str) {
        return new SubscribeState(message, subscribeContent, urlModel, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscribeState)) {
            return false;
        }
        SubscribeState subscribeState = (SubscribeState) obj;
        return Intrinsics.areEqual(this.msg, subscribeState.msg) && Intrinsics.areEqual(this.content, subscribeState.content) && Intrinsics.areEqual(this.titleIcon, subscribeState.titleIcon) && Intrinsics.areEqual(this.titleName, subscribeState.titleName);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        SubscribeContent subscribeContent = this.content;
        int iHashCode2 = (iHashCode + (subscribeContent == null ? 0 : subscribeContent.hashCode())) * 31;
        UrlModel urlModel = this.titleIcon;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str = this.titleName;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribeState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", titleIcon=");
        sb.append(this.titleIcon);
        sb.append(", titleName=");
        sb.append(this.titleName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SubscribeContent getContent() {
        return this.content;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final UrlModel getTitleIcon() {
        return this.titleIcon;
    }

    public final String getTitleName() {
        return this.titleName;
    }

    public SubscribeState() {
        this(null, null, null, null);
    }

    public SubscribeState(Message message, SubscribeContent subscribeContent, UrlModel urlModel, String str) {
        this.msg = message;
        this.content = subscribeContent;
        this.titleIcon = urlModel;
        this.titleName = str;
    }
}
