package com.ss.android.ugc.aweme.poi.common.optimization;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class PageEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageEnum[] $VALUES;
    public static final PageEnum CONFIRM_ORDER_PAGE;
    public static final PageEnum GOODS_DETAIL;
    public static final PageEnum MALL;
    public static final PageEnum POI;
    public static final PageEnum TRADE_ORDER_DETAIL;
    public final String page;

    public static EnumEntries<PageEnum> getEntries() {
        return $ENTRIES;
    }

    public static PageEnum[] values() {
        return (PageEnum[]) $VALUES.clone();
    }

    static {
        PageEnum pageEnum = new PageEnum("MALL", 0, "mall");
        MALL = pageEnum;
        PageEnum pageEnum2 = new PageEnum("POI", 1, "poi");
        POI = pageEnum2;
        PageEnum pageEnum3 = new PageEnum("GOODS_DETAIL", 2, "goodsDetail");
        GOODS_DETAIL = pageEnum3;
        PageEnum pageEnum4 = new PageEnum("CONFIRM_ORDER_PAGE", 3, "confirmOrderPage");
        CONFIRM_ORDER_PAGE = pageEnum4;
        PageEnum pageEnum5 = new PageEnum("TRADE_ORDER_DETAIL", 4, "tradeOrderDetail");
        TRADE_ORDER_DETAIL = pageEnum5;
        PageEnum[] pageEnumArr = {pageEnum, pageEnum2, pageEnum3, pageEnum4, pageEnum5};
        $VALUES = pageEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageEnumArr);
    }

    public static PageEnum valueOf(String str) {
        return (PageEnum) Enum.valueOf(PageEnum.class, str);
    }

    public PageEnum(String str, int i, String str2) {
        this.page = str2;
    }
}
