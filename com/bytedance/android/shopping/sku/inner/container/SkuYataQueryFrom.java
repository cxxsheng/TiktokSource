package com.bytedance.android.shopping.sku.inner.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class SkuYataQueryFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SkuYataQueryFrom[] $VALUES;
    public static final SkuYataQueryFrom ERROR_RETRY;
    public static final SkuYataQueryFrom FIRST_SCREEN;
    public final String value;

    public static EnumEntries<SkuYataQueryFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SkuYataQueryFrom[] values() {
        return (SkuYataQueryFrom[]) $VALUES.clone();
    }

    static {
        SkuYataQueryFrom skuYataQueryFrom = new SkuYataQueryFrom("FIRST_SCREEN", 0, "首屏");
        FIRST_SCREEN = skuYataQueryFrom;
        SkuYataQueryFrom skuYataQueryFrom2 = new SkuYataQueryFrom("ERROR_RETRY", 1, "错误重试");
        ERROR_RETRY = skuYataQueryFrom2;
        SkuYataQueryFrom[] skuYataQueryFromArr = {skuYataQueryFrom, skuYataQueryFrom2};
        $VALUES = skuYataQueryFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(skuYataQueryFromArr);
    }

    public static SkuYataQueryFrom valueOf(String str) {
        return (SkuYataQueryFrom) Enum.valueOf(SkuYataQueryFrom.class, str);
    }

    public SkuYataQueryFrom(String str, int i, String str2) {
        this.value = str2;
    }
}
