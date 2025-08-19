package com.bytedance.im.core.internal.link.handler.conversation.member;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class ProcessType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProcessType[] $VALUES;
    public static final ProcessType DIFF;
    public static final ProcessType FULL;

    public static EnumEntries<ProcessType> getEntries() {
        return $ENTRIES;
    }

    public static ProcessType[] values() {
        return (ProcessType[]) $VALUES.clone();
    }

    static {
        ProcessType processType = new ProcessType("DIFF", 0);
        DIFF = processType;
        ProcessType processType2 = new ProcessType("FULL", 1);
        FULL = processType2;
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
