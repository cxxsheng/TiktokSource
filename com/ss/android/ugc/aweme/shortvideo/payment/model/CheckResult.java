package com.ss.android.ugc.aweme.shortvideo.payment.model;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CheckResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CheckResult[] $VALUES;
    public static final CheckResult NO_PASS;
    public static final CheckResult PASS;
    public final String value;

    public static EnumEntries<CheckResult> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CheckResult[] values() {
        return (CheckResult[]) $VALUES.clone();
    }

    static {
        CheckResult checkResult = new CheckResult("NO_PASS", 0, "0");
        NO_PASS = checkResult;
        CheckResult checkResult2 = new CheckResult("PASS", 1, ProfileManager.VERSION);
        PASS = checkResult2;
        CheckResult[] checkResultArr = {checkResult, checkResult2};
        $VALUES = checkResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(checkResultArr);
    }

    public static CheckResult valueOf(String str) {
        return (CheckResult) Enum.valueOf(CheckResult.class, str);
    }

    public CheckResult(String str, int i, String str2) {
        this.value = str2;
    }
}
