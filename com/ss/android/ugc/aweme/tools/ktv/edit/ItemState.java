package com.ss.android.ugc.aweme.tools.ktv.edit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class ItemState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemState[] $VALUES;
    public static final ItemState DOWNLOADED;
    public static final ItemState DOWNLOADING;
    public static final ItemState NOT_DOWNLOAD;
    public static final ItemState SELECTED;

    public static EnumEntries<ItemState> getEntries() {
        return $ENTRIES;
    }

    public static ItemState[] values() {
        return (ItemState[]) $VALUES.clone();
    }

    static {
        ItemState itemState = new ItemState("NOT_DOWNLOAD", 0);
        NOT_DOWNLOAD = itemState;
        ItemState itemState2 = new ItemState("DOWNLOADING", 1);
        DOWNLOADING = itemState2;
        ItemState itemState3 = new ItemState("DOWNLOADED", 2);
        DOWNLOADED = itemState3;
        ItemState itemState4 = new ItemState("SELECTED", 3);
        SELECTED = itemState4;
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
