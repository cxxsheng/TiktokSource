package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class LiveStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveStatus[] $VALUES;
    public static final LiveStatus GROUP_LIVE;
    public static final LiveStatus NORMAL_LIVE;
    public static final LiveStatus NORMAL_UN_LIVE;
    public static final LiveStatus PAID_LIVE;

    public static EnumEntries<LiveStatus> getEntries() {
        return $ENTRIES;
    }

    public static LiveStatus[] values() {
        return (LiveStatus[]) $VALUES.clone();
    }

    static {
        LiveStatus liveStatus = new LiveStatus("GROUP_LIVE", 0);
        GROUP_LIVE = liveStatus;
        LiveStatus liveStatus2 = new LiveStatus("NORMAL_LIVE", 1);
        NORMAL_LIVE = liveStatus2;
        LiveStatus liveStatus3 = new LiveStatus("NORMAL_UN_LIVE", 2);
        NORMAL_UN_LIVE = liveStatus3;
        LiveStatus liveStatus4 = new LiveStatus("PAID_LIVE", 3);
        PAID_LIVE = liveStatus4;
        LiveStatus[] liveStatusArr = {liveStatus, liveStatus2, liveStatus3, liveStatus4};
        $VALUES = liveStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveStatusArr);
    }

    public static LiveStatus valueOf(String str) {
        return (LiveStatus) Enum.valueOf(LiveStatus.class, str);
    }

    public LiveStatus(String str, int i) {
    }
}
