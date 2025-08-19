package com.ss.android.ugc.aweme.fund.transfer.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class CJPayService {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CJPayService[] $VALUES;
    public static final CJPayService CJPayCheckFace;
    public static final CJPayService CJPayLoading;
    public static final CJPayService CJPaySchema;
    public static final CJPayService CJPayWebView;
    public final int value;

    public static EnumEntries<CJPayService> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CJPayService[] values() {
        return (CJPayService[]) $VALUES.clone();
    }

    static {
        CJPayService cJPayService = new CJPayService("CJPayLoading", 0, 61);
        CJPayLoading = cJPayService;
        CJPayService cJPayService2 = new CJPayService("CJPayCheckFace", 1, 64);
        CJPayCheckFace = cJPayService2;
        CJPayService cJPayService3 = new CJPayService("CJPaySchema", 2, 98);
        CJPaySchema = cJPayService3;
        CJPayService cJPayService4 = new CJPayService("CJPayWebView", 3, 99);
        CJPayWebView = cJPayService4;
        CJPayService[] cJPayServiceArr = {cJPayService, cJPayService2, cJPayService3, cJPayService4};
        $VALUES = cJPayServiceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cJPayServiceArr);
    }

    public static CJPayService valueOf(String str) {
        return (CJPayService) Enum.valueOf(CJPayService.class, str);
    }

    public CJPayService(String str, int i, int i2) {
        this.value = i2;
    }
}
