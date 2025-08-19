package com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.thread;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class ExecutorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExecutorType[] $VALUES;
    public static final ExecutorType COMPUTE;
    public static final ExecutorType COMPUTE_HIGH_LEVEL;
    public static final ExecutorType DEFAULT;
    public static final ExecutorType IO;
    public final String value;

    public static EnumEntries<ExecutorType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ExecutorType[] values() {
        return (ExecutorType[]) $VALUES.clone();
    }

    static {
        ExecutorType executorType = new ExecutorType("DEFAULT", 0, "groupon_default");
        DEFAULT = executorType;
        ExecutorType executorType2 = new ExecutorType("COMPUTE_HIGH_LEVEL", 1, "groupon_high_level");
        COMPUTE_HIGH_LEVEL = executorType2;
        ExecutorType executorType3 = new ExecutorType("COMPUTE", 2, "groupon_compute");
        COMPUTE = executorType3;
        ExecutorType executorType4 = new ExecutorType("IO", 3, "groupon__io");
        IO = executorType4;
        ExecutorType[] executorTypeArr = {executorType, executorType2, executorType3, executorType4};
        $VALUES = executorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(executorTypeArr);
    }

    public static ExecutorType valueOf(String str) {
        return (ExecutorType) Enum.valueOf(ExecutorType.class, str);
    }

    public ExecutorType(String str, int i, String str2) {
        this.value = str2;
    }
}
