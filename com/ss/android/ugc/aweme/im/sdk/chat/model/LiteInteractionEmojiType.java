package com.ss.android.ugc.aweme.im.sdk.chat.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class LiteInteractionEmojiType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiteInteractionEmojiType[] $VALUES;
    public final int type;
    public static final LiteInteractionEmojiType MORNING_PUNCH_TYPE = new LiteInteractionEmojiType("MORNING_PUNCH_TYPE", 0, 1);
    public static final LiteInteractionEmojiType MORNING_PUNCH_DIGG_TYPE = new LiteInteractionEmojiType("MORNING_PUNCH_DIGG_TYPE", 1, 2);

    public static final /* synthetic */ LiteInteractionEmojiType[] $values() {
        return new LiteInteractionEmojiType[]{MORNING_PUNCH_TYPE, MORNING_PUNCH_DIGG_TYPE};
    }

    public static EnumEntries<LiteInteractionEmojiType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LiteInteractionEmojiType[] values() {
        return (LiteInteractionEmojiType[]) $VALUES.clone();
    }

    static {
        LiteInteractionEmojiType[] liteInteractionEmojiTypeArr$values = $values();
        $VALUES = liteInteractionEmojiTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(liteInteractionEmojiTypeArr$values);
    }

    public static LiteInteractionEmojiType valueOf(String str) {
        return (LiteInteractionEmojiType) Enum.valueOf(LiteInteractionEmojiType.class, str);
    }

    public LiteInteractionEmojiType(String str, int i, int i2) {
        this.type = i2;
    }
}
