package com.ss.android.ugc.aweme.payment.experiment;

import X.C1694800u5z;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class WorkType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WorkType[] $VALUES;
    public static final WorkType ASYNC_BIND;
    public static final C1694800u5z Companion;
    public static final WorkType DELAY;
    public static final WorkType IDLE;
    public final String value;

    public static EnumEntries<WorkType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static WorkType[] values() {
        return (WorkType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0u5z] */
    static {
        WorkType workType = new WorkType("ASYNC_BIND", 0, "async_bind");
        ASYNC_BIND = workType;
        WorkType workType2 = new WorkType("IDLE", 1, "idle");
        IDLE = workType2;
        WorkType workType3 = new WorkType("DELAY", 2, "delay");
        DELAY = workType3;
        WorkType[] workTypeArr = {workType, workType2, workType3};
        $VALUES = workTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(workTypeArr);
        Companion = new Object() { // from class: X.0u5z
        };
    }

    public static WorkType valueOf(String str) {
        return (WorkType) Enum.valueOf(WorkType.class, str);
    }

    public WorkType(String str, int i, String str2) {
        this.value = str2;
    }
}
