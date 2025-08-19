package com.bytedance.ies.ezdatanode.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class DataNodeMutationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataNodeMutationType[] $VALUES;
    public static final DataNodeMutationType APPEND;
    public static final DataNodeMutationType CACHE;
    public static final DataNodeMutationType INNER_APPEND;
    public static final DataNodeMutationType INNER_CACHE;
    public static final DataNodeMutationType INNER_INSERT;
    public static final DataNodeMutationType INNER_REMOVE;
    public static final DataNodeMutationType INNER_REPLACE;
    public static final DataNodeMutationType INNER_REQUEST;
    public static final DataNodeMutationType INNER_RESET;
    public static final DataNodeMutationType INSERT;
    public static final DataNodeMutationType REMOVE;
    public static final DataNodeMutationType REPLACE;
    public static final DataNodeMutationType REQUEST;
    public static final DataNodeMutationType RESET;

    public static EnumEntries<DataNodeMutationType> getEntries() {
        return $ENTRIES;
    }

    public static DataNodeMutationType[] values() {
        return (DataNodeMutationType[]) $VALUES.clone();
    }

    static {
        DataNodeMutationType dataNodeMutationType = new DataNodeMutationType("INSERT", 0);
        INSERT = dataNodeMutationType;
        DataNodeMutationType dataNodeMutationType2 = new DataNodeMutationType("APPEND", 1);
        APPEND = dataNodeMutationType2;
        DataNodeMutationType dataNodeMutationType3 = new DataNodeMutationType("REMOVE", 2);
        REMOVE = dataNodeMutationType3;
        DataNodeMutationType dataNodeMutationType4 = new DataNodeMutationType("REPLACE", 3);
        REPLACE = dataNodeMutationType4;
        DataNodeMutationType dataNodeMutationType5 = new DataNodeMutationType("RESET", 4);
        RESET = dataNodeMutationType5;
        DataNodeMutationType dataNodeMutationType6 = new DataNodeMutationType("REQUEST", 5);
        REQUEST = dataNodeMutationType6;
        DataNodeMutationType dataNodeMutationType7 = new DataNodeMutationType("CACHE", 6);
        CACHE = dataNodeMutationType7;
        DataNodeMutationType dataNodeMutationType8 = new DataNodeMutationType("INNER_INSERT", 7);
        INNER_INSERT = dataNodeMutationType8;
        DataNodeMutationType dataNodeMutationType9 = new DataNodeMutationType("INNER_APPEND", 8);
        INNER_APPEND = dataNodeMutationType9;
        DataNodeMutationType dataNodeMutationType10 = new DataNodeMutationType("INNER_REMOVE", 9);
        INNER_REMOVE = dataNodeMutationType10;
        DataNodeMutationType dataNodeMutationType11 = new DataNodeMutationType("INNER_REPLACE", 10);
        INNER_REPLACE = dataNodeMutationType11;
        DataNodeMutationType dataNodeMutationType12 = new DataNodeMutationType("INNER_RESET", 11);
        INNER_RESET = dataNodeMutationType12;
        DataNodeMutationType dataNodeMutationType13 = new DataNodeMutationType("INNER_REQUEST", 12);
        INNER_REQUEST = dataNodeMutationType13;
        DataNodeMutationType dataNodeMutationType14 = new DataNodeMutationType("INNER_CACHE", 13);
        INNER_CACHE = dataNodeMutationType14;
        DataNodeMutationType[] dataNodeMutationTypeArr = {dataNodeMutationType, dataNodeMutationType2, dataNodeMutationType3, dataNodeMutationType4, dataNodeMutationType5, dataNodeMutationType6, dataNodeMutationType7, dataNodeMutationType8, dataNodeMutationType9, dataNodeMutationType10, dataNodeMutationType11, dataNodeMutationType12, dataNodeMutationType13, dataNodeMutationType14};
        $VALUES = dataNodeMutationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataNodeMutationTypeArr);
    }

    public static DataNodeMutationType valueOf(String str) {
        return (DataNodeMutationType) Enum.valueOf(DataNodeMutationType.class, str);
    }

    public DataNodeMutationType(String str, int i) {
    }
}
