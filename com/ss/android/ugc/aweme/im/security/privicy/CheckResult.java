package com.ss.android.ugc.aweme.im.security.privicy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class CheckResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CheckResult[] $VALUES;
    public static final CheckResult RESULT_CONTINUE;
    public static final CheckResult RESULT_LINK_ERROR;
    public static final CheckResult RESULT_OK;
    public static final CheckResult RESULT_UNCOVER;
    public static final CheckResult RESULT_WARMING;

    public static EnumEntries<CheckResult> getEntries() {
        return $ENTRIES;
    }

    public static CheckResult[] values() {
        return (CheckResult[]) $VALUES.clone();
    }

    static {
        CheckResult checkResult = new CheckResult("RESULT_CONTINUE", 0);
        RESULT_CONTINUE = checkResult;
        CheckResult checkResult2 = new CheckResult("RESULT_OK", 1);
        RESULT_OK = checkResult2;
        CheckResult checkResult3 = new CheckResult("RESULT_WARMING", 2);
        RESULT_WARMING = checkResult3;
        CheckResult checkResult4 = new CheckResult("RESULT_UNCOVER", 3);
        RESULT_UNCOVER = checkResult4;
        CheckResult checkResult5 = new CheckResult("RESULT_LINK_ERROR", 4);
        RESULT_LINK_ERROR = checkResult5;
        CheckResult[] checkResultArr = {checkResult, checkResult2, checkResult3, checkResult4, checkResult5};
        $VALUES = checkResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(checkResultArr);
    }

    public static CheckResult valueOf(String str) {
        return (CheckResult) Enum.valueOf(CheckResult.class, str);
    }

    public CheckResult(String str, int i) {
    }
}
