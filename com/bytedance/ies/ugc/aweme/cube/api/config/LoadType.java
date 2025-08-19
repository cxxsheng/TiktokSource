package com.bytedance.ies.ugc.aweme.cube.api.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class LoadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadType[] $VALUES;
    public static final LoadType NEW_PRELOAD_WITHOUT_DATA;
    public static final LoadType NEW_PRELOAD_WITH_DATA;
    public static final LoadType OLD_PRELOAD;
    public static final LoadType OLD_PRELOAD_WITH_DATA;

    public static EnumEntries<LoadType> getEntries() {
        return $ENTRIES;
    }

    public static LoadType[] values() {
        return (LoadType[]) $VALUES.clone();
    }

    static {
        LoadType loadType = new LoadType("OLD_PRELOAD", 0);
        OLD_PRELOAD = loadType;
        LoadType loadType2 = new LoadType("NEW_PRELOAD_WITHOUT_DATA", 1);
        NEW_PRELOAD_WITHOUT_DATA = loadType2;
        LoadType loadType3 = new LoadType("NEW_PRELOAD_WITH_DATA", 2);
        NEW_PRELOAD_WITH_DATA = loadType3;
        LoadType loadType4 = new LoadType("OLD_PRELOAD_WITH_DATA", 3);
        OLD_PRELOAD_WITH_DATA = loadType4;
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
