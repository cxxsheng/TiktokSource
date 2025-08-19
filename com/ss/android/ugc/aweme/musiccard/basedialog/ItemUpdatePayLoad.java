package com.ss.android.ugc.aweme.musiccard.basedialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ItemUpdatePayLoad {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemUpdatePayLoad[] $VALUES;
    public static final ItemUpdatePayLoad PlayingStatus;

    public static EnumEntries<ItemUpdatePayLoad> getEntries() {
        return $ENTRIES;
    }

    public static ItemUpdatePayLoad[] values() {
        return (ItemUpdatePayLoad[]) $VALUES.clone();
    }

    static {
        ItemUpdatePayLoad itemUpdatePayLoad = new ItemUpdatePayLoad();
        PlayingStatus = itemUpdatePayLoad;
        ItemUpdatePayLoad[] itemUpdatePayLoadArr = {itemUpdatePayLoad};
        $VALUES = itemUpdatePayLoadArr;
        $ENTRIES = EnumEntriesKt.enumEntries(itemUpdatePayLoadArr);
    }

    public static ItemUpdatePayLoad valueOf(String str) {
        return (ItemUpdatePayLoad) Enum.valueOf(ItemUpdatePayLoad.class, str);
    }
}
