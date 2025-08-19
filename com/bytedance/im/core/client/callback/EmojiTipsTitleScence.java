package com.bytedance.im.core.client.callback;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class EmojiTipsTitleScence {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EmojiTipsTitleScence[] $VALUES;
    public static final EmojiTipsTitleScence DEFAULT = new EmojiTipsTitleScence("DEFAULT", 0, 0);
    public static final EmojiTipsTitleScence SPRING_TIPS = new EmojiTipsTitleScence("SPRING_TIPS", 1, 1);
    public final int type;

    public static final /* synthetic */ EmojiTipsTitleScence[] $values() {
        return new EmojiTipsTitleScence[]{DEFAULT, SPRING_TIPS};
    }

    public static EnumEntries<EmojiTipsTitleScence> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static EmojiTipsTitleScence[] values() {
        return (EmojiTipsTitleScence[]) $VALUES.clone();
    }

    static {
        EmojiTipsTitleScence[] emojiTipsTitleScenceArr$values = $values();
        $VALUES = emojiTipsTitleScenceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(emojiTipsTitleScenceArr$values);
    }

    public static EmojiTipsTitleScence valueOf(String str) {
        return (EmojiTipsTitleScence) Enum.valueOf(EmojiTipsTitleScence.class, str);
    }

    public EmojiTipsTitleScence(String str, int i, int i2) {
        this.type = i2;
    }
}
