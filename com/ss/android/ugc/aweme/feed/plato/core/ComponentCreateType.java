package com.ss.android.ugc.aweme.feed.plato.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ComponentCreateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComponentCreateType[] $VALUES;
    public static final ComponentCreateType BOOT_FINISH;
    public static final ComponentCreateType BOOT_START;

    public static EnumEntries<ComponentCreateType> getEntries() {
        return $ENTRIES;
    }

    public static ComponentCreateType[] values() {
        return (ComponentCreateType[]) $VALUES.clone();
    }

    static {
        ComponentCreateType componentCreateType = new ComponentCreateType("BOOT_START", 0);
        BOOT_START = componentCreateType;
        ComponentCreateType componentCreateType2 = new ComponentCreateType("BOOT_FINISH", 1);
        BOOT_FINISH = componentCreateType2;
        ComponentCreateType[] componentCreateTypeArr = {componentCreateType, componentCreateType2};
        $VALUES = componentCreateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(componentCreateTypeArr);
    }

    public static ComponentCreateType valueOf(String str) {
        return (ComponentCreateType) Enum.valueOf(ComponentCreateType.class, str);
    }

    public ComponentCreateType(String str, int i) {
    }
}
