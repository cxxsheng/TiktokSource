package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceviewpicture;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SimplifyOnceViewPictureState extends SimplifyOnceViewState {
    public final StoryPictureContent content;
    public final Message msg;
    public final Boolean showMsgBubble;

    public final SimplifyOnceViewPictureState copy(StoryPictureContent storyPictureContent, Message message, Boolean bool) {
        return new SimplifyOnceViewPictureState(storyPictureContent, message, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimplifyOnceViewPictureState)) {
            return false;
        }
        SimplifyOnceViewPictureState simplifyOnceViewPictureState = (SimplifyOnceViewPictureState) obj;
        return Intrinsics.areEqual(this.content, simplifyOnceViewPictureState.content) && Intrinsics.areEqual(this.msg, simplifyOnceViewPictureState.msg) && Intrinsics.areEqual(this.showMsgBubble, simplifyOnceViewPictureState.showMsgBubble);
    }

    public int hashCode() {
        StoryPictureContent storyPictureContent = this.content;
        int iHashCode = (storyPictureContent == null ? 0 : storyPictureContent.hashCode()) * 31;
        Message message = this.msg;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        Boolean bool = this.showMsgBubble;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimplifyOnceViewPictureState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", showMsgBubble=");
        sb.append(this.showMsgBubble);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewState
    public StoryPictureContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewState
    public Message getMsg() {
        return this.msg;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewState
    public Boolean getShowMsgBubble() {
        return this.showMsgBubble;
    }

    public SimplifyOnceViewPictureState() {
        this(null, null, Boolean.FALSE);
    }

    public SimplifyOnceViewPictureState(StoryPictureContent storyPictureContent, Message message, Boolean bool) {
        super(storyPictureContent, message, Boolean.FALSE);
        this.content = storyPictureContent;
        this.msg = message;
        this.showMsgBubble = bool;
    }
}
