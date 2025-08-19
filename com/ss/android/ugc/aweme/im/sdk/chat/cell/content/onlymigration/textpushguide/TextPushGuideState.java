package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.textpushguide;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.TextPushGuideContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TextPushGuideState extends C05I4 {
    public final TextPushGuideContent content;
    public final boolean show;

    public final TextPushGuideState copy(boolean z, TextPushGuideContent textPushGuideContent) {
        return new TextPushGuideState(z, textPushGuideContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextPushGuideState)) {
            return false;
        }
        TextPushGuideState textPushGuideState = (TextPushGuideState) obj;
        return this.show == textPushGuideState.show && Intrinsics.areEqual(this.content, textPushGuideState.content);
    }

    public int hashCode() {
        int i = (this.show ? 1231 : 1237) * 31;
        TextPushGuideContent textPushGuideContent = this.content;
        return i + (textPushGuideContent == null ? 0 : textPushGuideContent.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextPushGuideState(show=");
        sb.append(this.show);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TextPushGuideContent getContent() {
        return this.content;
    }

    public final boolean getShow() {
        return this.show;
    }

    public TextPushGuideState() {
        this(false, null);
    }

    public TextPushGuideState(boolean z, TextPushGuideContent textPushGuideContent) {
        this.show = z;
        this.content = textPushGuideContent;
    }
}
