package com.ss.android.ugc.aweme.comment.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class IMFastChatEmoji extends CommentEmoji {
    public String emojiLogId;
    public String groupId;
    public boolean isRecommend;
    public final String source;

    public final String LJIIIIZZ() {
        return this.emojiLogId;
    }

    public final String LJIIIZ() {
        return this.groupId;
    }

    public final String LJIIJ() {
        return this.source;
    }

    public final boolean LJIIJJI() {
        return this.isRecommend;
    }

    public final void LJIIL(String str) {
        this.emojiLogId = str;
    }

    public final void LJIILIIL(String str) {
        this.groupId = str;
    }

    public final void LJIILJJIL(boolean z) {
        this.isRecommend = z;
    }

    public IMFastChatEmoji(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
    }
}
