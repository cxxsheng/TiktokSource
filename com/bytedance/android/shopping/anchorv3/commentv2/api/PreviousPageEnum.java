package com.bytedance.android.shopping.anchorv3.commentv2.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class PreviousPageEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviousPageEnum[] $VALUES;
    public static final PreviousPageEnum COMMENT_PAGE;
    public static final PreviousPageEnum PRODUCT_DETAIL;
    public final String page;

    public static EnumEntries<PreviousPageEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getPage() {
        return this.page;
    }

    public static PreviousPageEnum[] values() {
        return (PreviousPageEnum[]) $VALUES.clone();
    }

    static {
        PreviousPageEnum previousPageEnum = new PreviousPageEnum("PRODUCT_DETAIL", 0, "product_detail");
        PRODUCT_DETAIL = previousPageEnum;
        PreviousPageEnum previousPageEnum2 = new PreviousPageEnum("COMMENT_PAGE", 1, "comment_page");
        COMMENT_PAGE = previousPageEnum2;
        PreviousPageEnum[] previousPageEnumArr = {previousPageEnum, previousPageEnum2};
        $VALUES = previousPageEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previousPageEnumArr);
    }

    public static PreviousPageEnum valueOf(String str) {
        return (PreviousPageEnum) Enum.valueOf(PreviousPageEnum.class, str);
    }

    public PreviousPageEnum(String str, int i, String str2) {
        this.page = str2;
    }
}
