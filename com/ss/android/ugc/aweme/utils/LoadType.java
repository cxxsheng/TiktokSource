package com.ss.android.ugc.aweme.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class LoadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadType[] $VALUES;
    public static final LoadType ERR;
    public static final LoadType LOAD_MORE;
    public static final LoadType NORMAL_REQUEST;
    public static final LoadType REFRESH;

    public static EnumEntries<LoadType> getEntries() {
        return $ENTRIES;
    }

    public static LoadType[] values() {
        return (LoadType[]) $VALUES.clone();
    }

    static {
        LoadType loadType = new LoadType("REFRESH", 0);
        REFRESH = loadType;
        LoadType loadType2 = new LoadType("LOAD_MORE", 1);
        LOAD_MORE = loadType2;
        LoadType loadType3 = new LoadType("NORMAL_REQUEST", 2);
        NORMAL_REQUEST = loadType3;
        LoadType loadType4 = new LoadType("ERR", 3);
        ERR = loadType4;
        LoadType[] loadTypeArr = {loadType, loadType2, loadType3, loadType4};
        $VALUES = loadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadTypeArr);
    }

    public static LoadType valueOf(String str) {
        return (LoadType) Enum.valueOf(LoadType.class, str);
    }

    public LoadType(String str, int i) {
    }
}
