package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.livematrixInvite;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveMatrixInvitationContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LiveMatrixInviteState extends C05I4 {
    public final LiveMatrixInvitationContent content;
    public final Message message;

    public final LiveMatrixInviteState copy(LiveMatrixInvitationContent liveMatrixInvitationContent, Message message) {
        return new LiveMatrixInviteState(liveMatrixInvitationContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveMatrixInviteState)) {
            return false;
        }
        LiveMatrixInviteState liveMatrixInviteState = (LiveMatrixInviteState) obj;
        return Intrinsics.areEqual(this.content, liveMatrixInviteState.content) && Intrinsics.areEqual(this.message, liveMatrixInviteState.message);
    }

    public int hashCode() {
        LiveMatrixInvitationContent liveMatrixInvitationContent = this.content;
        int iHashCode = (liveMatrixInvitationContent == null ? 0 : liveMatrixInvitationContent.hashCode()) * 31;
        Message message = this.message;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveMatrixInviteState(content=");
        sb.append(this.content);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LiveMatrixInvitationContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public LiveMatrixInviteState() {
        this(null, null);
    }

    public LiveMatrixInviteState(LiveMatrixInvitationContent liveMatrixInvitationContent, Message message) {
        this.content = liveMatrixInvitationContent;
        this.message = message;
    }
}
