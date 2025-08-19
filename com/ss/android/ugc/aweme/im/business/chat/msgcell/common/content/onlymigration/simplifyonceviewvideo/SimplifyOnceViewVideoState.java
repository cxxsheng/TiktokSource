package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceviewvideo;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SimplifyOnceViewVideoState extends SimplifyOnceViewState {
    public final StoryVideoContent content;
    public final Message msg;
    public final Boolean showMsgBubble;

    public final SimplifyOnceViewVideoState copy(StoryVideoContent storyVideoContent, Message message, Boolean bool) {
        return new SimplifyOnceViewVideoState(storyVideoContent, message, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimplifyOnceViewVideoState)) {
            return false;
        }
        SimplifyOnceViewVideoState simplifyOnceViewVideoState = (SimplifyOnceViewVideoState) obj;
        return Intrinsics.areEqual(this.content, simplifyOnceViewVideoState.content) && Intrinsics.areEqual(this.msg, simplifyOnceViewVideoState.msg) && Intrinsics.areEqual(this.showMsgBubble, simplifyOnceViewVideoState.showMsgBubble);
    }

    public int hashCode() {
        StoryVideoContent storyVideoContent = this.content;
        int iHashCode = (storyVideoContent == null ? 0 : storyVideoContent.hashCode()) * 31;
        Message message = this.msg;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        Boolean bool = this.showMsgBubble;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimplifyOnceViewVideoState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", showMsgBubble=");
        sb.append(this.showMsgBubble);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.simplifyonceview.SimplifyOnceViewState
    public StoryVideoContent getContent() {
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

    public SimplifyOnceViewVideoState() {
        this(null, null, Boolean.FALSE);
    }

    public SimplifyOnceViewVideoState(StoryVideoContent storyVideoContent, Message message, Boolean bool) {
        super(storyVideoContent, message, Boolean.FALSE);
        this.content = storyVideoContent;
        this.msg = message;
        this.showMsgBubble = bool;
    }
}
