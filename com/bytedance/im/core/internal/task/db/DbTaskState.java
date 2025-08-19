package com.bytedance.im.core.internal.task.db;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DbTaskState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DbTaskState[] $VALUES;
    public static final DbTaskState END;
    public static final DbTaskState NEW;
    public static final DbTaskState RUNNING;

    public static EnumEntries<DbTaskState> getEntries() {
        return $ENTRIES;
    }

    public static DbTaskState[] values() {
        return (DbTaskState[]) $VALUES.clone();
    }

    static {
        DbTaskState dbTaskState = new DbTaskState("NEW", 0);
        NEW = dbTaskState;
        DbTaskState dbTaskState2 = new DbTaskState("RUNNING", 1);
        RUNNING = dbTaskState2;
        DbTaskState dbTaskState3 = new DbTaskState("END", 2);
        END = dbTaskState3;
        DbTaskState[] dbTaskStateArr = {dbTaskState, dbTaskState2, dbTaskState3};
        $VALUES = dbTaskStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dbTaskStateArr);
    }

    public static DbTaskState valueOf(String str) {
        return (DbTaskState) Enum.valueOf(DbTaskState.class, str);
    }

    public DbTaskState(String str, int i) {
    }
}
