package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InitiativeLoadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InitiativeLoadType[] $VALUES;
    public static final InitiativeLoadType LOAD_LATEST;
    public static final InitiativeLoadType LOAD_MORE;
    public static final InitiativeLoadType REFRESH;

    public static EnumEntries<InitiativeLoadType> getEntries() {
        return $ENTRIES;
    }

    public static InitiativeLoadType[] values() {
        return (InitiativeLoadType[]) $VALUES.clone();
    }

    static {
        InitiativeLoadType initiativeLoadType = new InitiativeLoadType("REFRESH", 0);
        REFRESH = initiativeLoadType;
        InitiativeLoadType initiativeLoadType2 = new InitiativeLoadType("LOAD_MORE", 1);
        LOAD_MORE = initiativeLoadType2;
        InitiativeLoadType initiativeLoadType3 = new InitiativeLoadType("LOAD_LATEST", 2);
        LOAD_LATEST = initiativeLoadType3;
        InitiativeLoadType[] initiativeLoadTypeArr = {initiativeLoadType, initiativeLoadType2, initiativeLoadType3};
        $VALUES = initiativeLoadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(initiativeLoadTypeArr);
    }

    public static InitiativeLoadType valueOf(String str) {
        return (InitiativeLoadType) Enum.valueOf(InitiativeLoadType.class, str);
    }

    public InitiativeLoadType(String str, int i) {
    }
}
