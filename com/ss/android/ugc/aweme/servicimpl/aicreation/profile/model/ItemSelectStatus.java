package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ItemSelectStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemSelectStatus[] $VALUES;
    public static final ItemSelectStatus IDLE;
    public static final ItemSelectStatus SELECT;
    public static final ItemSelectStatus UNSELECT;

    public static EnumEntries<ItemSelectStatus> getEntries() {
        return $ENTRIES;
    }

    public static ItemSelectStatus[] values() {
        return (ItemSelectStatus[]) $VALUES.clone();
    }

    static {
        ItemSelectStatus itemSelectStatus = new ItemSelectStatus("IDLE", 0);
        IDLE = itemSelectStatus;
        ItemSelectStatus itemSelectStatus2 = new ItemSelectStatus("SELECT", 1);
        SELECT = itemSelectStatus2;
        ItemSelectStatus itemSelectStatus3 = new ItemSelectStatus("UNSELECT", 2);
        UNSELECT = itemSelectStatus3;
        ItemSelectStatus[] itemSelectStatusArr = {itemSelectStatus, itemSelectStatus2, itemSelectStatus3};
        $VALUES = itemSelectStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(itemSelectStatusArr);
    }

    public static ItemSelectStatus valueOf(String str) {
        return (ItemSelectStatus) Enum.valueOf(ItemSelectStatus.class, str);
    }

    public ItemSelectStatus(String str, int i) {
    }
}
