package com.ss.android.ugc.aweme.search.visualsearch.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MobType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MobType[] $VALUES;
    public static final MobType DECONSTRUCT;
    public static final MobType VISUAL_TEXT;

    public static EnumEntries<MobType> getEntries() {
        return $ENTRIES;
    }

    public static MobType[] values() {
        return (MobType[]) $VALUES.clone();
    }

    static {
        MobType mobType = new MobType("VISUAL_TEXT", 0);
        VISUAL_TEXT = mobType;
        MobType mobType2 = new MobType("DECONSTRUCT", 1);
        DECONSTRUCT = mobType2;
        MobType[] mobTypeArr = {mobType, mobType2};
        $VALUES = mobTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mobTypeArr);
    }

    public static MobType valueOf(String str) {
        return (MobType) Enum.valueOf(MobType.class, str);
    }

    public MobType(String str, int i) {
    }
}
