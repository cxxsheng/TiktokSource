package com.bytedance.im.core.internal.link.handler.conversation.member;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ProcessStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProcessStatus[] $VALUES;
    public static final ProcessStatus DEFAULT;
    public static final ProcessStatus FAILED;
    public static final ProcessStatus FINISH;
    public static final ProcessStatus SUCCESS;

    public static EnumEntries<ProcessStatus> getEntries() {
        return $ENTRIES;
    }

    public static ProcessStatus[] values() {
        return (ProcessStatus[]) $VALUES.clone();
    }

    static {
        ProcessStatus processStatus = new ProcessStatus("DEFAULT", 0);
        DEFAULT = processStatus;
        ProcessStatus processStatus2 = new ProcessStatus("FINISH", 1);
        FINISH = processStatus2;
        ProcessStatus processStatus3 = new ProcessStatus("FAILED", 2);
        FAILED = processStatus3;
        ProcessStatus processStatus4 = new ProcessStatus("SUCCESS", 3);
        SUCCESS = processStatus4;
        ProcessStatus[] processStatusArr = {processStatus, processStatus2, processStatus3, processStatus4};
        $VALUES = processStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(processStatusArr);
    }

    public static ProcessStatus valueOf(String str) {
        return (ProcessStatus) Enum.valueOf(ProcessStatus.class, str);
    }

    public ProcessStatus(String str, int i) {
    }
}
