package com.ss.android.ugc.aweme.closefriends.moment3.feed.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class MomentPageLoadMoreStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MomentPageLoadMoreStatus[] $VALUES;
    public static final MomentPageLoadMoreStatus LOADING_FINISH;
    public static final MomentPageLoadMoreStatus LOADING_MORE;
    public static final MomentPageLoadMoreStatus LOADING_MORE_ERROR;
    public static final MomentPageLoadMoreStatus NORMAL;

    public static EnumEntries<MomentPageLoadMoreStatus> getEntries() {
        return $ENTRIES;
    }

    public static MomentPageLoadMoreStatus[] values() {
        return (MomentPageLoadMoreStatus[]) $VALUES.clone();
    }

    static {
        MomentPageLoadMoreStatus momentPageLoadMoreStatus = new MomentPageLoadMoreStatus("NORMAL", 0);
        NORMAL = momentPageLoadMoreStatus;
        MomentPageLoadMoreStatus momentPageLoadMoreStatus2 = new MomentPageLoadMoreStatus("LOADING_MORE", 1);
        LOADING_MORE = momentPageLoadMoreStatus2;
        MomentPageLoadMoreStatus momentPageLoadMoreStatus3 = new MomentPageLoadMoreStatus("LOADING_FINISH", 2);
        LOADING_FINISH = momentPageLoadMoreStatus3;
        MomentPageLoadMoreStatus momentPageLoadMoreStatus4 = new MomentPageLoadMoreStatus("LOADING_MORE_ERROR", 3);
        LOADING_MORE_ERROR = momentPageLoadMoreStatus4;
        MomentPageLoadMoreStatus[] momentPageLoadMoreStatusArr = {momentPageLoadMoreStatus, momentPageLoadMoreStatus2, momentPageLoadMoreStatus3, momentPageLoadMoreStatus4};
        $VALUES = momentPageLoadMoreStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(momentPageLoadMoreStatusArr);
    }

    public static MomentPageLoadMoreStatus valueOf(String str) {
        return (MomentPageLoadMoreStatus) Enum.valueOf(MomentPageLoadMoreStatus.class, str);
    }

    public MomentPageLoadMoreStatus(String str, int i) {
    }
}
