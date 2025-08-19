package com.ss.android.ugc.aweme.activitytab.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class ActivityTabUiResUpdateResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActivityTabUiResUpdateResult[] $VALUES;
    public static final ActivityTabUiResUpdateResult FAILED_UNKNOWN;
    public static final ActivityTabUiResUpdateResult LOTTIE_URL_EMPTY;
    public static final ActivityTabUiResUpdateResult MARGIN_ERROR;
    public static final ActivityTabUiResUpdateResult MARGIN_SIZE_ERROR;
    public static final ActivityTabUiResUpdateResult SIZE_EMPTY;
    public static final ActivityTabUiResUpdateResult SIZE_ERROR;
    public static final ActivityTabUiResUpdateResult SUCCESS;
    public static final ActivityTabUiResUpdateResult TAB_ID_ERROR;
    public static final ActivityTabUiResUpdateResult TAB_NAME_EMPTY;
    public static final ActivityTabUiResUpdateResult TIME_ERROR;
    public static final ActivityTabUiResUpdateResult TOP_TAB_ABILITY_ERROR;
    public final int code;

    public static EnumEntries<ActivityTabUiResUpdateResult> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static ActivityTabUiResUpdateResult[] values() {
        return (ActivityTabUiResUpdateResult[]) $VALUES.clone();
    }

    static {
        ActivityTabUiResUpdateResult activityTabUiResUpdateResult = new ActivityTabUiResUpdateResult("FAILED_UNKNOWN", 0, -1);
        FAILED_UNKNOWN = activityTabUiResUpdateResult;
        ActivityTabUiResUpdateResult activityTabUiResUpdateResult2 = new ActivityTabUiResUpdateResult("SUCCESS", 1, 0);
        SUCCESS = activityTabUiResUpdateResult2;
        ActivityTabUiResUpdateResult activityTabUiResUpdateResult3 = new ActivityTabUiResUpdateResult("TIME_ERROR", 2, 6);
        TIME_ERROR = activityTabUiResUpdateResult3;
        ActivityTabUiResUpdateResult activityTabUiResUpdateResult4 = new ActivityTabUiResUpdateResult("LOTTIE_URL_EMPTY", 3, 7);
        LOTTIE_URL_EMPTY = activityTabUiResUpdateResult4;
        ActivityTabUiResUpdateResult activityTabUiResUpdateResult5 = new ActivityTabUiResUpdateResult("SIZE_EMPTY", 4, 8);
        SIZE_EMPTY = activityTabUiResUpdateResult5;
        ActivityTabUiResUpdateResult activityTabUiResUpdateResult6 = new ActivityTabUiResUpdateResult("SIZE_ERROR", 5, 9);
        SIZE_ERROR = activityTabUiResUpdateResult6;
        ActivityTabUiResUpdateResult activityTabUiResUpdateResult7 = new ActivityTabUiResUpdateResult("MARGIN_ERROR", 6, 10);
        MARGIN_ERROR = activityTabUiResUpdateResult7;
        ActivityTabUiResUpdateResult activityTabUiResUpdateResult8 = new ActivityTabUiResUpdateResult("MARGIN_SIZE_ERROR", 7, 11);
        MARGIN_SIZE_ERROR = activityTabUiResUpdateResult8;
        ActivityTabUiResUpdateResult activityTabUiResUpdateResult9 = new ActivityTabUiResUpdateResult("TAB_NAME_EMPTY", 8, 103);
        TAB_NAME_EMPTY = activityTabUiResUpdateResult9;
        ActivityTabUiResUpdateResult activityTabUiResUpdateResult10 = new ActivityTabUiResUpdateResult("TAB_ID_ERROR", 9, 101);
        TAB_ID_ERROR = activityTabUiResUpdateResult10;
        ActivityTabUiResUpdateResult activityTabUiResUpdateResult11 = new ActivityTabUiResUpdateResult("TOP_TAB_ABILITY_ERROR", 10, 102);
        TOP_TAB_ABILITY_ERROR = activityTabUiResUpdateResult11;
        ActivityTabUiResUpdateResult[] activityTabUiResUpdateResultArr = {activityTabUiResUpdateResult, activityTabUiResUpdateResult2, activityTabUiResUpdateResult3, activityTabUiResUpdateResult4, activityTabUiResUpdateResult5, activityTabUiResUpdateResult6, activityTabUiResUpdateResult7, activityTabUiResUpdateResult8, activityTabUiResUpdateResult9, activityTabUiResUpdateResult10, activityTabUiResUpdateResult11};
        $VALUES = activityTabUiResUpdateResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(activityTabUiResUpdateResultArr);
    }

    public static ActivityTabUiResUpdateResult valueOf(String str) {
        return (ActivityTabUiResUpdateResult) Enum.valueOf(ActivityTabUiResUpdateResult.class, str);
    }

    public ActivityTabUiResUpdateResult(String str, int i, int i2) {
        this.code = i2;
    }
}
