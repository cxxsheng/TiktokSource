package com.bytedance.im.core.db.thread;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class DbAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DbAction[] $VALUES;
    public static final DbAction READ;
    public static final DbAction WRITE;

    public static EnumEntries<DbAction> getEntries() {
        return $ENTRIES;
    }

    public static DbAction[] values() {
        return (DbAction[]) $VALUES.clone();
    }

    static {
        DbAction dbAction = new DbAction("READ", 0);
        READ = dbAction;
        DbAction dbAction2 = new DbAction("WRITE", 1);
        WRITE = dbAction2;
        DbAction[] dbActionArr = {dbAction, dbAction2};
        $VALUES = dbActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dbActionArr);
    }

    public static DbAction valueOf(String str) {
        return (DbAction) Enum.valueOf(DbAction.class, str);
    }

    public DbAction(String str, int i) {
    }
}
