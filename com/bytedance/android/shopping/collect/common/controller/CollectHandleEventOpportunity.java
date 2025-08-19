package com.bytedance.android.shopping.collect.common.controller;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class CollectHandleEventOpportunity {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectHandleEventOpportunity[] $VALUES;
    public static final CollectHandleEventOpportunity PAGE_APPEAR_RESUME;
    public static final CollectHandleEventOpportunity PAGE_APPEAR_START;
    public static final CollectHandleEventOpportunity RECEIVE_PRODUCTS_CLEAN_UP;
    public final String value;

    public static EnumEntries<CollectHandleEventOpportunity> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CollectHandleEventOpportunity[] values() {
        return (CollectHandleEventOpportunity[]) $VALUES.clone();
    }

    static {
        CollectHandleEventOpportunity collectHandleEventOpportunity = new CollectHandleEventOpportunity("RECEIVE_PRODUCTS_CLEAN_UP", 0, "receive_products_clean_up");
        RECEIVE_PRODUCTS_CLEAN_UP = collectHandleEventOpportunity;
        CollectHandleEventOpportunity collectHandleEventOpportunity2 = new CollectHandleEventOpportunity("PAGE_APPEAR_START", 1, "page_appear_start");
        PAGE_APPEAR_START = collectHandleEventOpportunity2;
        CollectHandleEventOpportunity collectHandleEventOpportunity3 = new CollectHandleEventOpportunity("PAGE_APPEAR_RESUME", 2, "page_appear_resume");
        PAGE_APPEAR_RESUME = collectHandleEventOpportunity3;
        CollectHandleEventOpportunity[] collectHandleEventOpportunityArr = {collectHandleEventOpportunity, collectHandleEventOpportunity2, collectHandleEventOpportunity3};
        $VALUES = collectHandleEventOpportunityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectHandleEventOpportunityArr);
    }

    public static CollectHandleEventOpportunity valueOf(String str) {
        return (CollectHandleEventOpportunity) Enum.valueOf(CollectHandleEventOpportunity.class, str);
    }

    public CollectHandleEventOpportunity(String str, int i, String str2) {
        this.value = str2;
    }
}
