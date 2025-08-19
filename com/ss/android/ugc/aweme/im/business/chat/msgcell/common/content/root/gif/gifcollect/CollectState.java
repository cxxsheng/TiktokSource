package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.gifcollect;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CollectState extends C05I4 {
    public final Integer commonBgRes;
    public final EmojiContent emojiContent;
    public final Message message;
    public final boolean show;
    public final Integer wallPaperBgRes;

    public final CollectState copy(EmojiContent emojiContent, Message message, Integer num, Integer num2, boolean z) {
        return new CollectState(emojiContent, message, num, num2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectState)) {
            return false;
        }
        CollectState collectState = (CollectState) obj;
        return Intrinsics.areEqual(this.emojiContent, collectState.emojiContent) && Intrinsics.areEqual(this.message, collectState.message) && Intrinsics.areEqual(this.wallPaperBgRes, collectState.wallPaperBgRes) && Intrinsics.areEqual(this.commonBgRes, collectState.commonBgRes) && this.show == collectState.show;
    }

    public int hashCode() {
        EmojiContent emojiContent = this.emojiContent;
        int iHashCode = (emojiContent == null ? 0 : emojiContent.hashCode()) * 31;
        Message message = this.message;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        Integer num = this.wallPaperBgRes;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.commonBgRes;
        return ((iHashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.show ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectState(emojiContent=");
        sb.append(this.emojiContent);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", wallPaperBgRes=");
        sb.append(this.wallPaperBgRes);
        sb.append(", commonBgRes=");
        sb.append(this.commonBgRes);
        sb.append(", show=");
        sb.append(this.show);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCommonBgRes() {
        return this.commonBgRes;
    }

    public final EmojiContent getEmojiContent() {
        return this.emojiContent;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final Integer getWallPaperBgRes() {
        return this.wallPaperBgRes;
    }

    public CollectState() {
        this(null, null, null, null, false);
    }

    public CollectState(EmojiContent emojiContent, Message message, Integer num, Integer num2, boolean z) {
        this.emojiContent = emojiContent;
        this.message = message;
        this.wallPaperBgRes = num;
        this.commonBgRes = num2;
        this.show = z;
    }
}
