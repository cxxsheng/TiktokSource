package com.ss.android.ugc.aweme.feed.quick.uimodule;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DisplayStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DisplayStatus[] $VALUES;
    public static final DisplayStatus GUEST_STATE;
    public static final DisplayStatus MASTER_AND_GUEST_STATE;
    public static final DisplayStatus MASTER_STATE;
    public static final DisplayStatus NOT_INIT;

    public static EnumEntries<DisplayStatus> getEntries() {
        return $ENTRIES;
    }

    public static DisplayStatus[] values() {
        return (DisplayStatus[]) $VALUES.clone();
    }

    static {
        DisplayStatus displayStatus = new DisplayStatus("NOT_INIT", 0);
        NOT_INIT = displayStatus;
        DisplayStatus displayStatus2 = new DisplayStatus("MASTER_STATE", 1);
        MASTER_STATE = displayStatus2;
        DisplayStatus displayStatus3 = new DisplayStatus("GUEST_STATE", 2);
        GUEST_STATE = displayStatus3;
        DisplayStatus displayStatus4 = new DisplayStatus("MASTER_AND_GUEST_STATE", 3);
        MASTER_AND_GUEST_STATE = displayStatus4;
        DisplayStatus[] displayStatusArr = {displayStatus, displayStatus2, displayStatus3, displayStatus4};
        $VALUES = displayStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(displayStatusArr);
    }

    public static DisplayStatus valueOf(String str) {
        return (DisplayStatus) Enum.valueOf(DisplayStatus.class, str);
    }

    public DisplayStatus(String str, int i) {
    }
}
