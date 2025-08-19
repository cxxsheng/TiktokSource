package com.ss.android.ugc.aweme.ml.video.channel.repository;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class ProcessType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProcessType[] $VALUES;
    public static final ProcessType APPEND;
    public static final ProcessType DYNAMIC_INSERT;
    public static final ProcessType GRID_CHANGE;
    public static final ProcessType NEW_USER_INSERT;
    public static final ProcessType REMOVE_LIST_LAST;
    public static final ProcessType REPLACE;

    public static EnumEntries<ProcessType> getEntries() {
        return $ENTRIES;
    }

    public static ProcessType[] values() {
        return (ProcessType[]) $VALUES.clone();
    }

    static {
        ProcessType processType = new ProcessType("APPEND", 0);
        APPEND = processType;
        ProcessType processType2 = new ProcessType("REPLACE", 1);
        REPLACE = processType2;
        ProcessType processType3 = new ProcessType("GRID_CHANGE", 2);
        GRID_CHANGE = processType3;
        ProcessType processType4 = new ProcessType("REMOVE_LIST_LAST", 3);
        REMOVE_LIST_LAST = processType4;
        ProcessType processType5 = new ProcessType("NEW_USER_INSERT", 4);
        NEW_USER_INSERT = processType5;
        ProcessType processType6 = new ProcessType("DYNAMIC_INSERT", 5);
        DYNAMIC_INSERT = processType6;
        ProcessType[] processTypeArr = {processType, processType2, processType3, processType4, processType5, processType6};
        $VALUES = processTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(processTypeArr);
    }

    public static ProcessType valueOf(String str) {
        return (ProcessType) Enum.valueOf(ProcessType.class, str);
    }

    public ProcessType(String str, int i) {
    }
}
