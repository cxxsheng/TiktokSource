package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class FeedNewIAAClickFreeStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedNewIAAClickFreeStatus[] $VALUES;
    public static final FeedNewIAAClickFreeStatus DOUBLE_BUTTON;
    public static final FeedNewIAAClickFreeStatus NONE;
    public static final FeedNewIAAClickFreeStatus SINGLE_BUTTON;

    public static EnumEntries<FeedNewIAAClickFreeStatus> getEntries() {
        return $ENTRIES;
    }

    public static FeedNewIAAClickFreeStatus[] values() {
        return (FeedNewIAAClickFreeStatus[]) $VALUES.clone();
    }

    static {
        FeedNewIAAClickFreeStatus feedNewIAAClickFreeStatus = new FeedNewIAAClickFreeStatus("NONE", 0);
        NONE = feedNewIAAClickFreeStatus;
        FeedNewIAAClickFreeStatus feedNewIAAClickFreeStatus2 = new FeedNewIAAClickFreeStatus("SINGLE_BUTTON", 1);
        SINGLE_BUTTON = feedNewIAAClickFreeStatus2;
        FeedNewIAAClickFreeStatus feedNewIAAClickFreeStatus3 = new FeedNewIAAClickFreeStatus("DOUBLE_BUTTON", 2);
        DOUBLE_BUTTON = feedNewIAAClickFreeStatus3;
        FeedNewIAAClickFreeStatus[] feedNewIAAClickFreeStatusArr = {feedNewIAAClickFreeStatus, feedNewIAAClickFreeStatus2, feedNewIAAClickFreeStatus3};
        $VALUES = feedNewIAAClickFreeStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedNewIAAClickFreeStatusArr);
    }

    public static FeedNewIAAClickFreeStatus valueOf(String str) {
        return (FeedNewIAAClickFreeStatus) Enum.valueOf(FeedNewIAAClickFreeStatus.class, str);
    }

    public FeedNewIAAClickFreeStatus(String str, int i) {
    }
}
