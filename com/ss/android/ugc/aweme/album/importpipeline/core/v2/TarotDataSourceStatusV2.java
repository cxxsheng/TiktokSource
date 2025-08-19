package com.ss.android.ugc.aweme.album.importpipeline.core.v2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TarotDataSourceStatusV2 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TarotDataSourceStatusV2[] $VALUES;
    public static final TarotDataSourceStatusV2 ASYNC_PROGRESS;
    public static final TarotDataSourceStatusV2 FAILURE;
    public static final TarotDataSourceStatusV2 SUCCESS;
    public static final TarotDataSourceStatusV2 SYNC_PROGRESS;

    public static EnumEntries<TarotDataSourceStatusV2> getEntries() {
        return $ENTRIES;
    }

    public static TarotDataSourceStatusV2[] values() {
        return (TarotDataSourceStatusV2[]) $VALUES.clone();
    }

    static {
        TarotDataSourceStatusV2 tarotDataSourceStatusV2 = new TarotDataSourceStatusV2("SYNC_PROGRESS", 0);
        SYNC_PROGRESS = tarotDataSourceStatusV2;
        TarotDataSourceStatusV2 tarotDataSourceStatusV22 = new TarotDataSourceStatusV2("ASYNC_PROGRESS", 1);
        ASYNC_PROGRESS = tarotDataSourceStatusV22;
        TarotDataSourceStatusV2 tarotDataSourceStatusV23 = new TarotDataSourceStatusV2("SUCCESS", 2);
        SUCCESS = tarotDataSourceStatusV23;
        TarotDataSourceStatusV2 tarotDataSourceStatusV24 = new TarotDataSourceStatusV2("FAILURE", 3);
        FAILURE = tarotDataSourceStatusV24;
        TarotDataSourceStatusV2[] tarotDataSourceStatusV2Arr = {tarotDataSourceStatusV2, tarotDataSourceStatusV22, tarotDataSourceStatusV23, tarotDataSourceStatusV24};
        $VALUES = tarotDataSourceStatusV2Arr;
        $ENTRIES = EnumEntriesKt.enumEntries(tarotDataSourceStatusV2Arr);
    }

    public static TarotDataSourceStatusV2 valueOf(String str) {
        return (TarotDataSourceStatusV2) Enum.valueOf(TarotDataSourceStatusV2.class, str);
    }

    public TarotDataSourceStatusV2(String str, int i) {
    }
}
