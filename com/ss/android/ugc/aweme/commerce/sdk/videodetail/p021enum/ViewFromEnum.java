package com.ss.android.ugc.aweme.commerce.sdk.videodetail.p021enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ViewFromEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ViewFromEnum[] $VALUES;
    public static final ViewFromEnum PRODUCT_DETAIL_PAGE;
    public static final ViewFromEnum SHOP_FEEDS_ANCHOR;
    public final String from;

    public static EnumEntries<ViewFromEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getFrom() {
        return this.from;
    }

    public static ViewFromEnum[] values() {
        return (ViewFromEnum[]) $VALUES.clone();
    }

    static {
        ViewFromEnum viewFromEnum = new ViewFromEnum("SHOP_FEEDS_ANCHOR", 0, "shop_feeds_anchor");
        SHOP_FEEDS_ANCHOR = viewFromEnum;
        ViewFromEnum viewFromEnum2 = new ViewFromEnum("PRODUCT_DETAIL_PAGE", 1, "product_detail_page");
        PRODUCT_DETAIL_PAGE = viewFromEnum2;
        ViewFromEnum[] viewFromEnumArr = {viewFromEnum, viewFromEnum2};
        $VALUES = viewFromEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(viewFromEnumArr);
    }

    public static ViewFromEnum valueOf(String str) {
        return (ViewFromEnum) Enum.valueOf(ViewFromEnum.class, str);
    }

    public ViewFromEnum(String str, int i, String str2) {
        this.from = str2;
    }
}
