package com.ss.android.ugc.aweme.familiar.notice;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class FTDShowResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FTDShowResult[] $VALUES;
    public static final FTDShowResult AVATAR_FAIL;
    public static final FTDShowResult AVATAR_SUCCESS;
    public static final FTDShowResult BASE_DOT_FAIL;
    public static final FTDShowResult BASE_DOT_SUCCESS;
    public static final FTDShowResult BUBBLE_FAIL;
    public static final FTDShowResult BUBBLE_SHOWING;
    public static final FTDShowResult BUBBLE_SUCCESS;
    public static final FTDShowResult FINISH;
    public static final FTDShowResult START;
    public final String desc;

    public static EnumEntries<FTDShowResult> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static FTDShowResult[] values() {
        return (FTDShowResult[]) $VALUES.clone();
    }

    public final boolean isSuccess() {
        if (this != BUBBLE_SUCCESS && this != BASE_DOT_SUCCESS && this != AVATAR_SUCCESS) {
            return false;
        }
        return true;
    }

    static {
        FTDShowResult fTDShowResult = new FTDShowResult("START", 0, "初始");
        START = fTDShowResult;
        FTDShowResult fTDShowResult2 = new FTDShowResult("BUBBLE_SUCCESS", 1, "气泡展示成功");
        BUBBLE_SUCCESS = fTDShowResult2;
        FTDShowResult fTDShowResult3 = new FTDShowResult("BUBBLE_SHOWING", 2, "气泡正在展示");
        BUBBLE_SHOWING = fTDShowResult3;
        FTDShowResult fTDShowResult4 = new FTDShowResult("BUBBLE_FAIL", 3, "气泡展示失败");
        BUBBLE_FAIL = fTDShowResult4;
        FTDShowResult fTDShowResult5 = new FTDShowResult("BASE_DOT_SUCCESS", 4, "基础红点展示成功");
        BASE_DOT_SUCCESS = fTDShowResult5;
        FTDShowResult fTDShowResult6 = new FTDShowResult("BASE_DOT_FAIL", 5, "基础红点展示失败");
        BASE_DOT_FAIL = fTDShowResult6;
        FTDShowResult fTDShowResult7 = new FTDShowResult("AVATAR_SUCCESS", 6, "头像展示成功");
        AVATAR_SUCCESS = fTDShowResult7;
        FTDShowResult fTDShowResult8 = new FTDShowResult("AVATAR_FAIL", 7, "头像展示失败");
        AVATAR_FAIL = fTDShowResult8;
        FTDShowResult fTDShowResult9 = new FTDShowResult("FINISH", 8, "结束");
        FINISH = fTDShowResult9;
        FTDShowResult[] fTDShowResultArr = {fTDShowResult, fTDShowResult2, fTDShowResult3, fTDShowResult4, fTDShowResult5, fTDShowResult6, fTDShowResult7, fTDShowResult8, fTDShowResult9};
        $VALUES = fTDShowResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fTDShowResultArr);
    }

    public static FTDShowResult valueOf(String str) {
        return (FTDShowResult) Enum.valueOf(FTDShowResult.class, str);
    }

    public FTDShowResult(String str, int i, String str2) {
        this.desc = str2;
    }
}
