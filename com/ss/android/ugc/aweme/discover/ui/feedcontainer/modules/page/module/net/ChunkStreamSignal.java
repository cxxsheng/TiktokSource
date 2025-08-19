package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class ChunkStreamSignal {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChunkStreamSignal[] $VALUES;
    public static final ChunkStreamSignal ERROR;
    public static final ChunkStreamSignal FINISH;
    public static final ChunkStreamSignal FORECAST_HIT;
    public static final ChunkStreamSignal FORECAST_MISS;
    public static final ChunkStreamSignal ON_BUSINESS_DATA_RECEIVED;
    public static final ChunkStreamSignal ON_FORECAST_DATA_RECEIVED;
    public static final ChunkStreamSignal ON_GLOBAL_DATA_RECEIVED;
    public static final ChunkStreamSignal ON_PATCH_DATA_RECEIVED;
    public static final ChunkStreamSignal ON_REAL_DATA_RECEIVED_AFTER_HIT;
    public static final ChunkStreamSignal ON_REAL_DATA_RECEIVED_AFTER_MISS;
    public static final ChunkStreamSignal ON_SEQUENTIAL_REAL_DATA_RECEIVED;
    public static final ChunkStreamSignal RAW;

    public static EnumEntries<ChunkStreamSignal> getEntries() {
        return $ENTRIES;
    }

    public static ChunkStreamSignal[] values() {
        return (ChunkStreamSignal[]) $VALUES.clone();
    }

    static {
        ChunkStreamSignal chunkStreamSignal = new ChunkStreamSignal("ON_FORECAST_DATA_RECEIVED", 0);
        ON_FORECAST_DATA_RECEIVED = chunkStreamSignal;
        ChunkStreamSignal chunkStreamSignal2 = new ChunkStreamSignal("FORECAST_HIT", 1);
        FORECAST_HIT = chunkStreamSignal2;
        ChunkStreamSignal chunkStreamSignal3 = new ChunkStreamSignal("FORECAST_MISS", 2);
        FORECAST_MISS = chunkStreamSignal3;
        ChunkStreamSignal chunkStreamSignal4 = new ChunkStreamSignal("ON_PATCH_DATA_RECEIVED", 3);
        ON_PATCH_DATA_RECEIVED = chunkStreamSignal4;
        ChunkStreamSignal chunkStreamSignal5 = new ChunkStreamSignal("ON_REAL_DATA_RECEIVED_AFTER_HIT", 4);
        ON_REAL_DATA_RECEIVED_AFTER_HIT = chunkStreamSignal5;
        ChunkStreamSignal chunkStreamSignal6 = new ChunkStreamSignal("ON_REAL_DATA_RECEIVED_AFTER_MISS", 5);
        ON_REAL_DATA_RECEIVED_AFTER_MISS = chunkStreamSignal6;
        ChunkStreamSignal chunkStreamSignal7 = new ChunkStreamSignal("ON_SEQUENTIAL_REAL_DATA_RECEIVED", 6);
        ON_SEQUENTIAL_REAL_DATA_RECEIVED = chunkStreamSignal7;
        ChunkStreamSignal chunkStreamSignal8 = new ChunkStreamSignal("ON_BUSINESS_DATA_RECEIVED", 7);
        ON_BUSINESS_DATA_RECEIVED = chunkStreamSignal8;
        ChunkStreamSignal chunkStreamSignal9 = new ChunkStreamSignal("ON_GLOBAL_DATA_RECEIVED", 8);
        ON_GLOBAL_DATA_RECEIVED = chunkStreamSignal9;
        ChunkStreamSignal chunkStreamSignal10 = new ChunkStreamSignal("ERROR", 9);
        ERROR = chunkStreamSignal10;
        ChunkStreamSignal chunkStreamSignal11 = new ChunkStreamSignal("FINISH", 10);
        FINISH = chunkStreamSignal11;
        ChunkStreamSignal chunkStreamSignal12 = new ChunkStreamSignal("RAW", 11);
        RAW = chunkStreamSignal12;
        ChunkStreamSignal[] chunkStreamSignalArr = {chunkStreamSignal, chunkStreamSignal2, chunkStreamSignal3, chunkStreamSignal4, chunkStreamSignal5, chunkStreamSignal6, chunkStreamSignal7, chunkStreamSignal8, chunkStreamSignal9, chunkStreamSignal10, chunkStreamSignal11, chunkStreamSignal12};
        $VALUES = chunkStreamSignalArr;
        $ENTRIES = EnumEntriesKt.enumEntries(chunkStreamSignalArr);
    }

    public static ChunkStreamSignal valueOf(String str) {
        return (ChunkStreamSignal) Enum.valueOf(ChunkStreamSignal.class, str);
    }

    public ChunkStreamSignal(String str, int i) {
    }
}
