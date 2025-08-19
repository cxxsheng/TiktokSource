package com.ss.android.ugc.aweme.c2recommend.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class LeftSlideStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LeftSlideStatus[] $VALUES;
    public static final LeftSlideStatus DEFAULT;
    public static final LeftSlideStatus REAL_LEFT_SLIDE;
    public static final LeftSlideStatus START_LEFT_SLIDE;

    public static EnumEntries<LeftSlideStatus> getEntries() {
        return $ENTRIES;
    }

    public static LeftSlideStatus[] values() {
        return (LeftSlideStatus[]) $VALUES.clone();
    }

    static {
        LeftSlideStatus leftSlideStatus = new LeftSlideStatus("DEFAULT", 0);
        DEFAULT = leftSlideStatus;
        LeftSlideStatus leftSlideStatus2 = new LeftSlideStatus("START_LEFT_SLIDE", 1);
        START_LEFT_SLIDE = leftSlideStatus2;
        LeftSlideStatus leftSlideStatus3 = new LeftSlideStatus("REAL_LEFT_SLIDE", 2);
        REAL_LEFT_SLIDE = leftSlideStatus3;
        LeftSlideStatus[] leftSlideStatusArr = {leftSlideStatus, leftSlideStatus2, leftSlideStatus3};
        $VALUES = leftSlideStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(leftSlideStatusArr);
    }

    public static LeftSlideStatus valueOf(String str) {
        return (LeftSlideStatus) Enum.valueOf(LeftSlideStatus.class, str);
    }

    public LeftSlideStatus(String str, int i) {
    }
}
