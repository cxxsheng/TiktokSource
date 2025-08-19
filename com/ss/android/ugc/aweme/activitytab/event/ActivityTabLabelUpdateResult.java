package com.ss.android.ugc.aweme.activitytab.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class ActivityTabLabelUpdateResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActivityTabLabelUpdateResult[] $VALUES;
    public static final ActivityTabLabelUpdateResult ALREADY_IN_TAB;
    public static final ActivityTabLabelUpdateResult DEGRADE;
    public static final ActivityTabLabelUpdateResult FAILED_UNKNOWN;
    public static final ActivityTabLabelUpdateResult LABEL_RESOURCE_ERROR;
    public static final ActivityTabLabelUpdateResult NOT_SHOW;
    public static final ActivityTabLabelUpdateResult SUCCESS;
    public static final ActivityTabLabelUpdateResult TAB_ID_ERROR;
    public static final ActivityTabLabelUpdateResult TAB_INVISIBLE;
    public static final ActivityTabLabelUpdateResult TIME_ERROR;
    public final int code;

    public static EnumEntries<ActivityTabLabelUpdateResult> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static ActivityTabLabelUpdateResult[] values() {
        return (ActivityTabLabelUpdateResult[]) $VALUES.clone();
    }

    static {
        ActivityTabLabelUpdateResult activityTabLabelUpdateResult = new ActivityTabLabelUpdateResult("FAILED_UNKNOWN", 0, -1);
        FAILED_UNKNOWN = activityTabLabelUpdateResult;
        ActivityTabLabelUpdateResult activityTabLabelUpdateResult2 = new ActivityTabLabelUpdateResult("SUCCESS", 1, 0);
        SUCCESS = activityTabLabelUpdateResult2;
        ActivityTabLabelUpdateResult activityTabLabelUpdateResult3 = new ActivityTabLabelUpdateResult("TIME_ERROR", 2, 13);
        TIME_ERROR = activityTabLabelUpdateResult3;
        ActivityTabLabelUpdateResult activityTabLabelUpdateResult4 = new ActivityTabLabelUpdateResult("LABEL_RESOURCE_ERROR", 3, 99);
        LABEL_RESOURCE_ERROR = activityTabLabelUpdateResult4;
        ActivityTabLabelUpdateResult activityTabLabelUpdateResult5 = new ActivityTabLabelUpdateResult("TAB_ID_ERROR", 4, 101);
        TAB_ID_ERROR = activityTabLabelUpdateResult5;
        ActivityTabLabelUpdateResult activityTabLabelUpdateResult6 = new ActivityTabLabelUpdateResult("ALREADY_IN_TAB", 5, 102);
        ALREADY_IN_TAB = activityTabLabelUpdateResult6;
        ActivityTabLabelUpdateResult activityTabLabelUpdateResult7 = new ActivityTabLabelUpdateResult("DEGRADE", 6, 103);
        DEGRADE = activityTabLabelUpdateResult7;
        ActivityTabLabelUpdateResult activityTabLabelUpdateResult8 = new ActivityTabLabelUpdateResult("NOT_SHOW", 7, 104);
        NOT_SHOW = activityTabLabelUpdateResult8;
        ActivityTabLabelUpdateResult activityTabLabelUpdateResult9 = new ActivityTabLabelUpdateResult("TAB_INVISIBLE", 8, 105);
        TAB_INVISIBLE = activityTabLabelUpdateResult9;
        ActivityTabLabelUpdateResult[] activityTabLabelUpdateResultArr = {activityTabLabelUpdateResult, activityTabLabelUpdateResult2, activityTabLabelUpdateResult3, activityTabLabelUpdateResult4, activityTabLabelUpdateResult5, activityTabLabelUpdateResult6, activityTabLabelUpdateResult7, activityTabLabelUpdateResult8, activityTabLabelUpdateResult9};
        $VALUES = activityTabLabelUpdateResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(activityTabLabelUpdateResultArr);
    }

    public static ActivityTabLabelUpdateResult valueOf(String str) {
        return (ActivityTabLabelUpdateResult) Enum.valueOf(ActivityTabLabelUpdateResult.class, str);
    }

    public ActivityTabLabelUpdateResult(String str, int i, int i2) {
        this.code = i2;
    }
}
