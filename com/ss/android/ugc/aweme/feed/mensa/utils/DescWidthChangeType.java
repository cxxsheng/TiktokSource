package com.ss.android.ugc.aweme.feed.mensa.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DescWidthChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DescWidthChangeType[] $VALUES;
    public static final DescWidthChangeType DEFAULT;
    public static final DescWidthChangeType EXPAND;
    public static final DescWidthChangeType JX_STYLE_2;
    public static final DescWidthChangeType NEW_STORY;

    public static EnumEntries<DescWidthChangeType> getEntries() {
        return $ENTRIES;
    }

    public static DescWidthChangeType[] values() {
        return (DescWidthChangeType[]) $VALUES.clone();
    }

    static {
        DescWidthChangeType descWidthChangeType = new DescWidthChangeType("DEFAULT", 0);
        DEFAULT = descWidthChangeType;
        DescWidthChangeType descWidthChangeType2 = new DescWidthChangeType("NEW_STORY", 1);
        NEW_STORY = descWidthChangeType2;
        DescWidthChangeType descWidthChangeType3 = new DescWidthChangeType("JX_STYLE_2", 2);
        JX_STYLE_2 = descWidthChangeType3;
        DescWidthChangeType descWidthChangeType4 = new DescWidthChangeType("EXPAND", 3);
        EXPAND = descWidthChangeType4;
        DescWidthChangeType[] descWidthChangeTypeArr = {descWidthChangeType, descWidthChangeType2, descWidthChangeType3, descWidthChangeType4};
        $VALUES = descWidthChangeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(descWidthChangeTypeArr);
    }

    public static DescWidthChangeType valueOf(String str) {
        return (DescWidthChangeType) Enum.valueOf(DescWidthChangeType.class, str);
    }

    public DescWidthChangeType(String str, int i) {
    }
}
