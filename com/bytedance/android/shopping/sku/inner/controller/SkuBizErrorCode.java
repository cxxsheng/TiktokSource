package com.bytedance.android.shopping.sku.inner.controller;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class SkuBizErrorCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SkuBizErrorCode[] $VALUES;
    public static final SkuBizErrorCode Invalid;
    public final int code = 1002;

    public static EnumEntries<SkuBizErrorCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static SkuBizErrorCode[] values() {
        return (SkuBizErrorCode[]) $VALUES.clone();
    }

    static {
        SkuBizErrorCode skuBizErrorCode = new SkuBizErrorCode();
        Invalid = skuBizErrorCode;
        SkuBizErrorCode[] skuBizErrorCodeArr = {skuBizErrorCode};
        $VALUES = skuBizErrorCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(skuBizErrorCodeArr);
    }

    public static SkuBizErrorCode valueOf(String str) {
        return (SkuBizErrorCode) Enum.valueOf(SkuBizErrorCode.class, str);
    }
}
