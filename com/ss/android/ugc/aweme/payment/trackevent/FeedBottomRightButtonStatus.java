package com.ss.android.ugc.aweme.payment.trackevent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class FeedBottomRightButtonStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedBottomRightButtonStatus[] $VALUES;
    public static final FeedBottomRightButtonStatus LONG;
    public static final FeedBottomRightButtonStatus SHORT;
    public static final FeedBottomRightButtonStatus VMEMBER;
    public final String value;

    public static EnumEntries<FeedBottomRightButtonStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static FeedBottomRightButtonStatus[] values() {
        return (FeedBottomRightButtonStatus[]) $VALUES.clone();
    }

    static {
        FeedBottomRightButtonStatus feedBottomRightButtonStatus = new FeedBottomRightButtonStatus("SHORT", 0, "short");
        SHORT = feedBottomRightButtonStatus;
        FeedBottomRightButtonStatus feedBottomRightButtonStatus2 = new FeedBottomRightButtonStatus("LONG", 1, "long");
        LONG = feedBottomRightButtonStatus2;
        FeedBottomRightButtonStatus feedBottomRightButtonStatus3 = new FeedBottomRightButtonStatus("VMEMBER", 2, "vmember");
        VMEMBER = feedBottomRightButtonStatus3;
        FeedBottomRightButtonStatus[] feedBottomRightButtonStatusArr = {feedBottomRightButtonStatus, feedBottomRightButtonStatus2, feedBottomRightButtonStatus3};
        $VALUES = feedBottomRightButtonStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedBottomRightButtonStatusArr);
    }

    public static FeedBottomRightButtonStatus valueOf(String str) {
        return (FeedBottomRightButtonStatus) Enum.valueOf(FeedBottomRightButtonStatus.class, str);
    }

    public FeedBottomRightButtonStatus(String str, int i, String str2) {
        this.value = str2;
    }
}
