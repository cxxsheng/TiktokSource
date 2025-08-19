package com.ss.android.ugc.aweme.sticker.slideslip.rv;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class SlipFetchStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SlipFetchStatus[] $VALUES;
    public static final SlipFetchStatus FETCH;
    public static final SlipFetchStatus NONE;
    public static final SlipFetchStatus SCROLL;

    public static EnumEntries<SlipFetchStatus> getEntries() {
        return $ENTRIES;
    }

    public static SlipFetchStatus[] values() {
        return (SlipFetchStatus[]) $VALUES.clone();
    }

    static {
        SlipFetchStatus slipFetchStatus = new SlipFetchStatus("FETCH", 0);
        FETCH = slipFetchStatus;
        SlipFetchStatus slipFetchStatus2 = new SlipFetchStatus("SCROLL", 1);
        SCROLL = slipFetchStatus2;
        SlipFetchStatus slipFetchStatus3 = new SlipFetchStatus("NONE", 2);
        NONE = slipFetchStatus3;
        SlipFetchStatus[] slipFetchStatusArr = {slipFetchStatus, slipFetchStatus2, slipFetchStatus3};
        $VALUES = slipFetchStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(slipFetchStatusArr);
    }

    public static SlipFetchStatus valueOf(String str) {
        return (SlipFetchStatus) Enum.valueOf(SlipFetchStatus.class, str);
    }

    public SlipFetchStatus(String str, int i) {
    }
}
