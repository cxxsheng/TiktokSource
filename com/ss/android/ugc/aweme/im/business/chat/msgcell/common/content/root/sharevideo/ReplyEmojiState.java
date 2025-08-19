package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ReplyEmojiState extends C05I4 {
    public final Function1<Integer, Unit> click;
    public final List<BaseEmoji> emojiList;
    public final List<String> emojiNames;
    public final boolean isWallpaperSet;
    public final boolean show;

    public final ReplyEmojiState copy(boolean z, boolean z2, List<? extends BaseEmoji> emojiList, List<String> emojiNames, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        Intrinsics.checkNotNullParameter(emojiNames, "emojiNames");
        return new ReplyEmojiState(z, z2, emojiList, emojiNames, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReplyEmojiState)) {
            return false;
        }
        ReplyEmojiState replyEmojiState = (ReplyEmojiState) obj;
        return this.show == replyEmojiState.show && this.isWallpaperSet == replyEmojiState.isWallpaperSet && Intrinsics.areEqual(this.emojiList, replyEmojiState.emojiList) && Intrinsics.areEqual(this.emojiNames, replyEmojiState.emojiNames) && Intrinsics.areEqual(this.click, replyEmojiState.click);
    }

    public int hashCode() {
        int iHashCode = (((((((this.show ? 1231 : 1237) * 31) + (this.isWallpaperSet ? 1231 : 1237)) * 31) + this.emojiList.hashCode()) * 31) + this.emojiNames.hashCode()) * 31;
        Function1<Integer, Unit> function1 = this.click;
        return iHashCode + (function1 == null ? 0 : function1.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyEmojiState(show=");
        sb.append(this.show);
        sb.append(", isWallpaperSet=");
        sb.append(this.isWallpaperSet);
        sb.append(", emojiList=");
        sb.append(this.emojiList);
        sb.append(", emojiNames=");
        sb.append(this.emojiNames);
        sb.append(", click=");
        sb.append(this.click);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Function1<Integer, Unit> getClick() {
        return this.click;
    }

    public final List<BaseEmoji> getEmojiList() {
        return this.emojiList;
    }

    public final List<String> getEmojiNames() {
        return this.emojiNames;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final boolean isWallpaperSet() {
        return this.isWallpaperSet;
    }

    public ReplyEmojiState() {
        this(false, false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReplyEmojiState(boolean z, boolean z2, List<? extends BaseEmoji> emojiList, List<String> emojiNames, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        Intrinsics.checkNotNullParameter(emojiNames, "emojiNames");
        this.show = z;
        this.isWallpaperSet = z2;
        this.emojiList = emojiList;
        this.emojiNames = emojiNames;
        this.click = function1;
    }
}
