package com.ss.android.ugc.aweme.user_export_api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class ExportResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExportResult[] $VALUES;
    public static final ExportResult APP_MARKET_OPEN_ERROR;
    public static final ExportResult BPEA_EXCEPTION;
    public static final ExportResult DEEPLINK_ACTIVITY_NOT_FOUND;
    public static final ExportResult DEEPLINK_INTENT_IS_NULL;
    public static final ExportResult OTHER_ERROR;
    public static final ExportResult PACKAGE_NAME_IS_NULL;
    public static final ExportResult SUCCEED;
    public static final ExportResult ZLINK_INVALID;
    public static final ExportResult ZLINK_IS_NULL;

    public static EnumEntries<ExportResult> getEntries() {
        return $ENTRIES;
    }

    public static ExportResult[] values() {
        return (ExportResult[]) $VALUES.clone();
    }

    static {
        ExportResult exportResult = new ExportResult("SUCCEED", 0);
        SUCCEED = exportResult;
        ExportResult exportResult2 = new ExportResult("DEEPLINK_ACTIVITY_NOT_FOUND", 1);
        DEEPLINK_ACTIVITY_NOT_FOUND = exportResult2;
        ExportResult exportResult3 = new ExportResult("DEEPLINK_INTENT_IS_NULL", 2);
        DEEPLINK_INTENT_IS_NULL = exportResult3;
        ExportResult exportResult4 = new ExportResult("ZLINK_IS_NULL", 3);
        ZLINK_IS_NULL = exportResult4;
        ExportResult exportResult5 = new ExportResult("ZLINK_INVALID", 4);
        ZLINK_INVALID = exportResult5;
        ExportResult exportResult6 = new ExportResult("PACKAGE_NAME_IS_NULL", 5);
        PACKAGE_NAME_IS_NULL = exportResult6;
        ExportResult exportResult7 = new ExportResult("APP_MARKET_OPEN_ERROR", 6);
        APP_MARKET_OPEN_ERROR = exportResult7;
        ExportResult exportResult8 = new ExportResult("BPEA_EXCEPTION", 7);
        BPEA_EXCEPTION = exportResult8;
        ExportResult exportResult9 = new ExportResult("OTHER_ERROR", 8);
        OTHER_ERROR = exportResult9;
        ExportResult[] exportResultArr = {exportResult, exportResult2, exportResult3, exportResult4, exportResult5, exportResult6, exportResult7, exportResult8, exportResult9};
        $VALUES = exportResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exportResultArr);
    }

    public static ExportResult valueOf(String str) {
        return (ExportResult) Enum.valueOf(ExportResult.class, str);
    }

    public ExportResult(String str, int i) {
    }
}
