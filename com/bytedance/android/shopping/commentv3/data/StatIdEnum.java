package com.bytedance.android.shopping.commentv3.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class StatIdEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StatIdEnum[] $VALUES;
    public static final StatIdEnum ALL;
    public static final StatIdEnum APPEND_COMMENT;
    public static final StatIdEnum BAD;
    public static final StatIdEnum INVALID;
    public static final StatIdEnum JUST_SO_SO;
    public static final StatIdEnum JUST_SO_SO_OR_BAD;
    public static final StatIdEnum NEWEST;
    public static final StatIdEnum PIC_VIDEO;
    public static final StatIdEnum VERY_GOOD;
    public long id;

    public static EnumEntries<StatIdEnum> getEntries() {
        return $ENTRIES;
    }

    public final long getId() {
        return this.id;
    }

    public static StatIdEnum[] values() {
        return (StatIdEnum[]) $VALUES.clone();
    }

    static {
        StatIdEnum statIdEnum = new StatIdEnum("INVALID", 0, -1L);
        INVALID = statIdEnum;
        StatIdEnum statIdEnum2 = new StatIdEnum("ALL", 1, 1L);
        ALL = statIdEnum2;
        StatIdEnum statIdEnum3 = new StatIdEnum("PIC_VIDEO", 2, 2L);
        PIC_VIDEO = statIdEnum3;
        StatIdEnum statIdEnum4 = new StatIdEnum("VERY_GOOD", 3, 3L);
        VERY_GOOD = statIdEnum4;
        StatIdEnum statIdEnum5 = new StatIdEnum("JUST_SO_SO", 4, 4L);
        JUST_SO_SO = statIdEnum5;
        StatIdEnum statIdEnum6 = new StatIdEnum("APPEND_COMMENT", 5, 5L);
        APPEND_COMMENT = statIdEnum6;
        StatIdEnum statIdEnum7 = new StatIdEnum("BAD", 6, 6L);
        BAD = statIdEnum7;
        StatIdEnum statIdEnum8 = new StatIdEnum("NEWEST", 7, 7L);
        NEWEST = statIdEnum8;
        StatIdEnum statIdEnum9 = new StatIdEnum("JUST_SO_SO_OR_BAD", 8, 8L);
        JUST_SO_SO_OR_BAD = statIdEnum9;
        StatIdEnum[] statIdEnumArr = {statIdEnum, statIdEnum2, statIdEnum3, statIdEnum4, statIdEnum5, statIdEnum6, statIdEnum7, statIdEnum8, statIdEnum9};
        $VALUES = statIdEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statIdEnumArr);
    }

    public final void setId(long j) {
        this.id = j;
    }

    public static StatIdEnum valueOf(String str) {
        return (StatIdEnum) Enum.valueOf(StatIdEnum.class, str);
    }

    public StatIdEnum(String str, int i, long j) {
        this.id = j;
    }
}
