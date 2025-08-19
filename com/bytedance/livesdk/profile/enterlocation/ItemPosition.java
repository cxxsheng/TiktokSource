package com.bytedance.livesdk.profile.enterlocation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class ItemPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemPosition[] $VALUES;
    public static final ItemPosition BELOW;
    public static final ItemPosition IN;
    public static final ItemPosition UPON;
    public final int position;

    public static EnumEntries<ItemPosition> getEntries() {
        return $ENTRIES;
    }

    public final int getPosition() {
        return this.position;
    }

    public static ItemPosition[] values() {
        return (ItemPosition[]) $VALUES.clone();
    }

    static {
        ItemPosition itemPosition = new ItemPosition("UPON", 0, 1);
        UPON = itemPosition;
        ItemPosition itemPosition2 = new ItemPosition("IN", 1, 2);
        IN = itemPosition2;
        ItemPosition itemPosition3 = new ItemPosition("BELOW", 2, 3);
        BELOW = itemPosition3;
        ItemPosition[] itemPositionArr = {itemPosition, itemPosition2, itemPosition3};
        $VALUES = itemPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(itemPositionArr);
    }

    public static ItemPosition valueOf(String str) {
        return (ItemPosition) Enum.valueOf(ItemPosition.class, str);
    }

    public ItemPosition(String str, int i, int i2) {
        this.position = i2;
    }
}
