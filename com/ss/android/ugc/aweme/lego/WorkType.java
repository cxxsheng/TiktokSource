package com.ss.android.ugc.aweme.lego;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class WorkType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WorkType[] $VALUES;
    public static final WorkType MAIN = new WorkType("MAIN", 0);
    public static final WorkType BACKGROUND = new WorkType("BACKGROUND", 1);
    public static final WorkType SPARSE = new WorkType("SPARSE", 2);
    public static final WorkType BOOT_FINISH = new WorkType("BOOT_FINISH", 3);
    public static final WorkType IDLE = new WorkType("IDLE", 4);
    public static final WorkType APP_BACKGROUND = new WorkType("APP_BACKGROUND", 5);

    public static final /* synthetic */ WorkType[] $values() {
        return new WorkType[]{MAIN, BACKGROUND, SPARSE, BOOT_FINISH, IDLE, APP_BACKGROUND};
    }

    public static EnumEntries<WorkType> getEntries() {
        return $ENTRIES;
    }

    public static WorkType[] values() {
        return (WorkType[]) $VALUES.clone();
    }

    static {
        WorkType[] workTypeArr$values = $values();
        $VALUES = workTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(workTypeArr$values);
    }

    public static WorkType valueOf(String str) {
        return (WorkType) Enum.valueOf(WorkType.class, str);
    }

    public WorkType(String str, int i) {
    }
}
