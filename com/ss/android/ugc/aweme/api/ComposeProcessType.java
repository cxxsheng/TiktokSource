package com.ss.android.ugc.aweme.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class ComposeProcessType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComposeProcessType[] $VALUES;
    public static final ComposeProcessType ADD;
    public static final ComposeProcessType REMOVE;
    public static final ComposeProcessType REPLACE_NEW;
    public static final ComposeProcessType REPLACE_OLD;
    public static final ComposeProcessType SET;
    public static final ComposeProcessType UPDATE;

    public static EnumEntries<ComposeProcessType> getEntries() {
        return $ENTRIES;
    }

    public static ComposeProcessType[] values() {
        return (ComposeProcessType[]) $VALUES.clone();
    }

    static {
        ComposeProcessType composeProcessType = new ComposeProcessType("ADD", 0);
        ADD = composeProcessType;
        ComposeProcessType composeProcessType2 = new ComposeProcessType("REMOVE", 1);
        REMOVE = composeProcessType2;
        ComposeProcessType composeProcessType3 = new ComposeProcessType("REPLACE_OLD", 2);
        REPLACE_OLD = composeProcessType3;
        ComposeProcessType composeProcessType4 = new ComposeProcessType("REPLACE_NEW", 3);
        REPLACE_NEW = composeProcessType4;
        ComposeProcessType composeProcessType5 = new ComposeProcessType("SET", 4);
        SET = composeProcessType5;
        ComposeProcessType composeProcessType6 = new ComposeProcessType("UPDATE", 5);
        UPDATE = composeProcessType6;
        ComposeProcessType[] composeProcessTypeArr = {composeProcessType, composeProcessType2, composeProcessType3, composeProcessType4, composeProcessType5, composeProcessType6};
        $VALUES = composeProcessTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(composeProcessTypeArr);
    }

    public static ComposeProcessType valueOf(String str) {
        return (ComposeProcessType) Enum.valueOf(ComposeProcessType.class, str);
    }

    public ComposeProcessType(String str, int i) {
    }
}
