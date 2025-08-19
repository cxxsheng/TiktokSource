package com.ss.android.ugc.aweme.lego;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class ProcessType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProcessType[] $VALUES;
    public static final ProcessType ALL = new ProcessType("ALL", 0);
    public static final ProcessType MAIN = new ProcessType("MAIN", 1);
    public static final ProcessType SUB = new ProcessType("SUB", 2);

    public static final /* synthetic */ ProcessType[] $values() {
        return new ProcessType[]{ALL, MAIN, SUB};
    }

    public static EnumEntries<ProcessType> getEntries() {
        return $ENTRIES;
    }

    public static ProcessType[] values() {
        return (ProcessType[]) $VALUES.clone();
    }

    static {
        ProcessType[] processTypeArr$values = $values();
        $VALUES = processTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(processTypeArr$values);
    }

    public static ProcessType valueOf(String str) {
        return (ProcessType) Enum.valueOf(ProcessType.class, str);
    }

    public ProcessType(String str, int i) {
    }
}
