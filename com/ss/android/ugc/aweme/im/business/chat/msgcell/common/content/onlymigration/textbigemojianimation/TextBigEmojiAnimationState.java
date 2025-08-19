package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textbigemojianimation;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TextBigEmojiAnimationState extends C05I4 {
    public final TextContent content;
    public final Message message;

    public final TextBigEmojiAnimationState copy(TextContent textContent, Message message) {
        return new TextBigEmojiAnimationState(textContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextBigEmojiAnimationState)) {
            return false;
        }
        TextBigEmojiAnimationState textBigEmojiAnimationState = (TextBigEmojiAnimationState) obj;
        return Intrinsics.areEqual(this.content, textBigEmojiAnimationState.content) && Intrinsics.areEqual(this.message, textBigEmojiAnimationState.message);
    }

    public int hashCode() {
        TextContent textContent = this.content;
        int iHashCode = (textContent == null ? 0 : textContent.hashCode()) * 31;
        Message message = this.message;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextBigEmojiAnimationState(content=");
        sb.append(this.content);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TextContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public TextBigEmojiAnimationState() {
        this(null, null);
    }

    public TextBigEmojiAnimationState(TextContent textContent, Message message) {
        this.content = textContent;
        this.message = message;
    }
}
