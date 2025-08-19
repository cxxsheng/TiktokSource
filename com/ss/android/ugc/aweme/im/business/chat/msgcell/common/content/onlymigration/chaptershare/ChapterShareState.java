package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chaptershare;

import X.C05I4;
import X.C571980MOr;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChapterShareState extends C05I4 {
    public final ChapterShareContent content;
    public final boolean isSelfMessage;
    public final Message message;
    public final C571980MOr splitData;

    public final ChapterShareState copy(Message message, ChapterShareContent chapterShareContent, boolean z, C571980MOr c571980MOr) {
        return new ChapterShareState(message, chapterShareContent, z, c571980MOr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChapterShareState)) {
            return false;
        }
        ChapterShareState chapterShareState = (ChapterShareState) obj;
        return Intrinsics.areEqual(this.message, chapterShareState.message) && Intrinsics.areEqual(this.content, chapterShareState.content) && this.isSelfMessage == chapterShareState.isSelfMessage && Intrinsics.areEqual(this.splitData, chapterShareState.splitData);
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        ChapterShareContent chapterShareContent = this.content;
        int iHashCode2 = (((iHashCode + (chapterShareContent == null ? 0 : chapterShareContent.hashCode())) * 31) + (this.isSelfMessage ? 1231 : 1237)) * 31;
        C571980MOr c571980MOr = this.splitData;
        return iHashCode2 + (c571980MOr != null ? c571980MOr.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterShareState(message=");
        sb.append(this.message);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", isSelfMessage=");
        sb.append(this.isSelfMessage);
        sb.append(", splitData=");
        sb.append(this.splitData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ChapterShareContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final C571980MOr getSplitData() {
        return this.splitData;
    }

    public final boolean isSelfMessage() {
        return this.isSelfMessage;
    }

    public ChapterShareState() {
        this(null, null, false, null);
    }

    public ChapterShareState(Message message, ChapterShareContent chapterShareContent, boolean z, C571980MOr c571980MOr) {
        this.message = message;
        this.content = chapterShareContent;
        this.isSelfMessage = z;
        this.splitData = c571980MOr;
    }
}
