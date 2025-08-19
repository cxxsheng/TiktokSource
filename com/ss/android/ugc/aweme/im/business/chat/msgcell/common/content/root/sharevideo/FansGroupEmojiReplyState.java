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
public final class FansGroupEmojiReplyState extends C05I4 {
    public final int bgRes;
    public final Function1<Integer, Unit> click;
    public final List<BaseEmoji> emojiList;
    public final boolean show;

    public final FansGroupEmojiReplyState copy(boolean z, int i, List<? extends BaseEmoji> emojiList, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        return new FansGroupEmojiReplyState(z, i, emojiList, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FansGroupEmojiReplyState)) {
            return false;
        }
        FansGroupEmojiReplyState fansGroupEmojiReplyState = (FansGroupEmojiReplyState) obj;
        return this.show == fansGroupEmojiReplyState.show && this.bgRes == fansGroupEmojiReplyState.bgRes && Intrinsics.areEqual(this.emojiList, fansGroupEmojiReplyState.emojiList) && Intrinsics.areEqual(this.click, fansGroupEmojiReplyState.click);
    }

    public int hashCode() {
        int iHashCode = (((((this.show ? 1231 : 1237) * 31) + this.bgRes) * 31) + this.emojiList.hashCode()) * 31;
        Function1<Integer, Unit> function1 = this.click;
        return iHashCode + (function1 == null ? 0 : function1.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansGroupEmojiReplyState(show=");
        sb.append(this.show);
        sb.append(", bgRes=");
        sb.append(this.bgRes);
        sb.append(", emojiList=");
        sb.append(this.emojiList);
        sb.append(", click=");
        sb.append(this.click);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getBgRes() {
        return this.bgRes;
    }

    public final Function1<Integer, Unit> getClick() {
        return this.click;
    }

    public final List<BaseEmoji> getEmojiList() {
        return this.emojiList;
    }

    public final boolean getShow() {
        return this.show;
    }

    public FansGroupEmojiReplyState() {
        this(false, 0, CollectionsKt__CollectionsKt.emptyList(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FansGroupEmojiReplyState(boolean z, int i, List<? extends BaseEmoji> emojiList, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        this.show = z;
        this.bgRes = i;
        this.emojiList = emojiList;
        this.click = function1;
    }
}
