package com.ss.android.ugc.aweme.album.preview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class DisplayStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DisplayStatus[] $VALUES;
    public static final DisplayStatus DISABLE_4K;
    public static final DisplayStatus DISABLE_8K;
    public static final DisplayStatus FILE_DELETED;
    public static final DisplayStatus NONE;
    public static final DisplayStatus NORMAL_VIDEO_PLAY;

    public static EnumEntries<DisplayStatus> getEntries() {
        return $ENTRIES;
    }

    public static DisplayStatus[] values() {
        return (DisplayStatus[]) $VALUES.clone();
    }

    static {
        DisplayStatus displayStatus = new DisplayStatus("NONE", 0);
        NONE = displayStatus;
        DisplayStatus displayStatus2 = new DisplayStatus("FILE_DELETED", 1);
        FILE_DELETED = displayStatus2;
        DisplayStatus displayStatus3 = new DisplayStatus("DISABLE_4K", 2);
        DISABLE_4K = displayStatus3;
        DisplayStatus displayStatus4 = new DisplayStatus("NORMAL_VIDEO_PLAY", 3);
        NORMAL_VIDEO_PLAY = displayStatus4;
        DisplayStatus displayStatus5 = new DisplayStatus("DISABLE_8K", 4);
        DISABLE_8K = displayStatus5;
        DisplayStatus[] displayStatusArr = {displayStatus, displayStatus2, displayStatus3, displayStatus4, displayStatus5};
        $VALUES = displayStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(displayStatusArr);
    }

    public static DisplayStatus valueOf(String str) {
        return (DisplayStatus) Enum.valueOf(DisplayStatus.class, str);
    }

    public DisplayStatus(String str, int i) {
    }
}
