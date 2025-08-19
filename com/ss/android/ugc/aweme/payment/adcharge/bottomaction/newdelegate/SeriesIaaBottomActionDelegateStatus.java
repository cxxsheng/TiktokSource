package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class SeriesIaaBottomActionDelegateStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeriesIaaBottomActionDelegateStatus[] $VALUES;
    public static final SeriesIaaBottomActionDelegateStatus AUTO_UNLOCK_CURRENT;
    public static final SeriesIaaBottomActionDelegateStatus MANUAL_UNLOCK;
    public static final SeriesIaaBottomActionDelegateStatus NONE;
    public static final SeriesIaaBottomActionDelegateStatus PREVIEW_CURRENT;
    public static final SeriesIaaBottomActionDelegateStatus PREVIEW_CURRENT_HIGHLIGHT;
    public static final SeriesIaaBottomActionDelegateStatus WAIT_FOR_CURRENT_ADS;

    public static EnumEntries<SeriesIaaBottomActionDelegateStatus> getEntries() {
        return $ENTRIES;
    }

    public static SeriesIaaBottomActionDelegateStatus[] values() {
        return (SeriesIaaBottomActionDelegateStatus[]) $VALUES.clone();
    }

    static {
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus = new SeriesIaaBottomActionDelegateStatus("NONE", 0);
        NONE = seriesIaaBottomActionDelegateStatus;
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus2 = new SeriesIaaBottomActionDelegateStatus("PREVIEW_CURRENT", 1);
        PREVIEW_CURRENT = seriesIaaBottomActionDelegateStatus2;
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus3 = new SeriesIaaBottomActionDelegateStatus("PREVIEW_CURRENT_HIGHLIGHT", 2);
        PREVIEW_CURRENT_HIGHLIGHT = seriesIaaBottomActionDelegateStatus3;
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus4 = new SeriesIaaBottomActionDelegateStatus("AUTO_UNLOCK_CURRENT", 3);
        AUTO_UNLOCK_CURRENT = seriesIaaBottomActionDelegateStatus4;
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus5 = new SeriesIaaBottomActionDelegateStatus("WAIT_FOR_CURRENT_ADS", 4);
        WAIT_FOR_CURRENT_ADS = seriesIaaBottomActionDelegateStatus5;
        SeriesIaaBottomActionDelegateStatus seriesIaaBottomActionDelegateStatus6 = new SeriesIaaBottomActionDelegateStatus("MANUAL_UNLOCK", 5);
        MANUAL_UNLOCK = seriesIaaBottomActionDelegateStatus6;
        SeriesIaaBottomActionDelegateStatus[] seriesIaaBottomActionDelegateStatusArr = {seriesIaaBottomActionDelegateStatus, seriesIaaBottomActionDelegateStatus2, seriesIaaBottomActionDelegateStatus3, seriesIaaBottomActionDelegateStatus4, seriesIaaBottomActionDelegateStatus5, seriesIaaBottomActionDelegateStatus6};
        $VALUES = seriesIaaBottomActionDelegateStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seriesIaaBottomActionDelegateStatusArr);
    }

    public static SeriesIaaBottomActionDelegateStatus valueOf(String str) {
        return (SeriesIaaBottomActionDelegateStatus) Enum.valueOf(SeriesIaaBottomActionDelegateStatus.class, str);
    }

    public SeriesIaaBottomActionDelegateStatus(String str, int i) {
    }
}
