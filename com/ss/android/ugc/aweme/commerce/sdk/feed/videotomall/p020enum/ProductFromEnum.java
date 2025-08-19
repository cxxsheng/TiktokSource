package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ProductFromEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProductFromEnum[] $VALUES;
    public static final ProductFromEnum LIVE;
    public static final ProductFromEnum OTHER;
    public static final ProductFromEnum VIDEO;
    public final int type;

    public static EnumEntries<ProductFromEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ProductFromEnum[] values() {
        return (ProductFromEnum[]) $VALUES.clone();
    }

    static {
        ProductFromEnum productFromEnum = new ProductFromEnum("OTHER", 0, 0);
        OTHER = productFromEnum;
        ProductFromEnum productFromEnum2 = new ProductFromEnum("VIDEO", 1, 1);
        VIDEO = productFromEnum2;
        ProductFromEnum productFromEnum3 = new ProductFromEnum("LIVE", 2, 2);
        LIVE = productFromEnum3;
        ProductFromEnum[] productFromEnumArr = {productFromEnum, productFromEnum2, productFromEnum3};
        $VALUES = productFromEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(productFromEnumArr);
    }

    public static ProductFromEnum valueOf(String str) {
        return (ProductFromEnum) Enum.valueOf(ProductFromEnum.class, str);
    }

    public ProductFromEnum(String str, int i, int i2) {
        this.type = i2;
    }
}
