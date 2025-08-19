package com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class BtnShowResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BtnShowResult[] $VALUES;
    public static final BtnShowResult AVOID_BY_OTHER_BAR;
    public static final BtnShowResult AVOID_BY_OTHER_BTN;
    public static final BtnShowResult BTN_AVOID_V3;
    public static final BtnShowResult ERROR;
    public static final BtnShowResult IS_SHOWING;
    public static final BtnShowResult NOT_ACTIVATED;
    public static final BtnShowResult SUCCESS;

    public static EnumEntries<BtnShowResult> getEntries() {
        return $ENTRIES;
    }

    public final String message() {
        return name();
    }

    public static BtnShowResult[] values() {
        return (BtnShowResult[]) $VALUES.clone();
    }

    static {
        BtnShowResult btnShowResult = new BtnShowResult("SUCCESS", 0);
        SUCCESS = btnShowResult;
        BtnShowResult btnShowResult2 = new BtnShowResult("ERROR", 1);
        ERROR = btnShowResult2;
        BtnShowResult btnShowResult3 = new BtnShowResult("NOT_ACTIVATED", 2);
        NOT_ACTIVATED = btnShowResult3;
        BtnShowResult btnShowResult4 = new BtnShowResult("IS_SHOWING", 3);
        IS_SHOWING = btnShowResult4;
        BtnShowResult btnShowResult5 = new BtnShowResult("AVOID_BY_OTHER_BTN", 4);
        AVOID_BY_OTHER_BTN = btnShowResult5;
        BtnShowResult btnShowResult6 = new BtnShowResult("AVOID_BY_OTHER_BAR", 5);
        AVOID_BY_OTHER_BAR = btnShowResult6;
        BtnShowResult btnShowResult7 = new BtnShowResult("BTN_AVOID_V3", 6);
        BTN_AVOID_V3 = btnShowResult7;
        BtnShowResult[] btnShowResultArr = {btnShowResult, btnShowResult2, btnShowResult3, btnShowResult4, btnShowResult5, btnShowResult6, btnShowResult7};
        $VALUES = btnShowResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(btnShowResultArr);
    }

    public static BtnShowResult valueOf(String str) {
        return (BtnShowResult) Enum.valueOf(BtnShowResult.class, str);
    }

    public BtnShowResult(String str, int i) {
    }
}
