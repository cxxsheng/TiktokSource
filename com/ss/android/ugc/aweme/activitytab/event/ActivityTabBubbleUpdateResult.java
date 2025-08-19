package com.ss.android.ugc.aweme.activitytab.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class ActivityTabBubbleUpdateResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActivityTabBubbleUpdateResult[] $VALUES;
    public static final ActivityTabBubbleUpdateResult ACTIVITY_ID_ERROR;
    public static final ActivityTabBubbleUpdateResult ALREADY_IN_TAB;
    public static final ActivityTabBubbleUpdateResult BUBBLE_TEXT_EMPTY;
    public static final ActivityTabBubbleUpdateResult CID_EMPTY;
    public static final ActivityTabBubbleUpdateResult FAILED_UNKNOWN;
    public static final ActivityTabBubbleUpdateResult SUCCESS;
    public static final ActivityTabBubbleUpdateResult TAB_ID_ERROR;
    public static final ActivityTabBubbleUpdateResult TIME_ERROR;
    public final int code;

    public static EnumEntries<ActivityTabBubbleUpdateResult> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static ActivityTabBubbleUpdateResult[] values() {
        return (ActivityTabBubbleUpdateResult[]) $VALUES.clone();
    }

    static {
        ActivityTabBubbleUpdateResult activityTabBubbleUpdateResult = new ActivityTabBubbleUpdateResult("FAILED_UNKNOWN", 0, -1);
        FAILED_UNKNOWN = activityTabBubbleUpdateResult;
        ActivityTabBubbleUpdateResult activityTabBubbleUpdateResult2 = new ActivityTabBubbleUpdateResult("SUCCESS", 1, 0);
        SUCCESS = activityTabBubbleUpdateResult2;
        ActivityTabBubbleUpdateResult activityTabBubbleUpdateResult3 = new ActivityTabBubbleUpdateResult("CID_EMPTY", 2, 15);
        CID_EMPTY = activityTabBubbleUpdateResult3;
        ActivityTabBubbleUpdateResult activityTabBubbleUpdateResult4 = new ActivityTabBubbleUpdateResult("TIME_ERROR", 3, 16);
        TIME_ERROR = activityTabBubbleUpdateResult4;
        ActivityTabBubbleUpdateResult activityTabBubbleUpdateResult5 = new ActivityTabBubbleUpdateResult("BUBBLE_TEXT_EMPTY", 4, 99);
        BUBBLE_TEXT_EMPTY = activityTabBubbleUpdateResult5;
        ActivityTabBubbleUpdateResult activityTabBubbleUpdateResult6 = new ActivityTabBubbleUpdateResult("TAB_ID_ERROR", 5, 101);
        TAB_ID_ERROR = activityTabBubbleUpdateResult6;
        ActivityTabBubbleUpdateResult activityTabBubbleUpdateResult7 = new ActivityTabBubbleUpdateResult("ALREADY_IN_TAB", 6, 102);
        ALREADY_IN_TAB = activityTabBubbleUpdateResult7;
        ActivityTabBubbleUpdateResult activityTabBubbleUpdateResult8 = new ActivityTabBubbleUpdateResult("ACTIVITY_ID_ERROR", 7, 103);
        ACTIVITY_ID_ERROR = activityTabBubbleUpdateResult8;
        ActivityTabBubbleUpdateResult[] activityTabBubbleUpdateResultArr = {activityTabBubbleUpdateResult, activityTabBubbleUpdateResult2, activityTabBubbleUpdateResult3, activityTabBubbleUpdateResult4, activityTabBubbleUpdateResult5, activityTabBubbleUpdateResult6, activityTabBubbleUpdateResult7, activityTabBubbleUpdateResult8};
        $VALUES = activityTabBubbleUpdateResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(activityTabBubbleUpdateResultArr);
    }

    public static ActivityTabBubbleUpdateResult valueOf(String str) {
        return (ActivityTabBubbleUpdateResult) Enum.valueOf(ActivityTabBubbleUpdateResult.class, str);
    }

    public ActivityTabBubbleUpdateResult(String str, int i, int i2) {
        this.code = i2;
    }
}
