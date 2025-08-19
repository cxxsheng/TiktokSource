package com.ss.android.ugc.aweme.sticker.slideslip.rv;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class SlipLoadNextStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SlipLoadNextStatus[] $VALUES;
    public static final SlipLoadNextStatus ERROR;
    public static final SlipLoadNextStatus LOADING;
    public static final SlipLoadNextStatus NONE;

    public static EnumEntries<SlipLoadNextStatus> getEntries() {
        return $ENTRIES;
    }

    public static SlipLoadNextStatus[] values() {
        return (SlipLoadNextStatus[]) $VALUES.clone();
    }

    static {
        SlipLoadNextStatus slipLoadNextStatus = new SlipLoadNextStatus("LOADING", 0);
        LOADING = slipLoadNextStatus;
        SlipLoadNextStatus slipLoadNextStatus2 = new SlipLoadNextStatus("ERROR", 1);
        ERROR = slipLoadNextStatus2;
        SlipLoadNextStatus slipLoadNextStatus3 = new SlipLoadNextStatus("NONE", 2);
        NONE = slipLoadNextStatus3;
        SlipLoadNextStatus[] slipLoadNextStatusArr = {slipLoadNextStatus, slipLoadNextStatus2, slipLoadNextStatus3};
        $VALUES = slipLoadNextStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(slipLoadNextStatusArr);
    }

    public static SlipLoadNextStatus valueOf(String str) {
        return (SlipLoadNextStatus) Enum.valueOf(SlipLoadNextStatus.class, str);
    }

    public SlipLoadNextStatus(String str, int i) {
    }
}
