package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.greetmessage;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;

/* loaded from: classes6.dex */
public final class GreetMessageCellState extends C05I4 {
    public final SayHelloContent content;
    public final Message msg;
    public final SessionInfo sessionInfo;
    public final Long uid;

    public final SayHelloContent getContent() {
        return this.content;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final Long getUid() {
        return this.uid;
    }

    public GreetMessageCellState() {
        this(null, null, null, null);
    }

    public GreetMessageCellState(Message message, SayHelloContent sayHelloContent, Long l, SessionInfo sessionInfo) {
        this.msg = message;
        this.content = sayHelloContent;
        this.uid = l;
        this.sessionInfo = sessionInfo;
    }
}
