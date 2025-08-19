package com.ss.android.ugc.aweme.payment.perf.lynx;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LoadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadType[] $VALUES;
    public static final LoadType LOAD;
    public static final LoadType REUSE;

    public static EnumEntries<LoadType> getEntries() {
        return $ENTRIES;
    }

    public static LoadType[] values() {
        return (LoadType[]) $VALUES.clone();
    }

    static {
        LoadType loadType = new LoadType("LOAD", 0);
        LOAD = loadType;
        LoadType loadType2 = new LoadType("REUSE", 1);
        REUSE = loadType2;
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
