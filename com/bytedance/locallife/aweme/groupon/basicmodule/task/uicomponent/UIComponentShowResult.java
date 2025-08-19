package com.bytedance.locallife.aweme.groupon.basicmodule.task.uicomponent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UIComponentShowResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UIComponentShowResult[] $VALUES;
    public static final UIComponentShowResult FAILED_BY_AVOID_COMPONENT;
    public static final UIComponentShowResult FAILED_BY_COLD_LIMIT;
    public static final UIComponentShowResult FAILED_BY_OVERTIME;
    public static final UIComponentShowResult SUCCESS;
    public final int code;

    public static EnumEntries<UIComponentShowResult> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static UIComponentShowResult[] values() {
        return (UIComponentShowResult[]) $VALUES.clone();
    }

    static {
        UIComponentShowResult uIComponentShowResult = new UIComponentShowResult("SUCCESS", 0, 1);
        SUCCESS = uIComponentShowResult;
        UIComponentShowResult uIComponentShowResult2 = new UIComponentShowResult("FAILED_BY_AVOID_COMPONENT", 1, 2);
        FAILED_BY_AVOID_COMPONENT = uIComponentShowResult2;
        UIComponentShowResult uIComponentShowResult3 = new UIComponentShowResult("FAILED_BY_COLD_LIMIT", 2, 3);
        FAILED_BY_COLD_LIMIT = uIComponentShowResult3;
        UIComponentShowResult uIComponentShowResult4 = new UIComponentShowResult("FAILED_BY_OVERTIME", 3, 4);
        FAILED_BY_OVERTIME = uIComponentShowResult4;
        UIComponentShowResult[] uIComponentShowResultArr = {uIComponentShowResult, uIComponentShowResult2, uIComponentShowResult3, uIComponentShowResult4};
        $VALUES = uIComponentShowResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(uIComponentShowResultArr);
    }

    public static UIComponentShowResult valueOf(String str) {
        return (UIComponentShowResult) Enum.valueOf(UIComponentShowResult.class, str);
    }

    public UIComponentShowResult(String str, int i, int i2) {
        this.code = i2;
    }
}
