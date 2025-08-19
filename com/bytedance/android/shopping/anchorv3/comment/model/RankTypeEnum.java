package com.bytedance.android.shopping.anchorv3.comment.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class RankTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RankTypeEnum[] $VALUES;
    public static final RankTypeEnum BAD;
    public static final RankTypeEnum GOOD;
    public static final RankTypeEnum MIDDLE;
    public final int value;

    public static EnumEntries<RankTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RankTypeEnum[] values() {
        return (RankTypeEnum[]) $VALUES.clone();
    }

    static {
        RankTypeEnum rankTypeEnum = new RankTypeEnum("GOOD", 0, 1);
        GOOD = rankTypeEnum;
        RankTypeEnum rankTypeEnum2 = new RankTypeEnum("MIDDLE", 1, 2);
        MIDDLE = rankTypeEnum2;
        RankTypeEnum rankTypeEnum3 = new RankTypeEnum("BAD", 2, 3);
        BAD = rankTypeEnum3;
        RankTypeEnum[] rankTypeEnumArr = {rankTypeEnum, rankTypeEnum2, rankTypeEnum3};
        $VALUES = rankTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rankTypeEnumArr);
    }

    public static RankTypeEnum valueOf(String str) {
        return (RankTypeEnum) Enum.valueOf(RankTypeEnum.class, str);
    }

    public RankTypeEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
