package com.ss.android.ugc.aweme.playlet.playfailed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LoadResultType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadResultType[] $VALUES;
    public static final LoadResultType LOAD_RESULT_INVALID;
    public static final LoadResultType LOAD_RESULT_NULL;
    public static final LoadResultType LOAD_RESULT_SUCESS;

    public static EnumEntries<LoadResultType> getEntries() {
        return $ENTRIES;
    }

    public static LoadResultType[] values() {
        return (LoadResultType[]) $VALUES.clone();
    }

    static {
        LoadResultType loadResultType = new LoadResultType("LOAD_RESULT_SUCESS", 0);
        LOAD_RESULT_SUCESS = loadResultType;
        LoadResultType loadResultType2 = new LoadResultType("LOAD_RESULT_INVALID", 1);
        LOAD_RESULT_INVALID = loadResultType2;
        LoadResultType loadResultType3 = new LoadResultType("LOAD_RESULT_NULL", 2);
        LOAD_RESULT_NULL = loadResultType3;
        LoadResultType[] loadResultTypeArr = {loadResultType, loadResultType2, loadResultType3};
        $VALUES = loadResultTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadResultTypeArr);
    }

    public static LoadResultType valueOf(String str) {
        return (LoadResultType) Enum.valueOf(LoadResultType.class, str);
    }

    public LoadResultType(String str, int i) {
    }
}
