package com.bytedance.scx.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ISCXQueueState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ISCXQueueState[] $VALUES;
    public static final ISCXQueueState DEFULT_ERROR = new ISCXQueueState("DEFULT_ERROR", 0);
    public static final ISCXQueueState ERROR = new ISCXQueueState("ERROR", 1);
    public static final ISCXQueueState INQUEUE = new ISCXQueueState("INQUEUE", 2);
    public static final ISCXQueueState DEQUEUE = new ISCXQueueState("DEQUEUE", 3);
    public static final ISCXQueueState RANKING = new ISCXQueueState("RANKING", 4);
    public static final ISCXQueueState READY = new ISCXQueueState("READY", 5);
    public static final ISCXQueueState EXPIRE = new ISCXQueueState("EXPIRE", 6);

    public static final /* synthetic */ ISCXQueueState[] $values() {
        return new ISCXQueueState[]{DEFULT_ERROR, ERROR, INQUEUE, DEQUEUE, RANKING, READY, EXPIRE};
    }

    public static EnumEntries<ISCXQueueState> getEntries() {
        return $ENTRIES;
    }

    public static ISCXQueueState[] values() {
        return (ISCXQueueState[]) $VALUES.clone();
    }

    static {
        ISCXQueueState[] iSCXQueueStateArr$values = $values();
        $VALUES = iSCXQueueStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(iSCXQueueStateArr$values);
    }

    public static ISCXQueueState valueOf(String str) {
        return (ISCXQueueState) Enum.valueOf(ISCXQueueState.class, str);
    }

    public ISCXQueueState(String str, int i) {
    }
}
