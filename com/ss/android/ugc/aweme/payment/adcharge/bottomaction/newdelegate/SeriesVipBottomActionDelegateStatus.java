package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class SeriesVipBottomActionDelegateStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeriesVipBottomActionDelegateStatus[] $VALUES;
    public static final SeriesVipBottomActionDelegateStatus NONE;
    public static final SeriesVipBottomActionDelegateStatus PREVIEW_CURRENT_HIGHLIGHT;
    public static final SeriesVipBottomActionDelegateStatus PREVIEW_CURRENT_NORMAL;

    public static EnumEntries<SeriesVipBottomActionDelegateStatus> getEntries() {
        return $ENTRIES;
    }

    public static SeriesVipBottomActionDelegateStatus[] values() {
        return (SeriesVipBottomActionDelegateStatus[]) $VALUES.clone();
    }

    static {
        SeriesVipBottomActionDelegateStatus seriesVipBottomActionDelegateStatus = new SeriesVipBottomActionDelegateStatus("NONE", 0);
        NONE = seriesVipBottomActionDelegateStatus;
        SeriesVipBottomActionDelegateStatus seriesVipBottomActionDelegateStatus2 = new SeriesVipBottomActionDelegateStatus("PREVIEW_CURRENT_NORMAL", 1);
        PREVIEW_CURRENT_NORMAL = seriesVipBottomActionDelegateStatus2;
        SeriesVipBottomActionDelegateStatus seriesVipBottomActionDelegateStatus3 = new SeriesVipBottomActionDelegateStatus("PREVIEW_CURRENT_HIGHLIGHT", 2);
        PREVIEW_CURRENT_HIGHLIGHT = seriesVipBottomActionDelegateStatus3;
        SeriesVipBottomActionDelegateStatus[] seriesVipBottomActionDelegateStatusArr = {seriesVipBottomActionDelegateStatus, seriesVipBottomActionDelegateStatus2, seriesVipBottomActionDelegateStatus3};
        $VALUES = seriesVipBottomActionDelegateStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seriesVipBottomActionDelegateStatusArr);
    }

    public static SeriesVipBottomActionDelegateStatus valueOf(String str) {
        return (SeriesVipBottomActionDelegateStatus) Enum.valueOf(SeriesVipBottomActionDelegateStatus.class, str);
    }

    public SeriesVipBottomActionDelegateStatus(String str, int i) {
    }
}
