package com.ss.android.ugc.aweme.services.external.generalpost;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class PastMemoryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PastMemoryType[] $VALUES;
    public final int type;
    public static final PastMemoryType PastMemorySubType_ACTIVITY = new PastMemoryType("PastMemorySubType_ACTIVITY", 0, 1);
    public static final PastMemoryType PastMemorySubType_PROMOT = new PastMemoryType("PastMemorySubType_PROMOT", 1, 2);
    public static final PastMemoryType PastMemorySubType_TODAY_IN_HISTORY = new PastMemoryType("PastMemorySubType_TODAY_IN_HISTORY", 2, 3);
    public static final PastMemoryType PastMemorySubType_TODAY_IN_HISTORY_LOCAL = new PastMemoryType("PastMemorySubType_TODAY_IN_HISTORY_LOCAL", 3, 4);
    public static final PastMemoryType PastMemorySubType_MONTH_REVIEW = new PastMemoryType("PastMemorySubType_MONTH_REVIEW", 4, 5);
    public static final PastMemoryType PastMemorySubType_MOMENT_RELIVE = new PastMemoryType("PastMemorySubType_MOMENT_RELIVE", 5, 6);
    public static final PastMemoryType PastMemorySubType_SPECIFIC_REVIEW = new PastMemoryType("PastMemorySubType_SPECIFIC_REVIEW", 6, 7);
    public static final PastMemoryType PastMemorySubType_ANNIVERASARY = new PastMemoryType("PastMemorySubType_ANNIVERASARY", 7, 8);
    public static final PastMemoryType PastMemorySubType_MILESTONE = new PastMemoryType("PastMemorySubType_MILESTONE", 8, 9);
    public static final PastMemoryType PastMemorySubType_THEME_STORY = new PastMemoryType("PastMemorySubType_THEME_STORY", 9, 10);

    public static final /* synthetic */ PastMemoryType[] $values() {
        return new PastMemoryType[]{PastMemorySubType_ACTIVITY, PastMemorySubType_PROMOT, PastMemorySubType_TODAY_IN_HISTORY, PastMemorySubType_TODAY_IN_HISTORY_LOCAL, PastMemorySubType_MONTH_REVIEW, PastMemorySubType_MOMENT_RELIVE, PastMemorySubType_SPECIFIC_REVIEW, PastMemorySubType_ANNIVERASARY, PastMemorySubType_MILESTONE, PastMemorySubType_THEME_STORY};
    }

    public static EnumEntries<PastMemoryType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static PastMemoryType[] values() {
        return (PastMemoryType[]) $VALUES.clone();
    }

    static {
        PastMemoryType[] pastMemoryTypeArr$values = $values();
        $VALUES = pastMemoryTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pastMemoryTypeArr$values);
    }

    public static PastMemoryType valueOf(String str) {
        return (PastMemoryType) Enum.valueOf(PastMemoryType.class, str);
    }

    public PastMemoryType(String str, int i, int i2) {
        this.type = i2;
    }
}
