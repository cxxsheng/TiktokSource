package com.ss.android.ugc.aweme.aicreation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ProcessType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProcessType[] $VALUES;
    public static final ProcessType MULTI_MODE;
    public static final ProcessType OLD;

    public static EnumEntries<ProcessType> getEntries() {
        return $ENTRIES;
    }

    public static ProcessType[] values() {
        return (ProcessType[]) $VALUES.clone();
    }

    static {
        ProcessType processType = new ProcessType("OLD", 0);
        OLD = processType;
        ProcessType processType2 = new ProcessType("MULTI_MODE", 1);
        MULTI_MODE = processType2;
        ProcessType[] processTypeArr = {processType, processType2};
        $VALUES = processTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(processTypeArr);
    }

    public static ProcessType valueOf(String str) {
        return (ProcessType) Enum.valueOf(ProcessType.class, str);
    }

    public ProcessType(String str, int i) {
    }
}
