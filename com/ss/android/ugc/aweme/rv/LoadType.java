package com.ss.android.ugc.aweme.rv;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class LoadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadType[] $VALUES;
    public static final LoadType FIRST;
    public static final LoadType MORE;

    public static EnumEntries<LoadType> getEntries() {
        return $ENTRIES;
    }

    public static LoadType[] values() {
        return (LoadType[]) $VALUES.clone();
    }

    static {
        LoadType loadType = new LoadType("FIRST", 0);
        FIRST = loadType;
        LoadType loadType2 = new LoadType("MORE", 1);
        MORE = loadType2;
        LoadType[] loadTypeArr = {loadType, loadType2};
        $VALUES = loadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadTypeArr);
    }

    public static LoadType valueOf(String str) {
        return (LoadType) Enum.valueOf(LoadType.class, str);
    }

    public LoadType(String str, int i) {
    }
}
