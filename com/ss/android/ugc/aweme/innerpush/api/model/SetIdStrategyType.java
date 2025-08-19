package com.ss.android.ugc.aweme.innerpush.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SetIdStrategyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SetIdStrategyType[] $VALUES;
    public static final SetIdStrategyType BATCH = new SetIdStrategyType("BATCH", 0, 1);
    public static final SetIdStrategyType SHARE = new SetIdStrategyType("SHARE", 1, 2);
    public final int value;

    public static final /* synthetic */ SetIdStrategyType[] $values() {
        return new SetIdStrategyType[]{BATCH, SHARE};
    }

    public static EnumEntries<SetIdStrategyType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SetIdStrategyType[] values() {
        return (SetIdStrategyType[]) $VALUES.clone();
    }

    static {
        SetIdStrategyType[] setIdStrategyTypeArr$values = $values();
        $VALUES = setIdStrategyTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(setIdStrategyTypeArr$values);
    }

    public static SetIdStrategyType valueOf(String str) {
        return (SetIdStrategyType) Enum.valueOf(SetIdStrategyType.class, str);
    }

    public SetIdStrategyType(String str, int i, int i2) {
        this.value = i2;
    }
}
