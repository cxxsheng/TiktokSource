package com.ss.android.ugc.aweme.closefriends.moment3.feed.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MomentPageStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MomentPageStatus[] $VALUES;
    public static final MomentPageStatus EMPTY;
    public static final MomentPageStatus ERROR;
    public static final MomentPageStatus LOADING;
    public static final MomentPageStatus NONE;
    public static final MomentPageStatus NORMAL;

    public static EnumEntries<MomentPageStatus> getEntries() {
        return $ENTRIES;
    }

    public static MomentPageStatus[] values() {
        return (MomentPageStatus[]) $VALUES.clone();
    }

    static {
        MomentPageStatus momentPageStatus = new MomentPageStatus("NONE", 0);
        NONE = momentPageStatus;
        MomentPageStatus momentPageStatus2 = new MomentPageStatus("LOADING", 1);
        LOADING = momentPageStatus2;
        MomentPageStatus momentPageStatus3 = new MomentPageStatus("EMPTY", 2);
        EMPTY = momentPageStatus3;
        MomentPageStatus momentPageStatus4 = new MomentPageStatus("NORMAL", 3);
        NORMAL = momentPageStatus4;
        MomentPageStatus momentPageStatus5 = new MomentPageStatus("ERROR", 4);
        ERROR = momentPageStatus5;
        MomentPageStatus[] momentPageStatusArr = {momentPageStatus, momentPageStatus2, momentPageStatus3, momentPageStatus4, momentPageStatus5};
        $VALUES = momentPageStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(momentPageStatusArr);
    }

    public static MomentPageStatus valueOf(String str) {
        return (MomentPageStatus) Enum.valueOf(MomentPageStatus.class, str);
    }

    public MomentPageStatus(String str, int i) {
    }
}
