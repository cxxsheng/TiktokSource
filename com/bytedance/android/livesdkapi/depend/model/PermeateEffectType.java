package com.bytedance.android.livesdkapi.depend.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class PermeateEffectType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PermeateEffectType[] $VALUES;
    public static final PermeateEffectType Campaign;
    public static final PermeateEffectType Config;
    public static final PermeateEffectType Interact;
    public static final PermeateEffectType Other;
    public static final PermeateEffectType Recommend;
    public final String typeName;

    public static EnumEntries<PermeateEffectType> getEntries() {
        return $ENTRIES;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public static PermeateEffectType[] values() {
        return (PermeateEffectType[]) $VALUES.clone();
    }

    static {
        PermeateEffectType permeateEffectType = new PermeateEffectType("Recommend", 0, "recommend");
        Recommend = permeateEffectType;
        PermeateEffectType permeateEffectType2 = new PermeateEffectType("Campaign", 1, "campaign");
        Campaign = permeateEffectType2;
        PermeateEffectType permeateEffectType3 = new PermeateEffectType("Interact", 2, "interact");
        Interact = permeateEffectType3;
        PermeateEffectType permeateEffectType4 = new PermeateEffectType("Config", 3, "config");
        Config = permeateEffectType4;
        PermeateEffectType permeateEffectType5 = new PermeateEffectType("Other", 4, "other");
        Other = permeateEffectType5;
        PermeateEffectType[] permeateEffectTypeArr = {permeateEffectType, permeateEffectType2, permeateEffectType3, permeateEffectType4, permeateEffectType5};
        $VALUES = permeateEffectTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(permeateEffectTypeArr);
    }

    public static PermeateEffectType valueOf(String str) {
        return (PermeateEffectType) Enum.valueOf(PermeateEffectType.class, str);
    }

    public PermeateEffectType(String str, int i, String str2) {
        this.typeName = str2;
    }
}
