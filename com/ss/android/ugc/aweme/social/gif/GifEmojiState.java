package com.ss.android.ugc.aweme.social.gif;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GifEmojiState implements State {
    public final GifEmoji gifEmoji;

    private Object[] getObjects() {
        return new Object[]{this.gifEmoji};
    }

    public final GifEmojiState copy(GifEmoji gifEmoji) {
        Intrinsics.checkNotNullParameter(gifEmoji, "gifEmoji");
        return new GifEmojiState(gifEmoji);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GifEmojiState) {
            return CheckNpe.checkEqual(((GifEmojiState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GifEmojiState:%s", getObjects());
    }

    public final GifEmoji getGifEmoji() {
        return this.gifEmoji;
    }

    public GifEmojiState() {
        this(new GifEmoji());
    }

    public GifEmojiState(GifEmoji gifEmoji) {
        Intrinsics.checkNotNullParameter(gifEmoji, "gifEmoji");
        this.gifEmoji = gifEmoji;
    }
}
