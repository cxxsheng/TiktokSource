package com.ss.android.ugc.aweme.poi.virgo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class VirgoStrategyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VirgoStrategyType[] $VALUES;
    public static final VirgoStrategyType Opti;
    public static final VirgoStrategyType Pitaya;
    public static final VirgoStrategyType Smart;

    public static EnumEntries<VirgoStrategyType> getEntries() {
        return $ENTRIES;
    }

    public static VirgoStrategyType[] values() {
        return (VirgoStrategyType[]) $VALUES.clone();
    }

    static {
        VirgoStrategyType virgoStrategyType = new VirgoStrategyType("Opti", 0);
        Opti = virgoStrategyType;
        VirgoStrategyType virgoStrategyType2 = new VirgoStrategyType("Smart", 1);
        Smart = virgoStrategyType2;
        VirgoStrategyType virgoStrategyType3 = new VirgoStrategyType("Pitaya", 2);
        Pitaya = virgoStrategyType3;
        VirgoStrategyType[] virgoStrategyTypeArr = {virgoStrategyType, virgoStrategyType2, virgoStrategyType3};
        $VALUES = virgoStrategyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(virgoStrategyTypeArr);
    }

    public static VirgoStrategyType valueOf(String str) {
        return (VirgoStrategyType) Enum.valueOf(VirgoStrategyType.class, str);
    }

    public VirgoStrategyType(String str, int i) {
    }
}
