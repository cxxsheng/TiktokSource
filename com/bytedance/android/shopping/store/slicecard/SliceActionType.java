package com.bytedance.android.shopping.store.slicecard;

import X.C605470NiA;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class SliceActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SliceActionType[] $VALUES;
    public static final C605470NiA Companion;
    public static final SliceActionType FOLLOW_SHOP;
    public static final SliceActionType GROUP;
    public static final SliceActionType OPEN_LIVE_ROOM_SCHEMA;
    public static final SliceActionType OPEN_PRODUCT_DETAIL;
    public static final SliceActionType OPEN_SCHEMA;
    public static final SliceActionType PRODUCT_ADD_CART;
    public static final SliceActionType PRODUCT_SUBSCRIBE;
    public static final SliceActionType TOAST;
    public static final SliceActionType TRACK;
    public static final SliceActionType TRACK_SHOW_PRODUCT;
    public static final SliceActionType UPDATE_ITEM_STATES;
    public final String type;

    public static EnumEntries<SliceActionType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static SliceActionType[] values() {
        return (SliceActionType[]) $VALUES.clone();
    }

    static {
        SliceActionType sliceActionType = new SliceActionType("GROUP", 0, "Group");
        GROUP = sliceActionType;
        SliceActionType sliceActionType2 = new SliceActionType("PRODUCT_ADD_CART", 1, "ProductAddCart");
        PRODUCT_ADD_CART = sliceActionType2;
        SliceActionType sliceActionType3 = new SliceActionType("TRACK", 2, "Track");
        TRACK = sliceActionType3;
        SliceActionType sliceActionType4 = new SliceActionType("TOAST", 3, "Toast");
        TOAST = sliceActionType4;
        SliceActionType sliceActionType5 = new SliceActionType("UPDATE_ITEM_STATES", 4, "UpdateItemStates");
        UPDATE_ITEM_STATES = sliceActionType5;
        SliceActionType sliceActionType6 = new SliceActionType("OPEN_SCHEMA", 5, "OpenSchema");
        OPEN_SCHEMA = sliceActionType6;
        SliceActionType sliceActionType7 = new SliceActionType("OPEN_LIVE_ROOM_SCHEMA", 6, "OpenLiveRoomSchema");
        OPEN_LIVE_ROOM_SCHEMA = sliceActionType7;
        SliceActionType sliceActionType8 = new SliceActionType("FOLLOW_SHOP", 7, "FollowShop");
        FOLLOW_SHOP = sliceActionType8;
        SliceActionType sliceActionType9 = new SliceActionType("PRODUCT_SUBSCRIBE", 8, "ProductSubscribe");
        PRODUCT_SUBSCRIBE = sliceActionType9;
        SliceActionType sliceActionType10 = new SliceActionType("TRACK_SHOW_PRODUCT", 9, "TrackShowProduct");
        TRACK_SHOW_PRODUCT = sliceActionType10;
        SliceActionType sliceActionType11 = new SliceActionType("OPEN_PRODUCT_DETAIL", 10, "OpenProductDetail");
        OPEN_PRODUCT_DETAIL = sliceActionType11;
        SliceActionType[] sliceActionTypeArr = {sliceActionType, sliceActionType2, sliceActionType3, sliceActionType4, sliceActionType5, sliceActionType6, sliceActionType7, sliceActionType8, sliceActionType9, sliceActionType10, sliceActionType11};
        $VALUES = sliceActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sliceActionTypeArr);
        Companion = new C605470NiA();
    }

    public static SliceActionType valueOf(String str) {
        return (SliceActionType) Enum.valueOf(SliceActionType.class, str);
    }

    public SliceActionType(String str, int i, String str2) {
        this.type = str2;
    }
}
