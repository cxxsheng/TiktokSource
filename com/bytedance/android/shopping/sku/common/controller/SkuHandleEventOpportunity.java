package com.bytedance.android.shopping.sku.common.controller;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class SkuHandleEventOpportunity {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SkuHandleEventOpportunity[] $VALUES;
    public static final SkuHandleEventOpportunity CAR_ADAPTER;
    public static final SkuHandleEventOpportunity CLOTHES_SIZE_ASSISTANT;
    public static final SkuHandleEventOpportunity PAGE_APPEAR_RESUME;
    public static final SkuHandleEventOpportunity PAGE_APPEAR_START;
    public static final SkuHandleEventOpportunity PAY_FOR_FIX_NEXT_PAGE_EVENT;
    public static final SkuHandleEventOpportunity POI_STORE_ENTRY;
    public static final SkuHandleEventOpportunity PREVIEW_CLICK_DETAIL;
    public static final SkuHandleEventOpportunity QUIT_BUYNOW_PAGE;
    public static final SkuHandleEventOpportunity RECEIVE_LIVE_ROOM_NOTICE;
    public static final SkuHandleEventOpportunity RECEIVE_UPDATE_SKU_NOTICE;
    public final String value;

    public static EnumEntries<SkuHandleEventOpportunity> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SkuHandleEventOpportunity[] values() {
        return (SkuHandleEventOpportunity[]) $VALUES.clone();
    }

    static {
        SkuHandleEventOpportunity skuHandleEventOpportunity = new SkuHandleEventOpportunity("CLOTHES_SIZE_ASSISTANT", 0, "clothes_size_assistant");
        CLOTHES_SIZE_ASSISTANT = skuHandleEventOpportunity;
        SkuHandleEventOpportunity skuHandleEventOpportunity2 = new SkuHandleEventOpportunity("PAGE_APPEAR_START", 1, "page_appear_start");
        PAGE_APPEAR_START = skuHandleEventOpportunity2;
        SkuHandleEventOpportunity skuHandleEventOpportunity3 = new SkuHandleEventOpportunity("PAGE_APPEAR_RESUME", 2, "page_appear_resume");
        PAGE_APPEAR_RESUME = skuHandleEventOpportunity3;
        SkuHandleEventOpportunity skuHandleEventOpportunity4 = new SkuHandleEventOpportunity("CAR_ADAPTER", 3, "car_adapter");
        CAR_ADAPTER = skuHandleEventOpportunity4;
        SkuHandleEventOpportunity skuHandleEventOpportunity5 = new SkuHandleEventOpportunity("POI_STORE_ENTRY", 4, "poi_store_entry");
        POI_STORE_ENTRY = skuHandleEventOpportunity5;
        SkuHandleEventOpportunity skuHandleEventOpportunity6 = new SkuHandleEventOpportunity("RECEIVE_LIVE_ROOM_NOTICE", 5, "receive_live_room_notice");
        RECEIVE_LIVE_ROOM_NOTICE = skuHandleEventOpportunity6;
        SkuHandleEventOpportunity skuHandleEventOpportunity7 = new SkuHandleEventOpportunity("RECEIVE_UPDATE_SKU_NOTICE", 6, "receive_update_sku_notice");
        RECEIVE_UPDATE_SKU_NOTICE = skuHandleEventOpportunity7;
        SkuHandleEventOpportunity skuHandleEventOpportunity8 = new SkuHandleEventOpportunity("PAY_FOR_FIX_NEXT_PAGE_EVENT", 7, "pay_for_fix_next_page_event");
        PAY_FOR_FIX_NEXT_PAGE_EVENT = skuHandleEventOpportunity8;
        SkuHandleEventOpportunity skuHandleEventOpportunity9 = new SkuHandleEventOpportunity("PREVIEW_CLICK_DETAIL", 8, "preview_click_detail");
        PREVIEW_CLICK_DETAIL = skuHandleEventOpportunity9;
        SkuHandleEventOpportunity skuHandleEventOpportunity10 = new SkuHandleEventOpportunity("QUIT_BUYNOW_PAGE", 9, "quit_buynow_page");
        QUIT_BUYNOW_PAGE = skuHandleEventOpportunity10;
        SkuHandleEventOpportunity[] skuHandleEventOpportunityArr = {skuHandleEventOpportunity, skuHandleEventOpportunity2, skuHandleEventOpportunity3, skuHandleEventOpportunity4, skuHandleEventOpportunity5, skuHandleEventOpportunity6, skuHandleEventOpportunity7, skuHandleEventOpportunity8, skuHandleEventOpportunity9, skuHandleEventOpportunity10};
        $VALUES = skuHandleEventOpportunityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(skuHandleEventOpportunityArr);
    }

    public static SkuHandleEventOpportunity valueOf(String str) {
        return (SkuHandleEventOpportunity) Enum.valueOf(SkuHandleEventOpportunity.class, str);
    }

    public SkuHandleEventOpportunity(String str, int i, String str2) {
        this.value = str2;
    }
}
