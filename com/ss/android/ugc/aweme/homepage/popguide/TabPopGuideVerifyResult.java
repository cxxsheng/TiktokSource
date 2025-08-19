package com.ss.android.ugc.aweme.homepage.popguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TabPopGuideVerifyResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabPopGuideVerifyResult[] $VALUES;
    public static final TabPopGuideVerifyResult DATA_EMPTY;
    public static final TabPopGuideVerifyResult INTERCEPT_BY_POPVIEW;
    public static final TabPopGuideVerifyResult OTHER_DIALOG_SHOWING;
    public static final TabPopGuideVerifyResult SUCCESS;
    public final int code;
    public String message;

    public static EnumEntries<TabPopGuideVerifyResult> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public static TabPopGuideVerifyResult[] values() {
        return (TabPopGuideVerifyResult[]) $VALUES.clone();
    }

    static {
        TabPopGuideVerifyResult tabPopGuideVerifyResult = new TabPopGuideVerifyResult("SUCCESS", 0, 0, "success");
        SUCCESS = tabPopGuideVerifyResult;
        TabPopGuideVerifyResult tabPopGuideVerifyResult2 = new TabPopGuideVerifyResult("DATA_EMPTY", 1, 1, "data is empty.");
        DATA_EMPTY = tabPopGuideVerifyResult2;
        TabPopGuideVerifyResult tabPopGuideVerifyResult3 = new TabPopGuideVerifyResult("INTERCEPT_BY_POPVIEW", 2, 2, "intercept by popview");
        INTERCEPT_BY_POPVIEW = tabPopGuideVerifyResult3;
        TabPopGuideVerifyResult tabPopGuideVerifyResult4 = new TabPopGuideVerifyResult("OTHER_DIALOG_SHOWING", 3, 3, "has other dialog showing.");
        OTHER_DIALOG_SHOWING = tabPopGuideVerifyResult4;
        TabPopGuideVerifyResult[] tabPopGuideVerifyResultArr = {tabPopGuideVerifyResult, tabPopGuideVerifyResult2, tabPopGuideVerifyResult3, tabPopGuideVerifyResult4};
        $VALUES = tabPopGuideVerifyResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabPopGuideVerifyResultArr);
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public static TabPopGuideVerifyResult valueOf(String str) {
        return (TabPopGuideVerifyResult) Enum.valueOf(TabPopGuideVerifyResult.class, str);
    }

    public TabPopGuideVerifyResult(String str, int i, int i2, String str2) {
        this.code = i2;
        this.message = str2;
    }
}
