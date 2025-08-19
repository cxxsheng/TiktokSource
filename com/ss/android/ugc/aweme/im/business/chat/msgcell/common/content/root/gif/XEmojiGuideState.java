package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class XEmojiGuideState extends C05I4 {
    public final EmojiContent content;
    public final Message message;

    public final XEmojiGuideState copy(EmojiContent emojiContent, Message message) {
        return new XEmojiGuideState(emojiContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XEmojiGuideState)) {
            return false;
        }
        XEmojiGuideState xEmojiGuideState = (XEmojiGuideState) obj;
        return Intrinsics.areEqual(this.content, xEmojiGuideState.content) && Intrinsics.areEqual(this.message, xEmojiGuideState.message);
    }

    public int hashCode() {
        EmojiContent emojiContent = this.content;
        int iHashCode = (emojiContent == null ? 0 : emojiContent.hashCode()) * 31;
        Message message = this.message;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XEmojiGuideState(content=");
        sb.append(this.content);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final EmojiContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public XEmojiGuideState() {
        this(null, null);
    }

    public XEmojiGuideState(EmojiContent emojiContent, Message message) {
        this.content = emojiContent;
        this.message = message;
    }
}
