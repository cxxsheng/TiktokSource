package com.bytedance.android.shopping.abscontainer.commonbiz.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class CheckOrderTriggerOrigin {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CheckOrderTriggerOrigin[] $VALUES;
    public static final CheckOrderTriggerOrigin CASHIER_CALLBACK;
    public static final CheckOrderTriggerOrigin ORDER_SUCCESS;
    public static final CheckOrderTriggerOrigin PAGE_VISIBLE;
    public final String value;

    public static EnumEntries<CheckOrderTriggerOrigin> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CheckOrderTriggerOrigin[] values() {
        return (CheckOrderTriggerOrigin[]) $VALUES.clone();
    }

    static {
        CheckOrderTriggerOrigin checkOrderTriggerOrigin = new CheckOrderTriggerOrigin("CASHIER_CALLBACK", 0, "cashier_callback");
        CASHIER_CALLBACK = checkOrderTriggerOrigin;
        CheckOrderTriggerOrigin checkOrderTriggerOrigin2 = new CheckOrderTriggerOrigin("ORDER_SUCCESS", 1, "order_success");
        ORDER_SUCCESS = checkOrderTriggerOrigin2;
        CheckOrderTriggerOrigin checkOrderTriggerOrigin3 = new CheckOrderTriggerOrigin("PAGE_VISIBLE", 2, "page_visible");
        PAGE_VISIBLE = checkOrderTriggerOrigin3;
        CheckOrderTriggerOrigin[] checkOrderTriggerOriginArr = {checkOrderTriggerOrigin, checkOrderTriggerOrigin2, checkOrderTriggerOrigin3};
        $VALUES = checkOrderTriggerOriginArr;
        $ENTRIES = EnumEntriesKt.enumEntries(checkOrderTriggerOriginArr);
    }

    public static CheckOrderTriggerOrigin valueOf(String str) {
        return (CheckOrderTriggerOrigin) Enum.valueOf(CheckOrderTriggerOrigin.class, str);
    }

    public CheckOrderTriggerOrigin(String str, int i, String str2) {
        this.value = str2;
    }
}
