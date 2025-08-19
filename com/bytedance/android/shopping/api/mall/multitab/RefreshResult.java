package com.bytedance.android.shopping.api.mall.multitab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class RefreshResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshResult[] $VALUES;
    public static final RefreshResult FAIL;
    public static final RefreshResult SUCCESS;
    public final String value;

    public static EnumEntries<RefreshResult> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RefreshResult[] values() {
        return (RefreshResult[]) $VALUES.clone();
    }

    static {
        RefreshResult refreshResult = new RefreshResult("SUCCESS", 0, "success");
        SUCCESS = refreshResult;
        RefreshResult refreshResult2 = new RefreshResult("FAIL", 1, "fail");
        FAIL = refreshResult2;
        RefreshResult[] refreshResultArr = {refreshResult, refreshResult2};
        $VALUES = refreshResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshResultArr);
    }

    public static RefreshResult valueOf(String str) {
        return (RefreshResult) Enum.valueOf(RefreshResult.class, str);
    }

    public RefreshResult(String str, int i, String str2) {
        this.value = str2;
    }
}
