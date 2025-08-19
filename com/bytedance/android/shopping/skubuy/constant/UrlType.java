package com.bytedance.android.shopping.skubuy.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class UrlType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UrlType[] $VALUES;
    public static final UrlType ORDER_DETAIL;
    public static final UrlType ORDER_LIST;
    public static final UrlType PAY_SUCCESS;
    public static final UrlType XTAB_MALL_HOMEPAGE;
    public final String value;

    public static EnumEntries<UrlType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static UrlType[] values() {
        return (UrlType[]) $VALUES.clone();
    }

    static {
        UrlType urlType = new UrlType("PAY_SUCCESS", 0, "pay_success");
        PAY_SUCCESS = urlType;
        UrlType urlType2 = new UrlType("XTAB_MALL_HOMEPAGE", 1, "xtab_mall_homepage");
        XTAB_MALL_HOMEPAGE = urlType2;
        UrlType urlType3 = new UrlType("ORDER_LIST", 2, "order_list");
        ORDER_LIST = urlType3;
        UrlType urlType4 = new UrlType("ORDER_DETAIL", 3, "order_detail");
        ORDER_DETAIL = urlType4;
        UrlType[] urlTypeArr = {urlType, urlType2, urlType3, urlType4};
        $VALUES = urlTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(urlTypeArr);
    }

    public static UrlType valueOf(String str) {
        return (UrlType) Enum.valueOf(UrlType.class, str);
    }

    public UrlType(String str, int i, String str2) {
        this.value = str2;
    }
}
