package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sayhello;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SayHelloState extends C05I4 {
    public final SayHelloContent content;
    public final Message message;
    public final Message preMessage;
    public final SessionInfo sessionInfo;

    public final SayHelloState copy(Message message, Message message2, SessionInfo sessionInfo, SayHelloContent sayHelloContent) {
        return new SayHelloState(message, message2, sessionInfo, sayHelloContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SayHelloState)) {
            return false;
        }
        SayHelloState sayHelloState = (SayHelloState) obj;
        return Intrinsics.areEqual(this.message, sayHelloState.message) && Intrinsics.areEqual(this.preMessage, sayHelloState.preMessage) && Intrinsics.areEqual(this.sessionInfo, sayHelloState.sessionInfo) && Intrinsics.areEqual(this.content, sayHelloState.content);
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        Message message2 = this.preMessage;
        int iHashCode2 = (iHashCode + (message2 == null ? 0 : message2.hashCode())) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode3 = (iHashCode2 + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        SayHelloContent sayHelloContent = this.content;
        return iHashCode3 + (sayHelloContent != null ? sayHelloContent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SayHelloState(message=");
        sb.append(this.message);
        sb.append(", preMessage=");
        sb.append(this.preMessage);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SayHelloContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final Message getPreMessage() {
        return this.preMessage;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public SayHelloState() {
        this(null, null, null, null);
    }

    public SayHelloState(Message message, Message message2, SessionInfo sessionInfo, SayHelloContent sayHelloContent) {
        this.message = message;
        this.preMessage = message2;
        this.sessionInfo = sessionInfo;
        this.content = sayHelloContent;
    }
}
