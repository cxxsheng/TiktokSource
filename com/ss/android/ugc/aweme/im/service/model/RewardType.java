package com.ss.android.ugc.aweme.im.service.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class RewardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RewardType[] $VALUES;
    public static final RewardType CASH;
    public static final RewardType GOLD;
    public static final RewardType UNKNOWN;
    public final int value;

    public static EnumEntries<RewardType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RewardType[] values() {
        return (RewardType[]) $VALUES.clone();
    }

    static {
        RewardType rewardType = new RewardType("UNKNOWN", 0, 0);
        UNKNOWN = rewardType;
        RewardType rewardType2 = new RewardType("GOLD", 1, 1);
        GOLD = rewardType2;
        RewardType rewardType3 = new RewardType("CASH", 2, 2);
        CASH = rewardType3;
        RewardType[] rewardTypeArr = {rewardType, rewardType2, rewardType3};
        $VALUES = rewardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rewardTypeArr);
    }

    public static RewardType valueOf(String str) {
        return (RewardType) Enum.valueOf(RewardType.class, str);
    }

    public RewardType(String str, int i, int i2) {
        this.value = i2;
    }
}
