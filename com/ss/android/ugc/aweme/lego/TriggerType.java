package com.ss.android.ugc.aweme.lego;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class TriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerType[] $VALUES;
    public static final TriggerType TASK_MAIN = new TriggerType("TASK_MAIN", 0);
    public static final TriggerType TASK_BACKGROUND = new TriggerType("TASK_BACKGROUND", 1);
    public static final TriggerType TASK_SPARSE = new TriggerType("TASK_SPARSE", 2);
    public static final TriggerType TASK_BOOT_FINISH = new TriggerType("TASK_BOOT_FINISH", 3);
    public static final TriggerType TASK_APP_BACKGROUND = new TriggerType("TASK_APP_BACKGROUND", 4);
    public static final TriggerType TASK_IDLE = new TriggerType("TASK_IDLE", 5);
    public static final TriggerType REQUEST_P0 = new TriggerType("REQUEST_P0", 6);
    public static final TriggerType REQUEST_NORMAL = new TriggerType("REQUEST_NORMAL", 7);
    public static final TriggerType REQUEST_SPARSE = new TriggerType("REQUEST_SPARSE", 8);
    public static final TriggerType REQUEST_IDLE = new TriggerType("REQUEST_IDLE", 9);
    public static final TriggerType INFLATE = new TriggerType("INFLATE", 10);
    public static final TriggerType SERVICE_MAIN = new TriggerType("SERVICE_MAIN", 11);
    public static final TriggerType SERVICE_BACKGROUND = new TriggerType("SERVICE_BACKGROUND", 12);
    public static final TriggerType SERVICE_SPARSE = new TriggerType("SERVICE_SPARSE", 13);
    public static final TriggerType SERVICE_BOOT_FINISH = new TriggerType("SERVICE_BOOT_FINISH", 14);
    public static final TriggerType SERVICE_APP_BACKGROUND = new TriggerType("SERVICE_APP_BACKGROUND", 15);
    public static final TriggerType SERVICE_IDLE = new TriggerType("SERVICE_IDLE", 16);

    public static final /* synthetic */ TriggerType[] $values() {
        return new TriggerType[]{TASK_MAIN, TASK_BACKGROUND, TASK_SPARSE, TASK_BOOT_FINISH, TASK_APP_BACKGROUND, TASK_IDLE, REQUEST_P0, REQUEST_NORMAL, REQUEST_SPARSE, REQUEST_IDLE, INFLATE, SERVICE_MAIN, SERVICE_BACKGROUND, SERVICE_SPARSE, SERVICE_BOOT_FINISH, SERVICE_APP_BACKGROUND, SERVICE_IDLE};
    }

    public static EnumEntries<TriggerType> getEntries() {
        return $ENTRIES;
    }

    public static TriggerType[] values() {
        return (TriggerType[]) $VALUES.clone();
    }

    static {
        TriggerType[] triggerTypeArr$values = $values();
        $VALUES = triggerTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerTypeArr$values);
    }

    public static TriggerType valueOf(String str) {
        return (TriggerType) Enum.valueOf(TriggerType.class, str);
    }

    public TriggerType(String str, int i) {
    }
}
