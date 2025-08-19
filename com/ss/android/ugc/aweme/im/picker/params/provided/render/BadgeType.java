package com.ss.android.ugc.aweme.im.picker.params.provided.render;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BadgeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BadgeType[] $VALUES;
    public static final BadgeType ACTIVE;
    public static final BadgeType AITAG;
    public static final BadgeType INCENTIVE;
    public final int value;

    public static EnumEntries<BadgeType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BadgeType[] values() {
        return (BadgeType[]) $VALUES.clone();
    }

    static {
        BadgeType badgeType = new BadgeType("ACTIVE", 0, 1);
        ACTIVE = badgeType;
        BadgeType badgeType2 = new BadgeType("AITAG", 1, 2);
        AITAG = badgeType2;
        BadgeType badgeType3 = new BadgeType("INCENTIVE", 2, 3);
        INCENTIVE = badgeType3;
        BadgeType[] badgeTypeArr = {badgeType, badgeType2, badgeType3};
        $VALUES = badgeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(badgeTypeArr);
    }

    public static BadgeType valueOf(String str) {
        return (BadgeType) Enum.valueOf(BadgeType.class, str);
    }

    public BadgeType(String str, int i, int i2) {
        this.value = i2;
    }
}
