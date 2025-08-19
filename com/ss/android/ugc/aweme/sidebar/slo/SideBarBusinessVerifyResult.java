package com.ss.android.ugc.aweme.sidebar.slo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SideBarBusinessVerifyResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SideBarBusinessVerifyResult[] $VALUES;
    public static final SideBarBusinessVerifyResult DATA_IS_NULL;
    public static final SideBarBusinessVerifyResult NO_BUSINESS_DATA;
    public final int code;
    public String message;

    public static EnumEntries<SideBarBusinessVerifyResult> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public static SideBarBusinessVerifyResult[] values() {
        return (SideBarBusinessVerifyResult[]) $VALUES.clone();
    }

    static {
        SideBarBusinessVerifyResult sideBarBusinessVerifyResult = new SideBarBusinessVerifyResult("DATA_IS_NULL", 0, 1, "data is null");
        DATA_IS_NULL = sideBarBusinessVerifyResult;
        SideBarBusinessVerifyResult sideBarBusinessVerifyResult2 = new SideBarBusinessVerifyResult("NO_BUSINESS_DATA", 1, 2, "no business data");
        NO_BUSINESS_DATA = sideBarBusinessVerifyResult2;
        SideBarBusinessVerifyResult[] sideBarBusinessVerifyResultArr = {sideBarBusinessVerifyResult, sideBarBusinessVerifyResult2};
        $VALUES = sideBarBusinessVerifyResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sideBarBusinessVerifyResultArr);
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public static SideBarBusinessVerifyResult valueOf(String str) {
        return (SideBarBusinessVerifyResult) Enum.valueOf(SideBarBusinessVerifyResult.class, str);
    }

    public SideBarBusinessVerifyResult(String str, int i, int i2, String str2) {
        this.code = i2;
        this.message = str2;
    }
}
