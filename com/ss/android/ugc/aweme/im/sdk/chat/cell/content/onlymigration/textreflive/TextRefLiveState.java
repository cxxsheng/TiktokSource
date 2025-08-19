package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.textreflive;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefLiveContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TextRefLiveState extends C05I4 {
    public final RefLiveContent content;
    public final Message message;
    public final SessionInfo sessionInfo;

    public final TextRefLiveState copy(Message message, SessionInfo sessionInfo, RefLiveContent refLiveContent) {
        return new TextRefLiveState(message, sessionInfo, refLiveContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextRefLiveState)) {
            return false;
        }
        TextRefLiveState textRefLiveState = (TextRefLiveState) obj;
        return Intrinsics.areEqual(this.message, textRefLiveState.message) && Intrinsics.areEqual(this.sessionInfo, textRefLiveState.sessionInfo) && Intrinsics.areEqual(this.content, textRefLiveState.content);
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode2 = (iHashCode + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        RefLiveContent refLiveContent = this.content;
        return iHashCode2 + (refLiveContent != null ? refLiveContent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextRefLiveState(message=");
        sb.append(this.message);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final RefLiveContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public TextRefLiveState() {
        this(null, null, null);
    }

    public TextRefLiveState(Message message, SessionInfo sessionInfo, RefLiveContent refLiveContent) {
        this.message = message;
        this.sessionInfo = sessionInfo;
        this.content = refLiveContent;
    }
}
