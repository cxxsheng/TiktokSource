package com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ItemState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemState[] $VALUES;
    public static final ItemState STATE_ACTIVE;
    public static final ItemState STATE_DISABLE;
    public static final ItemState STATE_DISABLE_ON;
    public static final ItemState STATE_ON;

    public static EnumEntries<ItemState> getEntries() {
        return $ENTRIES;
    }

    public static ItemState[] values() {
        return (ItemState[]) $VALUES.clone();
    }

    static {
        ItemState itemState = new ItemState("STATE_ACTIVE", 0);
        STATE_ACTIVE = itemState;
        ItemState itemState2 = new ItemState("STATE_DISABLE", 1);
        STATE_DISABLE = itemState2;
        ItemState itemState3 = new ItemState("STATE_DISABLE_ON", 2);
        STATE_DISABLE_ON = itemState3;
        ItemState itemState4 = new ItemState("STATE_ON", 3);
        STATE_ON = itemState4;
        ItemState[] itemStateArr = {itemState, itemState2, itemState3, itemState4};
        $VALUES = itemStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(itemStateArr);
    }

    public static ItemState valueOf(String str) {
        return (ItemState) Enum.valueOf(ItemState.class, str);
    }

    public ItemState(String str, int i) {
    }
}
