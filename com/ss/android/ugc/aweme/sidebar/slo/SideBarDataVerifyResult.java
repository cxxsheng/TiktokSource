package com.ss.android.ugc.aweme.sidebar.slo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SideBarDataVerifyResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SideBarDataVerifyResult[] $VALUES;
    public static final SideBarDataVerifyResult ACCOUNT_CHANGE;
    public static final SideBarDataVerifyResult DATA_IS_NULL;
    public static final SideBarDataVerifyResult DATA_IS_NULL_AFTER_FILTER;
    public static final SideBarDataVerifyResult NO_HASH;
    public final int code;
    public String message;

    public static EnumEntries<SideBarDataVerifyResult> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public static SideBarDataVerifyResult[] values() {
        return (SideBarDataVerifyResult[]) $VALUES.clone();
    }

    static {
        SideBarDataVerifyResult sideBarDataVerifyResult = new SideBarDataVerifyResult("DATA_IS_NULL", 0, 1, "data is null");
        DATA_IS_NULL = sideBarDataVerifyResult;
        SideBarDataVerifyResult sideBarDataVerifyResult2 = new SideBarDataVerifyResult("NO_HASH", 1, 2, "no hash");
        NO_HASH = sideBarDataVerifyResult2;
        SideBarDataVerifyResult sideBarDataVerifyResult3 = new SideBarDataVerifyResult("DATA_IS_NULL_AFTER_FILTER", 2, 3, "data is null after filter");
        DATA_IS_NULL_AFTER_FILTER = sideBarDataVerifyResult3;
        SideBarDataVerifyResult sideBarDataVerifyResult4 = new SideBarDataVerifyResult("ACCOUNT_CHANGE", 3, 4, "account change");
        ACCOUNT_CHANGE = sideBarDataVerifyResult4;
        SideBarDataVerifyResult[] sideBarDataVerifyResultArr = {sideBarDataVerifyResult, sideBarDataVerifyResult2, sideBarDataVerifyResult3, sideBarDataVerifyResult4};
        $VALUES = sideBarDataVerifyResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sideBarDataVerifyResultArr);
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public static SideBarDataVerifyResult valueOf(String str) {
        return (SideBarDataVerifyResult) Enum.valueOf(SideBarDataVerifyResult.class, str);
    }

    public SideBarDataVerifyResult(String str, int i, int i2, String str2) {
        this.code = i2;
        this.message = str2;
    }
}
