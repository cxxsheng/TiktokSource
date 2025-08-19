package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SeriesPlayAheadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeriesPlayAheadStatus[] $VALUES;
    public static final SeriesPlayAheadStatus NONE;
    public static final SeriesPlayAheadStatus PREVIEW_HIGHLIGHT;
    public static final SeriesPlayAheadStatus PREVIEW_NORMAL;

    public static EnumEntries<SeriesPlayAheadStatus> getEntries() {
        return $ENTRIES;
    }

    public static SeriesPlayAheadStatus[] values() {
        return (SeriesPlayAheadStatus[]) $VALUES.clone();
    }

    static {
        SeriesPlayAheadStatus seriesPlayAheadStatus = new SeriesPlayAheadStatus("NONE", 0);
        NONE = seriesPlayAheadStatus;
        SeriesPlayAheadStatus seriesPlayAheadStatus2 = new SeriesPlayAheadStatus("PREVIEW_NORMAL", 1);
        PREVIEW_NORMAL = seriesPlayAheadStatus2;
        SeriesPlayAheadStatus seriesPlayAheadStatus3 = new SeriesPlayAheadStatus("PREVIEW_HIGHLIGHT", 2);
        PREVIEW_HIGHLIGHT = seriesPlayAheadStatus3;
        SeriesPlayAheadStatus[] seriesPlayAheadStatusArr = {seriesPlayAheadStatus, seriesPlayAheadStatus2, seriesPlayAheadStatus3};
        $VALUES = seriesPlayAheadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seriesPlayAheadStatusArr);
    }

    public static SeriesPlayAheadStatus valueOf(String str) {
        return (SeriesPlayAheadStatus) Enum.valueOf(SeriesPlayAheadStatus.class, str);
    }

    public SeriesPlayAheadStatus(String str, int i) {
    }
}
