package com.ss.android.ugc.aweme.comment.api.bravo.config;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FastEmojiConfig implements Serializable {
    public List<String> emojiList;
    public boolean x3Style;

    public final Object[] LIZ() {
        return new Object[]{this.emojiList, Boolean.valueOf(this.x3Style)};
    }

    public final FastEmojiConfig copy(List<String> emojiList, boolean z) {
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        return new FastEmojiConfig(emojiList, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FastEmojiConfig) {
            return CheckNpe.checkEqual(((FastEmojiConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FastEmojiConfig:%s,%s", LIZ());
    }

    public final List<String> getEmojiList() {
        return this.emojiList;
    }

    public final boolean getX3Style() {
        return this.x3Style;
    }

    public FastEmojiConfig() {
        this(CollectionsKt__CollectionsKt.emptyList(), false);
    }

    public final void setX3Style(boolean z) {
        this.x3Style = z;
    }

    public final void setEmojiList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.emojiList = list;
    }

    public FastEmojiConfig(List<String> emojiList, boolean z) {
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        this.emojiList = emojiList;
        this.x3Style = z;
    }
}
