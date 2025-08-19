package com.ss.android.ugc.aweme.album.importpipeline.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TarotDataSourceStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TarotDataSourceStatus[] $VALUES;
    public static final TarotDataSourceStatus FAILURE;
    public static final TarotDataSourceStatus IN_PROGRESS;
    public static final TarotDataSourceStatus SUCCESS;

    public static EnumEntries<TarotDataSourceStatus> getEntries() {
        return $ENTRIES;
    }

    public static TarotDataSourceStatus[] values() {
        return (TarotDataSourceStatus[]) $VALUES.clone();
    }

    static {
        TarotDataSourceStatus tarotDataSourceStatus = new TarotDataSourceStatus("IN_PROGRESS", 0);
        IN_PROGRESS = tarotDataSourceStatus;
        TarotDataSourceStatus tarotDataSourceStatus2 = new TarotDataSourceStatus("SUCCESS", 1);
        SUCCESS = tarotDataSourceStatus2;
        TarotDataSourceStatus tarotDataSourceStatus3 = new TarotDataSourceStatus("FAILURE", 2);
        FAILURE = tarotDataSourceStatus3;
        TarotDataSourceStatus[] tarotDataSourceStatusArr = {tarotDataSourceStatus, tarotDataSourceStatus2, tarotDataSourceStatus3};
        $VALUES = tarotDataSourceStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tarotDataSourceStatusArr);
    }

    public static TarotDataSourceStatus valueOf(String str) {
        return (TarotDataSourceStatus) Enum.valueOf(TarotDataSourceStatus.class, str);
    }

    public TarotDataSourceStatus(String str, int i) {
    }
}
