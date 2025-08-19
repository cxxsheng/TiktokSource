package com.ss.android.ugc.aweme.homepage.caption;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class HideCaptionResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HideCaptionResult[] $VALUES;
    public static final HideCaptionResult HAS_DISMISS_BEFORE;
    public static final HideCaptionResult PARAMS_NOT_MATCH;
    public static final HideCaptionResult SUCCESS;
    public final int code;

    public static EnumEntries<HideCaptionResult> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static HideCaptionResult[] values() {
        return (HideCaptionResult[]) $VALUES.clone();
    }

    static {
        HideCaptionResult hideCaptionResult = new HideCaptionResult("SUCCESS", 0, 0);
        SUCCESS = hideCaptionResult;
        HideCaptionResult hideCaptionResult2 = new HideCaptionResult("HAS_DISMISS_BEFORE", 1, 1);
        HAS_DISMISS_BEFORE = hideCaptionResult2;
        HideCaptionResult hideCaptionResult3 = new HideCaptionResult("PARAMS_NOT_MATCH", 2, 2);
        PARAMS_NOT_MATCH = hideCaptionResult3;
        HideCaptionResult[] hideCaptionResultArr = {hideCaptionResult, hideCaptionResult2, hideCaptionResult3};
        $VALUES = hideCaptionResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hideCaptionResultArr);
    }

    public static HideCaptionResult valueOf(String str) {
        return (HideCaptionResult) Enum.valueOf(HideCaptionResult.class, str);
    }

    public HideCaptionResult(String str, int i, int i2) {
        this.code = i2;
    }
}
