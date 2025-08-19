package com.bytedance.android.livesdkapi.depend.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class InsertEffectType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InsertEffectType[] $VALUES;
    public static final InsertEffectType Campaign;
    public static final InsertEffectType Config;
    public static final InsertEffectType Interact;
    public static final InsertEffectType Other;
    public static final InsertEffectType Recommend;

    public static EnumEntries<InsertEffectType> getEntries() {
        return $ENTRIES;
    }

    public static InsertEffectType[] values() {
        return (InsertEffectType[]) $VALUES.clone();
    }

    static {
        InsertEffectType insertEffectType = new InsertEffectType("Recommend", 0);
        Recommend = insertEffectType;
        InsertEffectType insertEffectType2 = new InsertEffectType("Campaign", 1);
        Campaign = insertEffectType2;
        InsertEffectType insertEffectType3 = new InsertEffectType("Interact", 2);
        Interact = insertEffectType3;
        InsertEffectType insertEffectType4 = new InsertEffectType("Config", 3);
        Config = insertEffectType4;
        InsertEffectType insertEffectType5 = new InsertEffectType("Other", 4);
        Other = insertEffectType5;
        InsertEffectType[] insertEffectTypeArr = {insertEffectType, insertEffectType2, insertEffectType3, insertEffectType4, insertEffectType5};
        $VALUES = insertEffectTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(insertEffectTypeArr);
    }

    public static InsertEffectType valueOf(String str) {
        return (InsertEffectType) Enum.valueOf(InsertEffectType.class, str);
    }

    public InsertEffectType(String str, int i) {
    }
}
