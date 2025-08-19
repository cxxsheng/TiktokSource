package com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class LiveStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveStatus[] $VALUES;
    public static final LiveStatus AI;
    public static final LiveStatus FIRST_LIVE;
    public static final LiveStatus NORMAL;

    public static EnumEntries<LiveStatus> getEntries() {
        return $ENTRIES;
    }

    public static LiveStatus[] values() {
        return (LiveStatus[]) $VALUES.clone();
    }

    static {
        LiveStatus liveStatus = new LiveStatus("NORMAL", 0);
        NORMAL = liveStatus;
        LiveStatus liveStatus2 = new LiveStatus("FIRST_LIVE", 1);
        FIRST_LIVE = liveStatus2;
        LiveStatus liveStatus3 = new LiveStatus("AI", 2);
        AI = liveStatus3;
        LiveStatus[] liveStatusArr = {liveStatus, liveStatus2, liveStatus3};
        $VALUES = liveStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveStatusArr);
    }

    public static LiveStatus valueOf(String str) {
        return (LiveStatus) Enum.valueOf(LiveStatus.class, str);
    }

    public LiveStatus(String str, int i) {
    }
}
