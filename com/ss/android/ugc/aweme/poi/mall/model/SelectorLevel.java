package com.ss.android.ugc.aweme.poi.mall.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class SelectorLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectorLevel[] $VALUES;
    public static final SelectorLevel HEAD_TYPE;
    public static final SelectorLevel SECOND_TYPE;
    public static final SelectorLevel THIRD_TYPE;
    public final String level;

    public static EnumEntries<SelectorLevel> getEntries() {
        return $ENTRIES;
    }

    public final String getLevel() {
        return this.level;
    }

    public static SelectorLevel[] values() {
        return (SelectorLevel[]) $VALUES.clone();
    }

    static {
        SelectorLevel selectorLevel = new SelectorLevel("HEAD_TYPE", 0, "head_tab");
        HEAD_TYPE = selectorLevel;
        SelectorLevel selectorLevel2 = new SelectorLevel("SECOND_TYPE", 1, "second_tab");
        SECOND_TYPE = selectorLevel2;
        SelectorLevel selectorLevel3 = new SelectorLevel("THIRD_TYPE", 2, "third_tab");
        THIRD_TYPE = selectorLevel3;
        SelectorLevel[] selectorLevelArr = {selectorLevel, selectorLevel2, selectorLevel3};
        $VALUES = selectorLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(selectorLevelArr);
    }

    public static SelectorLevel valueOf(String str) {
        return (SelectorLevel) Enum.valueOf(SelectorLevel.class, str);
    }

    public SelectorLevel(String str, int i, String str2) {
        this.level = str2;
    }
}
