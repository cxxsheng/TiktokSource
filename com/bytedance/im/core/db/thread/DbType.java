package com.bytedance.im.core.db.thread;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class DbType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DbType[] $VALUES;
    public static final DbType CONV;
    public static final DbType Customer_Box;
    public static final DbType MSG;
    public static final DbType SINGLE;
    public static final DbType SPLIT_FTS;
    public static final DbType SPLIT_INFO;
    public static final DbType SPLIT_KV;
    public static final DbType SPLIT_MSG_1;
    public static final DbType SPLIT_MSG_2;
    public static final DbType SPLIT_MSG_3;
    public static final DbType SPLIT_MSG_4;

    public static EnumEntries<DbType> getEntries() {
        return $ENTRIES;
    }

    public static DbType[] values() {
        return (DbType[]) $VALUES.clone();
    }

    static {
        DbType dbType = new DbType("SINGLE", 0);
        SINGLE = dbType;
        DbType dbType2 = new DbType("SPLIT_MSG_1", 1);
        SPLIT_MSG_1 = dbType2;
        DbType dbType3 = new DbType("SPLIT_MSG_2", 2);
        SPLIT_MSG_2 = dbType3;
        DbType dbType4 = new DbType("SPLIT_MSG_3", 3);
        SPLIT_MSG_3 = dbType4;
        DbType dbType5 = new DbType("SPLIT_MSG_4", 4);
        SPLIT_MSG_4 = dbType5;
        DbType dbType6 = new DbType("CONV", 5);
        CONV = dbType6;
        DbType dbType7 = new DbType("MSG", 6);
        MSG = dbType7;
        DbType dbType8 = new DbType("SPLIT_INFO", 7);
        SPLIT_INFO = dbType8;
        DbType dbType9 = new DbType("SPLIT_FTS", 8);
        SPLIT_FTS = dbType9;
        DbType dbType10 = new DbType("Customer_Box", 9);
        Customer_Box = dbType10;
        DbType dbType11 = new DbType("SPLIT_KV", 10);
        SPLIT_KV = dbType11;
        DbType[] dbTypeArr = {dbType, dbType2, dbType3, dbType4, dbType5, dbType6, dbType7, dbType8, dbType9, dbType10, dbType11};
        $VALUES = dbTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dbTypeArr);
    }

    public static DbType valueOf(String str) {
        return (DbType) Enum.valueOf(DbType.class, str);
    }

    public DbType(String str, int i) {
    }
}
