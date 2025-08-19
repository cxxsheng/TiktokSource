package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.replyemoji;

import X.AbstractC1707310uQA;
import X.C05I4;
import X.C1705440uN9;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GeneralReplyEmojiState extends C05I4 {
    public final Function1<AbstractC1707310uQA, Unit> click;
    public final C1705440uN9 config;
    public final List<AbstractC1707310uQA> emojiList;
    public final boolean isWallpaperSet;
    public final boolean show;

    public final GeneralReplyEmojiState copy(boolean z, boolean z2, List<? extends AbstractC1707310uQA> emojiList, Function1<? super AbstractC1707310uQA, Unit> function1, C1705440uN9 c1705440uN9) {
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        return new GeneralReplyEmojiState(z, z2, emojiList, function1, c1705440uN9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneralReplyEmojiState)) {
            return false;
        }
        GeneralReplyEmojiState generalReplyEmojiState = (GeneralReplyEmojiState) obj;
        return this.show == generalReplyEmojiState.show && this.isWallpaperSet == generalReplyEmojiState.isWallpaperSet && Intrinsics.areEqual(this.emojiList, generalReplyEmojiState.emojiList) && Intrinsics.areEqual(this.click, generalReplyEmojiState.click) && Intrinsics.areEqual(this.config, generalReplyEmojiState.config);
    }

    public int hashCode() {
        int iHashCode = (((((this.show ? 1231 : 1237) * 31) + (this.isWallpaperSet ? 1231 : 1237)) * 31) + this.emojiList.hashCode()) * 31;
        Function1<AbstractC1707310uQA, Unit> function1 = this.click;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        C1705440uN9 c1705440uN9 = this.config;
        return iHashCode2 + (c1705440uN9 != null ? c1705440uN9.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralReplyEmojiState(show=");
        sb.append(this.show);
        sb.append(", isWallpaperSet=");
        sb.append(this.isWallpaperSet);
        sb.append(", emojiList=");
        sb.append(this.emojiList);
        sb.append(", click=");
        sb.append(this.click);
        sb.append(", config=");
        sb.append(this.config);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Function1<AbstractC1707310uQA, Unit> getClick() {
        return this.click;
    }

    public final C1705440uN9 getConfig() {
        return this.config;
    }

    public final List<AbstractC1707310uQA> getEmojiList() {
        return this.emojiList;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final boolean isWallpaperSet() {
        return this.isWallpaperSet;
    }

    public GeneralReplyEmojiState() {
        this(false, false, CollectionsKt__CollectionsKt.emptyList(), null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GeneralReplyEmojiState(boolean z, boolean z2, List<? extends AbstractC1707310uQA> emojiList, Function1<? super AbstractC1707310uQA, Unit> function1, C1705440uN9 c1705440uN9) {
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        this.show = z;
        this.isWallpaperSet = z2;
        this.emojiList = emojiList;
        this.click = function1;
        this.config = c1705440uN9;
    }
}
