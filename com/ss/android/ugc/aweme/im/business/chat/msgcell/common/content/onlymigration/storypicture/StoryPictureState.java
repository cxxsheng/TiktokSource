package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryPictureState extends C05I4 {
    public final StoryPictureContent content;
    public final Message message;
    public final SessionInfo sessionInfo;

    public final StoryPictureState copy(Message message, SessionInfo sessionInfo, StoryPictureContent storyPictureContent) {
        return new StoryPictureState(message, sessionInfo, storyPictureContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoryPictureState)) {
            return false;
        }
        StoryPictureState storyPictureState = (StoryPictureState) obj;
        return Intrinsics.areEqual(this.message, storyPictureState.message) && Intrinsics.areEqual(this.sessionInfo, storyPictureState.sessionInfo) && Intrinsics.areEqual(this.content, storyPictureState.content);
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode2 = (iHashCode + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        StoryPictureContent storyPictureContent = this.content;
        return iHashCode2 + (storyPictureContent != null ? storyPictureContent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryPictureState(message=");
        sb.append(this.message);
        sb.append(", sessionInfo=");
        sb.append(this.sessionInfo);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final StoryPictureContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public StoryPictureState() {
        this(null, null, null);
    }

    public StoryPictureState(Message message, SessionInfo sessionInfo, StoryPictureContent storyPictureContent) {
        this.message = message;
        this.sessionInfo = sessionInfo;
        this.content = storyPictureContent;
    }
}
