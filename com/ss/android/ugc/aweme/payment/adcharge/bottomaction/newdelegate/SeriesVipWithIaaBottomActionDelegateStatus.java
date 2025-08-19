package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class SeriesVipWithIaaBottomActionDelegateStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeriesVipWithIaaBottomActionDelegateStatus[] $VALUES;
    public static final SeriesVipWithIaaBottomActionDelegateStatus AUTO_UNLOCK_CURRENT;
    public static final SeriesVipWithIaaBottomActionDelegateStatus MANUAL_UNLOCK_DOUBLE;
    public static final SeriesVipWithIaaBottomActionDelegateStatus MANUAL_UNLOCK_SINGLE;
    public static final SeriesVipWithIaaBottomActionDelegateStatus NONE;
    public static final SeriesVipWithIaaBottomActionDelegateStatus OPEN_BUY_SERIES_VIP_PANEL;
    public static final SeriesVipWithIaaBottomActionDelegateStatus PREVIEW_CURRENT_DOUBLE;
    public static final SeriesVipWithIaaBottomActionDelegateStatus PREVIEW_CURRENT_SINGLE_HIGHLIGHT;
    public static final SeriesVipWithIaaBottomActionDelegateStatus PREVIEW_CURRENT_SINGLE_NORMAL;
    public static final SeriesVipWithIaaBottomActionDelegateStatus WAIT_FOR_CURRENT_ADS;

    public static EnumEntries<SeriesVipWithIaaBottomActionDelegateStatus> getEntries() {
        return $ENTRIES;
    }

    public static SeriesVipWithIaaBottomActionDelegateStatus[] values() {
        return (SeriesVipWithIaaBottomActionDelegateStatus[]) $VALUES.clone();
    }

    static {
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus = new SeriesVipWithIaaBottomActionDelegateStatus("NONE", 0);
        NONE = seriesVipWithIaaBottomActionDelegateStatus;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus2 = new SeriesVipWithIaaBottomActionDelegateStatus("PREVIEW_CURRENT_SINGLE_NORMAL", 1);
        PREVIEW_CURRENT_SINGLE_NORMAL = seriesVipWithIaaBottomActionDelegateStatus2;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus3 = new SeriesVipWithIaaBottomActionDelegateStatus("PREVIEW_CURRENT_SINGLE_HIGHLIGHT", 2);
        PREVIEW_CURRENT_SINGLE_HIGHLIGHT = seriesVipWithIaaBottomActionDelegateStatus3;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus4 = new SeriesVipWithIaaBottomActionDelegateStatus("PREVIEW_CURRENT_DOUBLE", 3);
        PREVIEW_CURRENT_DOUBLE = seriesVipWithIaaBottomActionDelegateStatus4;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus5 = new SeriesVipWithIaaBottomActionDelegateStatus("OPEN_BUY_SERIES_VIP_PANEL", 4);
        OPEN_BUY_SERIES_VIP_PANEL = seriesVipWithIaaBottomActionDelegateStatus5;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus6 = new SeriesVipWithIaaBottomActionDelegateStatus("AUTO_UNLOCK_CURRENT", 5);
        AUTO_UNLOCK_CURRENT = seriesVipWithIaaBottomActionDelegateStatus6;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus7 = new SeriesVipWithIaaBottomActionDelegateStatus("WAIT_FOR_CURRENT_ADS", 6);
        WAIT_FOR_CURRENT_ADS = seriesVipWithIaaBottomActionDelegateStatus7;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus8 = new SeriesVipWithIaaBottomActionDelegateStatus("MANUAL_UNLOCK_SINGLE", 7);
        MANUAL_UNLOCK_SINGLE = seriesVipWithIaaBottomActionDelegateStatus8;
        SeriesVipWithIaaBottomActionDelegateStatus seriesVipWithIaaBottomActionDelegateStatus9 = new SeriesVipWithIaaBottomActionDelegateStatus("MANUAL_UNLOCK_DOUBLE", 8);
        MANUAL_UNLOCK_DOUBLE = seriesVipWithIaaBottomActionDelegateStatus9;
        SeriesVipWithIaaBottomActionDelegateStatus[] seriesVipWithIaaBottomActionDelegateStatusArr = {seriesVipWithIaaBottomActionDelegateStatus, seriesVipWithIaaBottomActionDelegateStatus2, seriesVipWithIaaBottomActionDelegateStatus3, seriesVipWithIaaBottomActionDelegateStatus4, seriesVipWithIaaBottomActionDelegateStatus5, seriesVipWithIaaBottomActionDelegateStatus6, seriesVipWithIaaBottomActionDelegateStatus7, seriesVipWithIaaBottomActionDelegateStatus8, seriesVipWithIaaBottomActionDelegateStatus9};
        $VALUES = seriesVipWithIaaBottomActionDelegateStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seriesVipWithIaaBottomActionDelegateStatusArr);
    }

    public static SeriesVipWithIaaBottomActionDelegateStatus valueOf(String str) {
        return (SeriesVipWithIaaBottomActionDelegateStatus) Enum.valueOf(SeriesVipWithIaaBottomActionDelegateStatus.class, str);
    }

    public SeriesVipWithIaaBottomActionDelegateStatus(String str, int i) {
    }
}
