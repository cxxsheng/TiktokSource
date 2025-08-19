package com.ss.android.ugc.aweme.memories;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FlashbackEntranceCategory {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FlashbackEntranceCategory[] $VALUES;
    public static final FlashbackEntranceCategory AWEME_FLASHBACK;
    public static final FlashbackEntranceCategory DEFAULT;
    public static final FlashbackEntranceCategory LOCAL_FLASHBACK;

    public static EnumEntries<FlashbackEntranceCategory> getEntries() {
        return $ENTRIES;
    }

    public static FlashbackEntranceCategory[] values() {
        return (FlashbackEntranceCategory[]) $VALUES.clone();
    }

    static {
        FlashbackEntranceCategory flashbackEntranceCategory = new FlashbackEntranceCategory("DEFAULT", 0);
        DEFAULT = flashbackEntranceCategory;
        FlashbackEntranceCategory flashbackEntranceCategory2 = new FlashbackEntranceCategory("AWEME_FLASHBACK", 1);
        AWEME_FLASHBACK = flashbackEntranceCategory2;
        FlashbackEntranceCategory flashbackEntranceCategory3 = new FlashbackEntranceCategory("LOCAL_FLASHBACK", 2);
        LOCAL_FLASHBACK = flashbackEntranceCategory3;
        FlashbackEntranceCategory[] flashbackEntranceCategoryArr = {flashbackEntranceCategory, flashbackEntranceCategory2, flashbackEntranceCategory3};
        $VALUES = flashbackEntranceCategoryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(flashbackEntranceCategoryArr);
    }

    public static FlashbackEntranceCategory valueOf(String str) {
        return (FlashbackEntranceCategory) Enum.valueOf(FlashbackEntranceCategory.class, str);
    }

    public FlashbackEntranceCategory(String str, int i) {
    }
}
