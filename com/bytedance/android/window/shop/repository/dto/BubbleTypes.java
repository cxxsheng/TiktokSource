package com.bytedance.android.window.shop.repository.dto;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class BubbleTypes {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BubbleTypes[] $VALUES;
    public static final BubbleTypes BOOK_LIST_BUBBLE;
    public static final BubbleTypes BRAND_BUBBLE;
    public static final BubbleTypes GRASS_BUBBLE;
    public static final BubbleTypes GREAT_BUBBLE;
    public static final BubbleTypes INVENTORY_BUBBLE;
    public static final BubbleTypes INVENTORY_LIST_BUBBLE;
    public static final BubbleTypes LIVE_BUBBLE;
    public static final BubbleTypes SECKILL_BUBBLE;
    public final int type;

    public static EnumEntries<BubbleTypes> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static BubbleTypes[] values() {
        return (BubbleTypes[]) $VALUES.clone();
    }

    static {
        BubbleTypes bubbleTypes = new BubbleTypes("GRASS_BUBBLE", 0, 1);
        GRASS_BUBBLE = bubbleTypes;
        BubbleTypes bubbleTypes2 = new BubbleTypes("LIVE_BUBBLE", 1, 2);
        LIVE_BUBBLE = bubbleTypes2;
        BubbleTypes bubbleTypes3 = new BubbleTypes("INVENTORY_BUBBLE", 2, 3);
        INVENTORY_BUBBLE = bubbleTypes3;
        BubbleTypes bubbleTypes4 = new BubbleTypes("INVENTORY_LIST_BUBBLE", 3, 4);
        INVENTORY_LIST_BUBBLE = bubbleTypes4;
        BubbleTypes bubbleTypes5 = new BubbleTypes("GREAT_BUBBLE", 4, 5);
        GREAT_BUBBLE = bubbleTypes5;
        BubbleTypes bubbleTypes6 = new BubbleTypes("SECKILL_BUBBLE", 5, 6);
        SECKILL_BUBBLE = bubbleTypes6;
        BubbleTypes bubbleTypes7 = new BubbleTypes("BRAND_BUBBLE", 6, 7);
        BRAND_BUBBLE = bubbleTypes7;
        BubbleTypes bubbleTypes8 = new BubbleTypes("BOOK_LIST_BUBBLE", 7, 9);
        BOOK_LIST_BUBBLE = bubbleTypes8;
        BubbleTypes[] bubbleTypesArr = {bubbleTypes, bubbleTypes2, bubbleTypes3, bubbleTypes4, bubbleTypes5, bubbleTypes6, bubbleTypes7, bubbleTypes8};
        $VALUES = bubbleTypesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bubbleTypesArr);
    }

    public static BubbleTypes valueOf(String str) {
        return (BubbleTypes) Enum.valueOf(BubbleTypes.class, str);
    }

    public BubbleTypes(String str, int i, int i2) {
        this.type = i2;
    }
}
