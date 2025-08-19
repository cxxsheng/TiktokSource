package com.bytedance.android.livesdk.livecommerce.promotion.card;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class UpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateType[] $VALUES;
    public static final UpdateType HIDE_BOTTOM_COMPONENT;
    public static final UpdateType HOT_ATMOSPHERE;
    public static final UpdateType ROLL_PRICE;
    public static final UpdateType UPDATE_ALL;
    public static final UpdateType UPDATE_BUTTON_INFO;
    public static final UpdateType UPDATE_EXPOSE;
    public static final UpdateType VIEW_RECYCLED;

    public static EnumEntries<UpdateType> getEntries() {
        return $ENTRIES;
    }

    public static UpdateType[] values() {
        return (UpdateType[]) $VALUES.clone();
    }

    static {
        UpdateType updateType = new UpdateType("UPDATE_ALL", 0);
        UPDATE_ALL = updateType;
        UpdateType updateType2 = new UpdateType("VIEW_RECYCLED", 1);
        VIEW_RECYCLED = updateType2;
        UpdateType updateType3 = new UpdateType("HOT_ATMOSPHERE", 2);
        HOT_ATMOSPHERE = updateType3;
        UpdateType updateType4 = new UpdateType("UPDATE_EXPOSE", 3);
        UPDATE_EXPOSE = updateType4;
        UpdateType updateType5 = new UpdateType("UPDATE_BUTTON_INFO", 4);
        UPDATE_BUTTON_INFO = updateType5;
        UpdateType updateType6 = new UpdateType("HIDE_BOTTOM_COMPONENT", 5);
        HIDE_BOTTOM_COMPONENT = updateType6;
        UpdateType updateType7 = new UpdateType("ROLL_PRICE", 6);
        ROLL_PRICE = updateType7;
        UpdateType[] updateTypeArr = {updateType, updateType2, updateType3, updateType4, updateType5, updateType6, updateType7};
        $VALUES = updateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateTypeArr);
    }

    public static UpdateType valueOf(String str) {
        return (UpdateType) Enum.valueOf(UpdateType.class, str);
    }

    public UpdateType(String str, int i) {
    }
}
