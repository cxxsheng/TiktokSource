package com.bytedance.im.core.db.thread;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class DbExePriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DbExePriority[] $VALUES;
    public static final DbExePriority HIGH;
    public static final DbExePriority LOW;
    public static final DbExePriority NORMAL;
    public final int index;

    public static EnumEntries<DbExePriority> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    public static DbExePriority[] values() {
        return (DbExePriority[]) $VALUES.clone();
    }

    static {
        DbExePriority dbExePriority = new DbExePriority("HIGH", 0, 0);
        HIGH = dbExePriority;
        DbExePriority dbExePriority2 = new DbExePriority("NORMAL", 1, 1);
        NORMAL = dbExePriority2;
        DbExePriority dbExePriority3 = new DbExePriority("LOW", 2, 2);
        LOW = dbExePriority3;
        DbExePriority[] dbExePriorityArr = {dbExePriority, dbExePriority2, dbExePriority3};
        $VALUES = dbExePriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dbExePriorityArr);
    }

    public static DbExePriority valueOf(String str) {
        return (DbExePriority) Enum.valueOf(DbExePriority.class, str);
    }

    public DbExePriority(String str, int i, int i2) {
        this.index = i2;
    }
}
