package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class SeriesIaaWithStandByBottomActionDelegateStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeriesIaaWithStandByBottomActionDelegateStatus[] $VALUES;
    public static final SeriesIaaWithStandByBottomActionDelegateStatus AUTO_UNLOCK_CURRENT;
    public static final SeriesIaaWithStandByBottomActionDelegateStatus MANUAL_UNLOCK_WITH_STANDBY;
    public static final SeriesIaaWithStandByBottomActionDelegateStatus NONE;
    public static final SeriesIaaWithStandByBottomActionDelegateStatus PREVIEW_CURRENT;
    public static final SeriesIaaWithStandByBottomActionDelegateStatus PREVIEW_CURRENT_HIGHLIGHT;
    public static final SeriesIaaWithStandByBottomActionDelegateStatus WAIT_FOR_CURRENT_ADS;

    public static EnumEntries<SeriesIaaWithStandByBottomActionDelegateStatus> getEntries() {
        return $ENTRIES;
    }

    public static SeriesIaaWithStandByBottomActionDelegateStatus[] values() {
        return (SeriesIaaWithStandByBottomActionDelegateStatus[]) $VALUES.clone();
    }

    static {
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus = new SeriesIaaWithStandByBottomActionDelegateStatus("NONE", 0);
        NONE = seriesIaaWithStandByBottomActionDelegateStatus;
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus2 = new SeriesIaaWithStandByBottomActionDelegateStatus("PREVIEW_CURRENT", 1);
        PREVIEW_CURRENT = seriesIaaWithStandByBottomActionDelegateStatus2;
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus3 = new SeriesIaaWithStandByBottomActionDelegateStatus("PREVIEW_CURRENT_HIGHLIGHT", 2);
        PREVIEW_CURRENT_HIGHLIGHT = seriesIaaWithStandByBottomActionDelegateStatus3;
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus4 = new SeriesIaaWithStandByBottomActionDelegateStatus("AUTO_UNLOCK_CURRENT", 3);
        AUTO_UNLOCK_CURRENT = seriesIaaWithStandByBottomActionDelegateStatus4;
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus5 = new SeriesIaaWithStandByBottomActionDelegateStatus("WAIT_FOR_CURRENT_ADS", 4);
        WAIT_FOR_CURRENT_ADS = seriesIaaWithStandByBottomActionDelegateStatus5;
        SeriesIaaWithStandByBottomActionDelegateStatus seriesIaaWithStandByBottomActionDelegateStatus6 = new SeriesIaaWithStandByBottomActionDelegateStatus("MANUAL_UNLOCK_WITH_STANDBY", 5);
        MANUAL_UNLOCK_WITH_STANDBY = seriesIaaWithStandByBottomActionDelegateStatus6;
        SeriesIaaWithStandByBottomActionDelegateStatus[] seriesIaaWithStandByBottomActionDelegateStatusArr = {seriesIaaWithStandByBottomActionDelegateStatus, seriesIaaWithStandByBottomActionDelegateStatus2, seriesIaaWithStandByBottomActionDelegateStatus3, seriesIaaWithStandByBottomActionDelegateStatus4, seriesIaaWithStandByBottomActionDelegateStatus5, seriesIaaWithStandByBottomActionDelegateStatus6};
        $VALUES = seriesIaaWithStandByBottomActionDelegateStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seriesIaaWithStandByBottomActionDelegateStatusArr);
    }

    public static SeriesIaaWithStandByBottomActionDelegateStatus valueOf(String str) {
        return (SeriesIaaWithStandByBottomActionDelegateStatus) Enum.valueOf(SeriesIaaWithStandByBottomActionDelegateStatus.class, str);
    }

    public SeriesIaaWithStandByBottomActionDelegateStatus(String str, int i) {
    }
}
