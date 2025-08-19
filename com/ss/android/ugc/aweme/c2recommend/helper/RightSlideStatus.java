package com.ss.android.ugc.aweme.c2recommend.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class RightSlideStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RightSlideStatus[] $VALUES;
    public static final RightSlideStatus DEFAULT;
    public static final RightSlideStatus REAL_RIGHT_SLIDE;

    public static EnumEntries<RightSlideStatus> getEntries() {
        return $ENTRIES;
    }

    public static RightSlideStatus[] values() {
        return (RightSlideStatus[]) $VALUES.clone();
    }

    static {
        RightSlideStatus rightSlideStatus = new RightSlideStatus("DEFAULT", 0);
        DEFAULT = rightSlideStatus;
        RightSlideStatus rightSlideStatus2 = new RightSlideStatus("REAL_RIGHT_SLIDE", 1);
        REAL_RIGHT_SLIDE = rightSlideStatus2;
        RightSlideStatus[] rightSlideStatusArr = {rightSlideStatus, rightSlideStatus2};
        $VALUES = rightSlideStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rightSlideStatusArr);
    }

    public static RightSlideStatus valueOf(String str) {
        return (RightSlideStatus) Enum.valueOf(RightSlideStatus.class, str);
    }

    public RightSlideStatus(String str, int i) {
    }
}
