package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.welcomefanscard;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WelcomeWordsCardState extends C05I4 {
    public final Message msg;
    public final SessionInfo sessionInfo;

    public final WelcomeWordsCardState copy(Message message, SessionInfo sessionInfo) {
        return new WelcomeWordsCardState(message, sessionInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WelcomeWordsCardState)) {
            return false;
        }
        WelcomeWordsCardState welcomeWordsCardState = (WelcomeWordsCardState) obj;
        return Intrinsics.areEqual(this.msg, welcomeWordsCardState.msg) && Intrinsics.areEqual(this.sessionInfo, welcomeWordsCardState.sessionInfo);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        return iHashCode + (sessionInfo != null ? sessionInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WelcomeWordsCardState(msg=");
        sb.append(this.msg);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public WelcomeWordsCardState() {
        this(null, null);
    }

    public WelcomeWordsCardState(Message message, SessionInfo sessionInfo) {
        this.msg = message;
        this.sessionInfo = sessionInfo;
    }
}
